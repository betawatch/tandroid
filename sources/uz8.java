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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class uz8 extends ai0 implements rga, ax3, hrd {
    public int H;
    public int I;
    public boolean J;
    public StaticLayout K;
    public int L;
    public int M;
    public int N;
    public boolean e;
    public vh7 f;
    public int h;
    public TextPaint n;
    public sga r;
    public jd9 s;
    public int w;
    public int x;
    public byte y;

    @Override // ax3
    public final void F(boolean z) {
        r();
    }

    @Override // ax3
    public final void S(String str) {
        r();
    }

    @Override // rga
    public final void Y(float f) {
        vh7 vh7Var = this.f;
        if (vh7Var == null) {
            return;
        }
        vh7Var.b0 = f;
        MediaController.x().f0(this.f, f);
    }

    public final vh7 getMessageObject() {
        return this.f;
    }

    @Override // ax3
    public int getObserverTag() {
        return this.N;
    }

    @Override // ax3
    public final void i(long j, long j2) {
        this.s.a(Math.min(1.0f, j / j2));
        if (this.y != 3) {
            r();
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cx3.q(this.h).v(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f != null) {
            if (!this.e) {
                requestLayout();
                return;
            }
            Point point = an.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            ord.k3.o((int) getY(), i2, i);
            vg7 vg7Var = ord.k3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (vg7Var != null) {
                vg7Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            ord.k3.draw(canvas);
            if (this.f == null) {
                return;
            }
            canvas.save();
            byte b = this.y;
            if (b == 0 || b == 1) {
                canvas.translate(this.w, this.x);
                this.r.b(canvas);
            } else {
                canvas.translate(an.M(12.0f) + this.w, this.x);
                jd9 jd9Var = this.s;
                float f = jd9Var.e / 2;
                float f2 = jd9Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, jd9Var.d, f2 + f, jd9Var.a);
                float f3 = jd9Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, jd9Var.c * jd9Var.d, f2 + f3, jd9Var.b);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = ord.O4[b2][this.J ? 1 : 0];
            int M = an.M(36.0f);
            ai0.o(((M - drawable.getIntrinsicWidth()) / 2) + this.H, ((M - drawable.getIntrinsicHeight()) / 2) + this.I, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.L, an.M(18.0f));
            this.K.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        jd9 jd9Var = this.s;
        if (this.f != null) {
            this.w = an.M(54.0f);
            this.H = an.M(10.0f);
            this.L = (getMeasuredWidth() - this.M) - an.M(16.0f);
            this.r.h((getMeasuredWidth() - an.M(70.0f)) - this.M, an.M(30.0f));
            jd9Var.d = (getMeasuredWidth() - an.M(94.0f)) - this.M;
            jd9Var.e = an.M(30.0f);
            this.x = an.M(13.0f);
            this.I = an.M(10.0f);
            s();
            if (z || !this.e) {
                this.e = true;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(56.0f));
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
        int M = an.M(36.0f);
        if (motionEvent.getAction() == 0) {
            if (x >= this.H && x <= r5 + M) {
                if (y >= this.I && y <= r0 + M) {
                    this.J = true;
                    invalidate();
                    e = true;
                }
            }
        } else if (this.J) {
            if (motionEvent.getAction() == 1) {
                this.J = false;
                playSoundEffect(0);
                byte b = this.y;
                if (b == 0) {
                    boolean Q = MediaController.x().Q(this.f);
                    if (!this.f.Z3()) {
                        TLRPC.Message message = this.f.k;
                        if (message.media_unread && message.peer_id.channel_id == 0) {
                            kq7.w1(this.h).E3(this.f);
                            this.f.k.media_unread = false;
                        }
                    }
                    if (Q) {
                        this.y = (byte) 1;
                        invalidate();
                    }
                } else if (b == 1) {
                    if (MediaController.x().P(this.f, true)) {
                        this.y = (byte) 0;
                        invalidate();
                    }
                } else if (b == 2) {
                    hk4.I(this.h).a0(this.f.I0(), this.f, 1, 0);
                    this.y = (byte) 4;
                    invalidate();
                } else if (b == 3) {
                    hk4.I(this.h).g(this.f.I0());
                    this.y = (byte) 2;
                    invalidate();
                }
                invalidate();
            } else if (motionEvent.getAction() == 3) {
                this.J = false;
                invalidate();
            } else if (motionEvent.getAction() == 2) {
                if (x >= this.H && x <= r3 + M) {
                    if (y >= this.I) {
                    }
                }
                this.J = false;
                invalidate();
            }
        }
        return !e ? super.onTouchEvent(motionEvent) : e;
    }

    public final void r() {
        jd9 jd9Var = this.s;
        String W0 = this.f.W0();
        hk4.I(this.h);
        boolean exists = hk4.P(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            cx3.q(i).v(this);
            boolean H = MediaController.x().H(this.f);
            if (!H || (H && MediaController.x().G())) {
                this.y = (byte) 0;
            } else {
                this.y = (byte) 1;
            }
            jd9Var.a(0.0f);
        } else {
            cx3.q(i).a(W0, null, this);
            if (hk4.I(this.h).V(W0)) {
                this.y = (byte) 3;
                Float s = nz5.z().s(W0);
                if (s != null) {
                    jd9Var.a(s.floatValue());
                } else {
                    jd9Var.a(0.0f);
                }
            } else {
                this.y = (byte) 2;
                jd9Var.a(0.0f);
            }
        }
        s();
    }

    public final void s() {
        int i;
        TextPaint textPaint = this.n;
        vh7 vh7Var = this.f;
        if (vh7Var == null) {
            return;
        }
        sga sgaVar = this.r;
        if (!sgaVar.e) {
            sgaVar.g(vh7Var.b0);
        }
        if (!MediaController.x().H(this.f)) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.f.I0().attributes.size()) {
                    i = 0;
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = this.f.I0().attributes.get(i2);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    i = (int) documentAttribute.duration;
                    break;
                }
                i2++;
            }
        } else {
            i = this.f.i0;
        }
        String h0 = an.h0(i, true, false);
        this.M = (int) Math.ceil(textPaint.measureText(h0));
        this.K = new StaticLayout(h0, textPaint, this.M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    public void setMessageObject(vh7 vh7Var) {
        if (this.f != vh7Var) {
            this.h = vh7Var.K1;
            sga sgaVar = this.r;
            int i = ord.fe;
            int v0 = ord.v0(null, i, false);
            int v02 = ord.v0(null, i, false);
            int i2 = ord.ie;
            sgaVar.f(v0, v02, ord.v0(null, i2, false), ord.v0(null, i2, false), ord.v0(null, ord.he, false));
            jd9 jd9Var = this.s;
            jd9Var.a.setColor(-2497813);
            jd9Var.b.setColor(-7944712);
            this.f = vh7Var;
            this.e = false;
            requestLayout();
        }
        r();
    }

    @Override // hrd
    public final void updateColors() {
        try {
            sga sgaVar = this.r;
            if (sgaVar == null || this.f == null) {
                return;
            }
            int i = ord.fe;
            int v0 = ord.v0(null, i, false);
            int v02 = ord.v0(null, i, false);
            int i2 = ord.ie;
            sgaVar.f(v0, v02, ord.v0(null, i2, false), ord.v0(null, i2, false), ord.v0(null, ord.he, false));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // rga
    public final void H0(float f) {
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ax3
    public final void n(long j, long j2) {
    }
}
