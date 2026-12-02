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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class do8 extends gg0 implements b4a, ks3, ptb {
    public byte E;
    public int F;
    public int G;
    public boolean H;
    public StaticLayout I;
    public int J;
    public int K;
    public int L;
    public boolean f;
    public t87 h;
    public int n;
    public TextPaint r;
    public c4a s;
    public f19 w;
    public int x;
    public int y;

    @Override // ks3
    public final void B(boolean z) {
        v();
    }

    @Override // ks3
    public final void O(String str) {
        v();
    }

    @Override // b4a
    public final void g(float f) {
        t87 t87Var = this.h;
        if (t87Var == null) {
            return;
        }
        t87Var.b0 = f;
        MediaController.y().j0(this.h, f);
    }

    public final t87 getMessageObject() {
        return this.h;
    }

    @Override // ks3
    public int getObserverTag() {
        return this.L;
    }

    @Override // ks3
    public final void h(long j, long j2) {
        this.w.a(Math.min(1.0f, j / j2));
        if (this.E != 3) {
            v();
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ms3.q(this.n).v(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.h != null) {
            if (!this.f) {
                requestLayout();
                return;
            }
            Point point = ol.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            xtb.q3.o((int) getY(), i2, i);
            s77 s77Var = xtb.q3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (s77Var != null) {
                s77Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            xtb.q3.draw(canvas);
            if (this.h == null) {
                return;
            }
            canvas.save();
            byte b = this.E;
            if (b == 0 || b == 1) {
                canvas.translate(this.x, this.y);
                this.s.b(canvas);
            } else {
                canvas.translate(ol.M(12.0f) + this.x, this.y);
                f19 f19Var = this.w;
                float f = f19Var.e / 2;
                float f2 = f19Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, f19Var.d, f2 + f, f19Var.a);
                float f3 = f19Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, f19Var.c * f19Var.d, f2 + f3, f19Var.b);
            }
            canvas.restore();
            byte b2 = this.E;
            this.r.setColor(-6182221);
            Drawable drawable = xtb.U4[b2][this.H ? 1 : 0];
            int M = ol.M(36.0f);
            gg0.s(((M - drawable.getIntrinsicWidth()) / 2) + this.F, ((M - drawable.getIntrinsicHeight()) / 2) + this.G, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.J, ol.M(18.0f));
            this.I.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        f19 f19Var = this.w;
        if (this.h != null) {
            this.x = ol.M(54.0f);
            this.F = ol.M(10.0f);
            this.J = (getMeasuredWidth() - this.K) - ol.M(16.0f);
            this.s.h((getMeasuredWidth() - ol.M(70.0f)) - this.K, ol.M(30.0f));
            f19Var.d = (getMeasuredWidth() - ol.M(94.0f)) - this.K;
            f19Var.e = ol.M(30.0f);
            this.y = ol.M(13.0f);
            this.G = ol.M(10.0f);
            x();
            if (z || !this.f) {
                this.f = true;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ol.M(56.0f));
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
        int M = ol.M(36.0f);
        if (motionEvent.getAction() == 0) {
            if (x >= this.F && x <= r5 + M) {
                if (y >= this.G && y <= r0 + M) {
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
                    boolean U = MediaController.y().U(this.h);
                    if (!this.h.N3()) {
                        TLRPC.Message message = this.h.k;
                        if (message.media_unread && message.peer_id.channel_id == 0) {
                            zg7.s1(this.n).y3(this.h);
                            this.h.k.media_unread = false;
                        }
                    }
                    if (U) {
                        this.E = (byte) 1;
                        invalidate();
                    }
                } else if (b == 1) {
                    if (MediaController.y().T(this.h, true)) {
                        this.E = (byte) 0;
                        invalidate();
                    }
                } else if (b == 2) {
                    qe4.H(this.n).Z(this.h.F0(), this.h, 1, 0);
                    this.E = (byte) 4;
                    invalidate();
                } else if (b == 3) {
                    qe4.H(this.n).g(this.h.F0());
                    this.E = (byte) 2;
                    invalidate();
                }
                invalidate();
            } else if (motionEvent.getAction() == 3) {
                this.H = false;
                invalidate();
            } else if (motionEvent.getAction() == 2) {
                if (x >= this.F && x <= r3 + M) {
                    if (y >= this.G) {
                    }
                }
                this.H = false;
                invalidate();
            }
        }
        return !e ? super.onTouchEvent(motionEvent) : e;
    }

    public void setMessageObject(t87 t87Var) {
        if (this.h != t87Var) {
            this.n = t87Var.K1;
            c4a c4aVar = this.s;
            int i = xtb.le;
            int w0 = xtb.w0(null, i, false);
            int w02 = xtb.w0(null, i, false);
            int i2 = xtb.oe;
            c4aVar.f(w0, w02, xtb.w0(null, i2, false), xtb.w0(null, i2, false), xtb.w0(null, xtb.ne, false));
            f19 f19Var = this.w;
            f19Var.a.setColor(-2497813);
            f19Var.b.setColor(-7944712);
            this.h = t87Var;
            this.f = false;
            requestLayout();
        }
        v();
    }

    @Override // ptb
    public final void updateColors() {
        try {
            c4a c4aVar = this.s;
            if (c4aVar == null || this.h == null) {
                return;
            }
            int i = xtb.le;
            int w0 = xtb.w0(null, i, false);
            int w02 = xtb.w0(null, i, false);
            int i2 = xtb.oe;
            c4aVar.f(w0, w02, xtb.w0(null, i2, false), xtb.w0(null, i2, false), xtb.w0(null, xtb.ne, false));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void v() {
        f19 f19Var = this.w;
        String S0 = this.h.S0();
        qe4.H(this.n);
        boolean exists = qe4.O(this.h.k, false, true).exists();
        int i = this.n;
        if (exists) {
            ms3.q(i).v(this);
            boolean G = MediaController.y().G(this.h);
            if (!G || (G && MediaController.y().F())) {
                this.E = (byte) 0;
            } else {
                this.E = (byte) 1;
            }
            f19Var.a(0.0f);
        } else {
            ms3.q(i).a(S0, null, this);
            if (qe4.H(this.n).U(S0)) {
                this.E = (byte) 3;
                Float s = cr5.z().s(S0);
                if (s != null) {
                    f19Var.a(s.floatValue());
                } else {
                    f19Var.a(0.0f);
                }
            } else {
                this.E = (byte) 2;
                f19Var.a(0.0f);
            }
        }
        x();
    }

    public final void x() {
        int i;
        TextPaint textPaint = this.r;
        t87 t87Var = this.h;
        if (t87Var == null) {
            return;
        }
        c4a c4aVar = this.s;
        if (!c4aVar.e) {
            c4aVar.g(t87Var.b0);
        }
        if (!MediaController.y().G(this.h)) {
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
        String h0 = ol.h0(i, true, false);
        this.K = (int) Math.ceil(textPaint.measureText(h0));
        this.I = new StaticLayout(h0, textPaint, this.K, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // b4a
    public final void i(float f) {
    }

    @Override // ks3
    public final void m(long j, long j2) {
    }
}
