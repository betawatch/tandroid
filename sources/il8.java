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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class il8 extends jg0 implements j1a, qr3, tqb {
    public byte E;
    public int F;
    public int G;
    public boolean H;
    public StaticLayout I;
    public int J;
    public int K;
    public int L;
    public boolean f;
    public s67 h;
    public int n;
    public TextPaint r;
    public k1a s;
    public ky8 w;
    public int x;
    public int y;

    @Override // qr3
    public final void A(boolean z) {
        x();
    }

    @Override // qr3
    public final void N(String str) {
        x();
    }

    @Override // j1a
    public final void g(float f) {
        s67 s67Var = this.h;
        if (s67Var == null) {
            return;
        }
        s67Var.b0 = f;
        MediaController.z().k0(this.h, f);
    }

    public final s67 getMessageObject() {
        return this.h;
    }

    @Override // qr3
    public int getObserverTag() {
        return this.L;
    }

    @Override // qr3
    public final void h(long j, long j2) {
        this.w.a(Math.min(1.0f, j / j2));
        if (this.E != 3) {
            x();
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sr3.q(this.n).v(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.h != null) {
            if (!this.f) {
                requestLayout();
                return;
            }
            Point point = hm.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            brb.q3.o((int) getY(), i2, i);
            s57 s57Var = brb.q3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (s57Var != null) {
                s57Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            brb.q3.draw(canvas);
            if (this.h == null) {
                return;
            }
            canvas.save();
            byte b = this.E;
            if (b == 0 || b == 1) {
                canvas.translate(this.x, this.y);
                this.s.b(canvas);
            } else {
                canvas.translate(hm.L(12.0f) + this.x, this.y);
                ky8 ky8Var = this.w;
                float f = ky8Var.e / 2;
                float f2 = ky8Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, ky8Var.d, f2 + f, ky8Var.a);
                float f3 = ky8Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, ky8Var.c * ky8Var.d, f2 + f3, ky8Var.b);
            }
            canvas.restore();
            byte b2 = this.E;
            this.r.setColor(-6182221);
            Drawable drawable = brb.U4[b2][this.H ? 1 : 0];
            int L = hm.L(36.0f);
            jg0.s(((L - drawable.getIntrinsicWidth()) / 2) + this.F, ((L - drawable.getIntrinsicHeight()) / 2) + this.G, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.J, hm.L(18.0f));
            this.I.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ky8 ky8Var = this.w;
        if (this.h != null) {
            this.x = hm.L(54.0f);
            this.F = hm.L(10.0f);
            this.J = (getMeasuredWidth() - this.K) - hm.L(16.0f);
            this.s.h((getMeasuredWidth() - hm.L(70.0f)) - this.K, hm.L(30.0f));
            ky8Var.d = (getMeasuredWidth() - hm.L(94.0f)) - this.K;
            ky8Var.e = hm.L(30.0f);
            this.y = hm.L(13.0f);
            this.G = hm.L(10.0f);
            y();
            if (z || !this.f) {
                this.f = true;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), hm.L(56.0f));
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
        boolean e = this.s.e(motionEvent.getX() - this.x, motionEvent.getY() - this.y, motionEvent.getAction());
        if (e) {
            if (motionEvent.getAction() == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            invalidate();
            return e;
        }
        int L = hm.L(36.0f);
        if (motionEvent.getAction() == 0) {
            if (x >= this.F && x <= r5 + L) {
                if (y >= this.G && y <= r0 + L) {
                    this.H = true;
                    invalidate();
                    e = true;
                }
            }
        } else if (this.H) {
            if (motionEvent.getAction() == 1) {
                this.H = false;
                playSoundEffect(0);
                byte b = this.E;
                if (b == 0) {
                    boolean V = MediaController.z().V(this.h);
                    if (!this.h.N3()) {
                        TLRPC.Message message = this.h.k;
                        if (message.media_unread && message.peer_id.channel_id == 0) {
                            ye7.t1(this.n).A3(this.h);
                            this.h.k.media_unread = false;
                        }
                    }
                    if (V) {
                        this.E = (byte) 1;
                        invalidate();
                    }
                } else if (b == 1) {
                    if (MediaController.z().U(this.h, true)) {
                        this.E = (byte) 0;
                        invalidate();
                    }
                } else if (b == 2) {
                    ad4.G(this.n).X(this.h.F0(), this.h, 1, 0);
                    this.E = (byte) 4;
                    invalidate();
                } else if (b == 3) {
                    ad4.G(this.n).f(this.h.F0());
                    this.E = (byte) 2;
                    invalidate();
                }
                invalidate();
            } else if (motionEvent.getAction() == 3) {
                this.H = false;
                invalidate();
            } else if (motionEvent.getAction() == 2) {
                if (x >= this.F && x <= r3 + L) {
                    if (y >= this.G) {
                    }
                }
                this.H = false;
                invalidate();
            }
        }
        return !e ? super.onTouchEvent(motionEvent) : e;
    }

    public void setMessageObject(s67 s67Var) {
        if (this.h != s67Var) {
            this.n = s67Var.K1;
            k1a k1aVar = this.s;
            int i = brb.le;
            int w0 = brb.w0(null, i, false);
            int w02 = brb.w0(null, i, false);
            int i2 = brb.oe;
            k1aVar.f(w0, w02, brb.w0(null, i2, false), brb.w0(null, i2, false), brb.w0(null, brb.ne, false));
            ky8 ky8Var = this.w;
            ky8Var.a.setColor(-2497813);
            ky8Var.b.setColor(-7944712);
            this.h = s67Var;
            this.f = false;
            requestLayout();
        }
        x();
    }

    @Override // tqb
    public final void updateColors() {
        try {
            k1a k1aVar = this.s;
            if (k1aVar == null || this.h == null) {
                return;
            }
            int i = brb.le;
            int w0 = brb.w0(null, i, false);
            int w02 = brb.w0(null, i, false);
            int i2 = brb.oe;
            k1aVar.f(w0, w02, brb.w0(null, i2, false), brb.w0(null, i2, false), brb.w0(null, brb.ne, false));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void x() {
        ky8 ky8Var = this.w;
        String S0 = this.h.S0();
        ad4.G(this.n);
        boolean exists = ad4.M(this.h.k, false, true).exists();
        int i = this.n;
        if (exists) {
            sr3.q(i).v(this);
            boolean H = MediaController.z().H(this.h);
            if (!H || (H && MediaController.z().G())) {
                this.E = (byte) 0;
            } else {
                this.E = (byte) 1;
            }
            ky8Var.a(0.0f);
        } else {
            sr3.q(i).a(S0, null, this);
            if (ad4.G(this.n).S(S0)) {
                this.E = (byte) 3;
                Float s = dp5.z().s(S0);
                if (s != null) {
                    ky8Var.a(s.floatValue());
                } else {
                    ky8Var.a(0.0f);
                }
            } else {
                this.E = (byte) 2;
                ky8Var.a(0.0f);
            }
        }
        y();
    }

    public final void y() {
        int i;
        TextPaint textPaint = this.r;
        s67 s67Var = this.h;
        if (s67Var == null) {
            return;
        }
        k1a k1aVar = this.s;
        if (!k1aVar.e) {
            k1aVar.g(s67Var.b0);
        }
        if (!MediaController.z().H(this.h)) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.h.F0().attributes.size()) {
                    i = 0;
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = this.h.F0().attributes.get(i2);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    i = (int) documentAttribute.duration;
                    break;
                }
                i2++;
            }
        } else {
            i = this.h.i0;
        }
        String g0 = hm.g0(i, true, false);
        this.K = (int) Math.ceil(textPaint.measureText(g0));
        this.I = new StaticLayout(g0, textPaint, this.K, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // j1a
    public final void i(float f) {
    }

    @Override // qr3
    public final void l(long j, long j2) {
    }
}
