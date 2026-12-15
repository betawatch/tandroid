// default package

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class or8 extends rg0 implements l7a, gt3, oxb {
    public int E;
    public int F;
    public boolean G;
    public StaticLayout H;
    public int I;
    public int J;
    public int K;
    public boolean e;
    public xa7 f;
    public int h;
    public TextPaint n;
    public m7a r;
    public x49 s;
    public int w;
    public int x;
    public byte y;

    @Override // gt3
    public final void C(boolean z) {
        v();
    }

    @Override // gt3
    public final void O(String str) {
        v();
    }

    @Override // l7a
    public final void f(float f) {
        xa7 xa7Var = this.f;
        if (xa7Var == null) {
            return;
        }
        xa7Var.b0 = f;
        MediaController.y().f0(this.f, f);
    }

    public final xa7 getMessageObject() {
        return this.f;
    }

    @Override // gt3
    public int getObserverTag() {
        return this.K;
    }

    @Override // gt3
    public final void i(long j, long j2) {
        this.s.a(Math.min(1.0f, j / j2));
        if (this.y != 3) {
            v();
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        it3.q(this.h).v(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f != null) {
            if (!this.e) {
                requestLayout();
                return;
            }
            Point point = bm.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            vxb.k3.p((int) getY(), i2, i);
            w97 w97Var = vxb.k3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (w97Var != null) {
                w97Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            vxb.k3.draw(canvas);
            if (this.f == null) {
                return;
            }
            canvas.save();
            byte b = this.y;
            if (b == 0 || b == 1) {
                canvas.translate(this.w, this.x);
                this.r.b(canvas);
            } else {
                canvas.translate(bm.M(12.0f) + this.w, this.x);
                x49 x49Var = this.s;
                float f = x49Var.e / 2;
                float f2 = x49Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, x49Var.d, f2 + f, x49Var.a);
                float f3 = x49Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, x49Var.c * x49Var.d, f2 + f3, x49Var.b);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = vxb.O4[b2][this.G ? 1 : 0];
            int M = bm.M(36.0f);
            rg0.r(((M - drawable.getIntrinsicWidth()) / 2) + this.E, ((M - drawable.getIntrinsicHeight()) / 2) + this.F, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.I, bm.M(18.0f));
            this.H.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        x49 x49Var = this.s;
        if (this.f != null) {
            this.w = bm.M(54.0f);
            this.E = bm.M(10.0f);
            this.I = (getMeasuredWidth() - this.J) - bm.M(16.0f);
            this.r.h((getMeasuredWidth() - bm.M(70.0f)) - this.J, bm.M(30.0f));
            x49Var.d = (getMeasuredWidth() - bm.M(94.0f)) - this.J;
            x49Var.e = bm.M(30.0f);
            this.x = bm.M(13.0f);
            this.F = bm.M(10.0f);
            y();
            if (z || !this.e) {
                this.e = true;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(56.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0129, code lost:
    
        if (r1 <= (r0 + r4)) goto L58;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean e = this.r.e(motionEvent.getX() - this.w, motionEvent.getY() - this.x, motionEvent.getAction());
        if (e) {
            if (motionEvent.getAction() == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            invalidate();
            return e;
        }
        int M = bm.M(36.0f);
        if (motionEvent.getAction() == 0) {
            if (x >= this.E && x <= r5 + M) {
                if (y >= this.F && y <= r0 + M) {
                    this.G = true;
                    invalidate();
                    e = true;
                }
            }
        } else if (this.G) {
            if (motionEvent.getAction() == 1) {
                this.G = false;
                playSoundEffect(0);
                byte b = this.y;
                if (b == 0) {
                    boolean Q = MediaController.y().Q(this.f);
                    if (!this.f.P3()) {
                        TLRPC.Message message = this.f.k;
                        if (message.media_unread && message.peer_id.channel_id == 0) {
                            ij7.s1(this.h).z3(this.f);
                            this.f.k.media_unread = false;
                        }
                    }
                    if (Q) {
                        this.y = (byte) 1;
                        invalidate();
                    }
                } else if (b == 1) {
                    if (MediaController.y().P(this.f, true)) {
                        this.y = (byte) 0;
                        invalidate();
                    }
                } else if (b == 2) {
                    uf4.H(this.h).Z(this.f.F0(), this.f, 1, 0);
                    this.y = (byte) 4;
                    invalidate();
                } else if (b == 3) {
                    uf4.H(this.h).g(this.f.F0());
                    this.y = (byte) 2;
                    invalidate();
                }
                invalidate();
            } else if (motionEvent.getAction() == 3) {
                this.G = false;
                invalidate();
            } else if (motionEvent.getAction() == 2) {
                if (x >= this.E && x <= r3 + M) {
                    if (y >= this.F) {
                    }
                }
                this.G = false;
                invalidate();
            }
        }
        return !e ? super.onTouchEvent(motionEvent) : e;
    }

    public void setMessageObject(xa7 xa7Var) {
        if (this.f != xa7Var) {
            this.h = xa7Var.K1;
            m7a m7aVar = this.r;
            int i = vxb.fe;
            int v0 = vxb.v0(null, i, false);
            int v02 = vxb.v0(null, i, false);
            int i2 = vxb.ie;
            m7aVar.f(v0, v02, vxb.v0(null, i2, false), vxb.v0(null, i2, false), vxb.v0(null, vxb.he, false));
            x49 x49Var = this.s;
            x49Var.a.setColor(-2497813);
            x49Var.b.setColor(-7944712);
            this.f = xa7Var;
            this.e = false;
            requestLayout();
        }
        v();
    }

    @Override // oxb
    public final void updateColors() {
        try {
            m7a m7aVar = this.r;
            if (m7aVar == null || this.f == null) {
                return;
            }
            int i = vxb.fe;
            int v0 = vxb.v0(null, i, false);
            int v02 = vxb.v0(null, i, false);
            int i2 = vxb.ie;
            m7aVar.f(v0, v02, vxb.v0(null, i2, false), vxb.v0(null, i2, false), vxb.v0(null, vxb.he, false));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void v() {
        x49 x49Var = this.s;
        String T0 = this.f.T0();
        uf4.H(this.h);
        boolean exists = uf4.O(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            it3.q(i).v(this);
            boolean H = MediaController.y().H(this.f);
            if (!H || (H && MediaController.y().G())) {
                this.y = (byte) 0;
            } else {
                this.y = (byte) 1;
            }
            x49Var.a(0.0f);
        } else {
            it3.q(i).a(T0, null, this);
            if (uf4.H(this.h).U(T0)) {
                this.y = (byte) 3;
                Float s = pt5.z().s(T0);
                if (s != null) {
                    x49Var.a(s.floatValue());
                } else {
                    x49Var.a(0.0f);
                }
            } else {
                this.y = (byte) 2;
                x49Var.a(0.0f);
            }
        }
        y();
    }

    public final void y() {
        int i;
        TextPaint textPaint = this.n;
        xa7 xa7Var = this.f;
        if (xa7Var == null) {
            return;
        }
        m7a m7aVar = this.r;
        if (!m7aVar.e) {
            m7aVar.g(xa7Var.b0);
        }
        if (!MediaController.y().H(this.f)) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.f.F0().attributes.size()) {
                    i = 0;
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = this.f.F0().attributes.get(i2);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    i = (int) documentAttribute.duration;
                    break;
                }
                i2++;
            }
        } else {
            i = this.f.i0;
        }
        String h0 = bm.h0(i, true, false);
        this.J = (int) Math.ceil(textPaint.measureText(h0));
        this.H = new StaticLayout(h0, textPaint, this.J, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // l7a
    public final void h(float f) {
    }

    @Override // gt3
    public final void m(long j, long j2) {
    }
}
