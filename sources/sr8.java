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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sr8 extends rg0 implements p7a, jt3, xxb {
    public int E;
    public int F;
    public boolean G;
    public StaticLayout H;
    public int I;
    public int J;
    public int K;
    public boolean e;
    public bb7 f;
    public int h;
    public TextPaint n;
    public q7a r;
    public b59 s;
    public int w;
    public int x;
    public byte y;

    @Override // jt3
    public final void C(boolean z) {
        w();
    }

    @Override // jt3
    public final void O(String str) {
        w();
    }

    @Override // p7a
    public final void f(float f) {
        bb7 bb7Var = this.f;
        if (bb7Var == null) {
            return;
        }
        bb7Var.b0 = f;
        MediaController.y().f0(this.f, f);
    }

    public final bb7 getMessageObject() {
        return this.f;
    }

    @Override // jt3
    public int getObserverTag() {
        return this.K;
    }

    @Override // jt3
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
        lt3.q(this.h).v(this);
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
            eyb.k3.p((int) getY(), i2, i);
            aa7 aa7Var = eyb.k3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (aa7Var != null) {
                aa7Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            eyb.k3.draw(canvas);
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
                b59 b59Var = this.s;
                float f = b59Var.e / 2;
                float f2 = b59Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, b59Var.d, f2 + f, b59Var.a);
                float f3 = b59Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, b59Var.c * b59Var.d, f2 + f3, b59Var.b);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = eyb.O4[b2][this.G ? 1 : 0];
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
        b59 b59Var = this.s;
        if (this.f != null) {
            this.w = bm.M(54.0f);
            this.E = bm.M(10.0f);
            this.I = (getMeasuredWidth() - this.J) - bm.M(16.0f);
            this.r.h((getMeasuredWidth() - bm.M(70.0f)) - this.J, bm.M(30.0f));
            b59Var.d = (getMeasuredWidth() - bm.M(94.0f)) - this.J;
            b59Var.e = bm.M(30.0f);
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
                            mj7.s1(this.h).z3(this.f);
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
                    xf4.H(this.h).Z(this.f.F0(), this.f, 1, 0);
                    this.y = (byte) 4;
                    invalidate();
                } else if (b == 3) {
                    xf4.H(this.h).g(this.f.F0());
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

    public void setMessageObject(bb7 bb7Var) {
        if (this.f != bb7Var) {
            this.h = bb7Var.K1;
            q7a q7aVar = this.r;
            int i = eyb.fe;
            int v0 = eyb.v0(null, i, false);
            int v02 = eyb.v0(null, i, false);
            int i2 = eyb.ie;
            q7aVar.f(v0, v02, eyb.v0(null, i2, false), eyb.v0(null, i2, false), eyb.v0(null, eyb.he, false));
            b59 b59Var = this.s;
            b59Var.a.setColor(-2497813);
            b59Var.b.setColor(-7944712);
            this.f = bb7Var;
            this.e = false;
            requestLayout();
        }
        w();
    }

    @Override // xxb
    public final void updateColors() {
        try {
            q7a q7aVar = this.r;
            if (q7aVar == null || this.f == null) {
                return;
            }
            int i = eyb.fe;
            int v0 = eyb.v0(null, i, false);
            int v02 = eyb.v0(null, i, false);
            int i2 = eyb.ie;
            q7aVar.f(v0, v02, eyb.v0(null, i2, false), eyb.v0(null, i2, false), eyb.v0(null, eyb.he, false));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void w() {
        b59 b59Var = this.s;
        String T0 = this.f.T0();
        xf4.H(this.h);
        boolean exists = xf4.O(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            lt3.q(i).v(this);
            boolean H = MediaController.y().H(this.f);
            if (!H || (H && MediaController.y().G())) {
                this.y = (byte) 0;
            } else {
                this.y = (byte) 1;
            }
            b59Var.a(0.0f);
        } else {
            lt3.q(i).a(T0, null, this);
            if (xf4.H(this.h).U(T0)) {
                this.y = (byte) 3;
                Float s = st5.z().s(T0);
                if (s != null) {
                    b59Var.a(s.floatValue());
                } else {
                    b59Var.a(0.0f);
                }
            } else {
                this.y = (byte) 2;
                b59Var.a(0.0f);
            }
        }
        y();
    }

    public final void y() {
        int i;
        TextPaint textPaint = this.n;
        bb7 bb7Var = this.f;
        if (bb7Var == null) {
            return;
        }
        q7a q7aVar = this.r;
        if (!q7aVar.e) {
            q7aVar.g(bb7Var.b0);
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

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // p7a
    public final void h(float f) {
    }

    @Override // jt3
    public final void m(long j, long j2) {
    }
}
