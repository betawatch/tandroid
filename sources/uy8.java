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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uy8 extends ai0 implements sfa, zw3, ypd {
    public int H;
    public int I;
    public boolean J;
    public StaticLayout K;
    public int L;
    public int M;
    public int N;
    public boolean e;
    public hh7 f;
    public int h;
    public TextPaint n;
    public tfa r;
    public jc9 s;
    public int w;
    public int x;
    public byte y;

    @Override // zw3
    public final void F(boolean z) {
        r();
    }

    @Override // zw3
    public final void S(String str) {
        r();
    }

    @Override // sfa
    public final void X(float f) {
        hh7 hh7Var = this.f;
        if (hh7Var == null) {
            return;
        }
        hh7Var.b0 = f;
        MediaController.x().f0(this.f, f);
    }

    public final hh7 getMessageObject() {
        return this.f;
    }

    @Override // zw3
    public int getObserverTag() {
        return this.N;
    }

    @Override // zw3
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
        bx3.q(this.h).v(this);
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
            fqd.k3.o((int) getY(), i2, i);
            hg7 hg7Var = fqd.k3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (hg7Var != null) {
                hg7Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            fqd.k3.draw(canvas);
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
                jc9 jc9Var = this.s;
                float f = jc9Var.e / 2;
                float f2 = jc9Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, jc9Var.d, f2 + f, jc9Var.a);
                float f3 = jc9Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, jc9Var.c * jc9Var.d, f2 + f3, jc9Var.b);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = fqd.O4[b2][this.J ? 1 : 0];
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
        jc9 jc9Var = this.s;
        if (this.f != null) {
            this.w = an.M(54.0f);
            this.H = an.M(10.0f);
            this.L = (getMeasuredWidth() - this.M) - an.M(16.0f);
            this.r.h((getMeasuredWidth() - an.M(70.0f)) - this.M, an.M(30.0f));
            jc9Var.d = (getMeasuredWidth() - an.M(94.0f)) - this.M;
            jc9Var.e = an.M(30.0f);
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
                            wp7.w1(this.h).E3(this.f);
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
                    gk4.I(this.h).a0(this.f.I0(), this.f, 1, 0);
                    this.y = (byte) 4;
                    invalidate();
                } else if (b == 3) {
                    gk4.I(this.h).g(this.f.I0());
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
        jc9 jc9Var = this.s;
        String W0 = this.f.W0();
        gk4.I(this.h);
        boolean exists = gk4.P(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            bx3.q(i).v(this);
            boolean H = MediaController.x().H(this.f);
            if (!H || (H && MediaController.x().G())) {
                this.y = (byte) 0;
            } else {
                this.y = (byte) 1;
            }
            jc9Var.a(0.0f);
        } else {
            bx3.q(i).a(W0, null, this);
            if (gk4.I(this.h).V(W0)) {
                this.y = (byte) 3;
                Float s = lz5.z().s(W0);
                if (s != null) {
                    jc9Var.a(s.floatValue());
                } else {
                    jc9Var.a(0.0f);
                }
            } else {
                this.y = (byte) 2;
                jc9Var.a(0.0f);
            }
        }
        s();
    }

    public final void s() {
        int i;
        TextPaint textPaint = this.n;
        hh7 hh7Var = this.f;
        if (hh7Var == null) {
            return;
        }
        tfa tfaVar = this.r;
        if (!tfaVar.e) {
            tfaVar.g(hh7Var.b0);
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

    public void setMessageObject(hh7 hh7Var) {
        if (this.f != hh7Var) {
            this.h = hh7Var.K1;
            tfa tfaVar = this.r;
            int i = fqd.fe;
            int v0 = fqd.v0(null, i, false);
            int v02 = fqd.v0(null, i, false);
            int i2 = fqd.ie;
            tfaVar.f(v0, v02, fqd.v0(null, i2, false), fqd.v0(null, i2, false), fqd.v0(null, fqd.he, false));
            jc9 jc9Var = this.s;
            jc9Var.a.setColor(-2497813);
            jc9Var.b.setColor(-7944712);
            this.f = hh7Var;
            this.e = false;
            requestLayout();
        }
        r();
    }

    @Override // ypd
    public final void updateColors() {
        try {
            tfa tfaVar = this.r;
            if (tfaVar == null || this.f == null) {
                return;
            }
            int i = fqd.fe;
            int v0 = fqd.v0(null, i, false);
            int v02 = fqd.v0(null, i, false);
            int i2 = fqd.ie;
            tfaVar.f(v0, v02, fqd.v0(null, i2, false), fqd.v0(null, i2, false), fqd.v0(null, fqd.he, false));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // sfa
    public final void G0(float f) {
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // zw3
    public final void n(long j, long j2) {
    }
}
