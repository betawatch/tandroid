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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rr8 extends rg0 implements o7a, it3, vxb {
    public int E;
    public int F;
    public boolean G;
    public StaticLayout H;
    public int I;
    public int J;
    public int K;
    public boolean e;
    public ab7 f;
    public int h;
    public TextPaint n;
    public p7a r;
    public a59 s;
    public int w;
    public int x;
    public byte y;

    @Override // it3
    public final void C(boolean z) {
        w();
    }

    @Override // it3
    public final void O(String str) {
        w();
    }

    @Override // o7a
    public final void f(float f) {
        ab7 ab7Var = this.f;
        if (ab7Var == null) {
            return;
        }
        ab7Var.b0 = f;
        MediaController.y().f0(this.f, f);
    }

    public final ab7 getMessageObject() {
        return this.f;
    }

    @Override // it3
    public int getObserverTag() {
        return this.K;
    }

    @Override // it3
    public final void i(long j, long j2) {
        this.s.a(Math.min(1.0f, j / j2));
        if (this.y != 3) {
            w();
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kt3.q(this.h).v(this);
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
            cyb.k3.p((int) getY(), i2, i);
            z97 z97Var = cyb.k3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (z97Var != null) {
                z97Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            cyb.k3.draw(canvas);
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
                a59 a59Var = this.s;
                float f = a59Var.e / 2;
                float f2 = a59Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, a59Var.d, f2 + f, a59Var.a);
                float f3 = a59Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, a59Var.c * a59Var.d, f2 + f3, a59Var.b);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = cyb.O4[b2][this.G ? 1 : 0];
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
        a59 a59Var = this.s;
        if (this.f != null) {
            this.w = bm.M(54.0f);
            this.E = bm.M(10.0f);
            this.I = (getMeasuredWidth() - this.J) - bm.M(16.0f);
            this.r.h((getMeasuredWidth() - bm.M(70.0f)) - this.J, bm.M(30.0f));
            a59Var.d = (getMeasuredWidth() - bm.M(94.0f)) - this.J;
            a59Var.e = bm.M(30.0f);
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
                            lj7.s1(this.h).z3(this.f);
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
                    wf4.H(this.h).Z(this.f.F0(), this.f, 1, 0);
                    this.y = (byte) 4;
                    invalidate();
                } else if (b == 3) {
                    wf4.H(this.h).g(this.f.F0());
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

    public void setMessageObject(ab7 ab7Var) {
        if (this.f != ab7Var) {
            this.h = ab7Var.K1;
            p7a p7aVar = this.r;
            int i = cyb.fe;
            int v0 = cyb.v0(null, i, false);
            int v02 = cyb.v0(null, i, false);
            int i2 = cyb.ie;
            p7aVar.f(v0, v02, cyb.v0(null, i2, false), cyb.v0(null, i2, false), cyb.v0(null, cyb.he, false));
            a59 a59Var = this.s;
            a59Var.a.setColor(-2497813);
            a59Var.b.setColor(-7944712);
            this.f = ab7Var;
            this.e = false;
            requestLayout();
        }
        w();
    }

    @Override // vxb
    public final void updateColors() {
        try {
            p7a p7aVar = this.r;
            if (p7aVar == null || this.f == null) {
                return;
            }
            int i = cyb.fe;
            int v0 = cyb.v0(null, i, false);
            int v02 = cyb.v0(null, i, false);
            int i2 = cyb.ie;
            p7aVar.f(v0, v02, cyb.v0(null, i2, false), cyb.v0(null, i2, false), cyb.v0(null, cyb.he, false));
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void w() {
        a59 a59Var = this.s;
        String T0 = this.f.T0();
        wf4.H(this.h);
        boolean exists = wf4.O(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            kt3.q(i).v(this);
            boolean H = MediaController.y().H(this.f);
            if (!H || (H && MediaController.y().G())) {
                this.y = (byte) 0;
            } else {
                this.y = (byte) 1;
            }
            a59Var.a(0.0f);
        } else {
            kt3.q(i).a(T0, null, this);
            if (wf4.H(this.h).U(T0)) {
                this.y = (byte) 3;
                Float s = rt5.z().s(T0);
                if (s != null) {
                    a59Var.a(s.floatValue());
                } else {
                    a59Var.a(0.0f);
                }
            } else {
                this.y = (byte) 2;
                a59Var.a(0.0f);
            }
        }
        y();
    }

    public final void y() {
        int i;
        TextPaint textPaint = this.n;
        ab7 ab7Var = this.f;
        if (ab7Var == null) {
            return;
        }
        p7a p7aVar = this.r;
        if (!p7aVar.e) {
            p7aVar.g(ab7Var.b0);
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

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // o7a
    public final void h(float f) {
    }

    @Override // it3
    public final void m(long j, long j2) {
    }
}
