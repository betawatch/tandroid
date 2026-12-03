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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class co8 extends gg0 implements a4a, ks3, otb {
    public byte E;
    public int F;
    public int G;
    public boolean H;
    public StaticLayout I;
    public int J;
    public int K;
    public int L;
    public boolean f;
    public s87 h;
    public int n;
    public TextPaint r;
    public b4a s;
    public e19 w;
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

    @Override // a4a
    public final void g(float f) {
        s87 s87Var = this.h;
        if (s87Var == null) {
            return;
        }
        s87Var.b0 = f;
        MediaController.y().j0(this.h, f);
    }

    public final s87 getMessageObject() {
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
            wtb.q3.o((int) getY(), i2, i);
            r77 r77Var = wtb.q3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (r77Var != null) {
                r77Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            wtb.q3.draw(canvas);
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
                e19 e19Var = this.w;
                float f = e19Var.e / 2;
                float f2 = e19Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, e19Var.d, f2 + f, e19Var.a);
                float f3 = e19Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, e19Var.c * e19Var.d, f2 + f3, e19Var.b);
            }
            canvas.restore();
            byte b2 = this.E;
            this.r.setColor(-6182221);
            Drawable drawable = wtb.U4[b2][this.H ? 1 : 0];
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
        e19 e19Var = this.w;
        if (this.h != null) {
            this.x = ol.M(54.0f);
            this.F = ol.M(10.0f);
            this.J = (getMeasuredWidth() - this.K) - ol.M(16.0f);
            this.s.h((getMeasuredWidth() - ol.M(70.0f)) - this.K, ol.M(30.0f));
            e19Var.d = (getMeasuredWidth() - ol.M(94.0f)) - this.K;
            e19Var.e = ol.M(30.0f);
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
                            yg7.s1(this.n).y3(this.h);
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
                    pe4.H(this.n).Z(this.h.F0(), this.h, 1, 0);
                    this.E = (byte) 4;
                    invalidate();
                } else if (b == 3) {
                    pe4.H(this.n).g(this.h.F0());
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

    public void setMessageObject(s87 s87Var) {
        if (this.h != s87Var) {
            this.n = s87Var.K1;
            b4a b4aVar = this.s;
            int i = wtb.le;
            int w0 = wtb.w0(null, i, false);
            int w02 = wtb.w0(null, i, false);
            int i2 = wtb.oe;
            b4aVar.f(w0, w02, wtb.w0(null, i2, false), wtb.w0(null, i2, false), wtb.w0(null, wtb.ne, false));
            e19 e19Var = this.w;
            e19Var.a.setColor(-2497813);
            e19Var.b.setColor(-7944712);
            this.h = s87Var;
            this.f = false;
            requestLayout();
        }
        v();
    }

    @Override // otb
    public final void updateColors() {
        try {
            b4a b4aVar = this.s;
            if (b4aVar == null || this.h == null) {
                return;
            }
            int i = wtb.le;
            int w0 = wtb.w0(null, i, false);
            int w02 = wtb.w0(null, i, false);
            int i2 = wtb.oe;
            b4aVar.f(w0, w02, wtb.w0(null, i2, false), wtb.w0(null, i2, false), wtb.w0(null, wtb.ne, false));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void v() {
        e19 e19Var = this.w;
        String S0 = this.h.S0();
        pe4.H(this.n);
        boolean exists = pe4.O(this.h.k, false, true).exists();
        int i = this.n;
        if (exists) {
            ms3.q(i).v(this);
            boolean G = MediaController.y().G(this.h);
            if (!G || (G && MediaController.y().F())) {
                this.E = (byte) 0;
            } else {
                this.E = (byte) 1;
            }
            e19Var.a(0.0f);
        } else {
            ms3.q(i).a(S0, null, this);
            if (pe4.H(this.n).U(S0)) {
                this.E = (byte) 3;
                Float s = br5.z().s(S0);
                if (s != null) {
                    e19Var.a(s.floatValue());
                } else {
                    e19Var.a(0.0f);
                }
            } else {
                this.E = (byte) 2;
                e19Var.a(0.0f);
            }
        }
        x();
    }

    public final void x() {
        int i;
        TextPaint textPaint = this.r;
        s87 s87Var = this.h;
        if (s87Var == null) {
            return;
        }
        b4a b4aVar = this.s;
        if (!b4aVar.e) {
            b4aVar.g(s87Var.b0);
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

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // a4a
    public final void i(float f) {
    }

    @Override // ks3
    public final void m(long j, long j2) {
    }
}
