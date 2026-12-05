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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lp8 extends hg0 implements j5a, ms3, evb {
    public byte E;
    public int F;
    public int G;
    public boolean H;
    public StaticLayout I;
    public int J;
    public int K;
    public int L;
    public boolean f;
    public e97 h;
    public int n;
    public TextPaint r;
    public k5a s;
    public m29 w;
    public int x;
    public int y;

    @Override // ms3
    public final void C(boolean z) {
        v();
    }

    @Override // ms3
    public final void O(String str) {
        v();
    }

    @Override // j5a
    public final void g(float f) {
        e97 e97Var = this.h;
        if (e97Var == null) {
            return;
        }
        e97Var.b0 = f;
        MediaController.z().k0(this.h, f);
    }

    public final e97 getMessageObject() {
        return this.h;
    }

    @Override // ms3
    public int getObserverTag() {
        return this.L;
    }

    @Override // ms3
    public final void i(long j, long j2) {
        this.w.a(Math.min(1.0f, j / j2));
        if (this.E != 3) {
            v();
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        os3.q(this.n).v(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.h != null) {
            if (!this.f) {
                requestLayout();
                return;
            }
            Point point = pl.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            lvb.q3.o((int) getY(), i2, i);
            d87 d87Var = lvb.q3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (d87Var != null) {
                d87Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            lvb.q3.draw(canvas);
            if (this.h == null) {
                return;
            }
            canvas.save();
            byte b = this.E;
            if (b == 0 || b == 1) {
                canvas.translate(this.x, this.y);
                this.s.b(canvas);
            } else {
                canvas.translate(pl.M(12.0f) + this.x, this.y);
                m29 m29Var = this.w;
                float f = m29Var.e / 2;
                float f2 = m29Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, m29Var.d, f2 + f, m29Var.a);
                float f3 = m29Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, m29Var.c * m29Var.d, f2 + f3, m29Var.b);
            }
            canvas.restore();
            byte b2 = this.E;
            this.r.setColor(-6182221);
            Drawable drawable = lvb.U4[b2][this.H ? 1 : 0];
            int M = pl.M(36.0f);
            hg0.s(((M - drawable.getIntrinsicWidth()) / 2) + this.F, ((M - drawable.getIntrinsicHeight()) / 2) + this.G, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.J, pl.M(18.0f));
            this.I.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m29 m29Var = this.w;
        if (this.h != null) {
            this.x = pl.M(54.0f);
            this.F = pl.M(10.0f);
            this.J = (getMeasuredWidth() - this.K) - pl.M(16.0f);
            this.s.h((getMeasuredWidth() - pl.M(70.0f)) - this.K, pl.M(30.0f));
            m29Var.d = (getMeasuredWidth() - pl.M(94.0f)) - this.K;
            m29Var.e = pl.M(30.0f);
            this.y = pl.M(13.0f);
            this.G = pl.M(10.0f);
            w();
            if (z || !this.f) {
                this.f = true;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(56.0f));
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
        int M = pl.M(36.0f);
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
                    boolean V = MediaController.z().V(this.h);
                    if (!this.h.O3()) {
                        TLRPC.Message message = this.h.k;
                        if (message.media_unread && message.peer_id.channel_id == 0) {
                            kh7.s1(this.n).z3(this.h);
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
                    ze4.H(this.n).Z(this.h.F0(), this.h, 1, 0);
                    this.E = (byte) 4;
                    invalidate();
                } else if (b == 3) {
                    ze4.H(this.n).g(this.h.F0());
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

    public void setMessageObject(e97 e97Var) {
        if (this.h != e97Var) {
            this.n = e97Var.K1;
            k5a k5aVar = this.s;
            int i = lvb.le;
            int w0 = lvb.w0(null, i, false);
            int w02 = lvb.w0(null, i, false);
            int i2 = lvb.oe;
            k5aVar.f(w0, w02, lvb.w0(null, i2, false), lvb.w0(null, i2, false), lvb.w0(null, lvb.ne, false));
            m29 m29Var = this.w;
            m29Var.a.setColor(-2497813);
            m29Var.b.setColor(-7944712);
            this.h = e97Var;
            this.f = false;
            requestLayout();
        }
        v();
    }

    @Override // evb
    public final void updateColors() {
        try {
            k5a k5aVar = this.s;
            if (k5aVar == null || this.h == null) {
                return;
            }
            int i = lvb.le;
            int w0 = lvb.w0(null, i, false);
            int w02 = lvb.w0(null, i, false);
            int i2 = lvb.oe;
            k5aVar.f(w0, w02, lvb.w0(null, i2, false), lvb.w0(null, i2, false), lvb.w0(null, lvb.ne, false));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void v() {
        m29 m29Var = this.w;
        String T0 = this.h.T0();
        ze4.H(this.n);
        boolean exists = ze4.O(this.h.k, false, true).exists();
        int i = this.n;
        if (exists) {
            os3.q(i).v(this);
            boolean H = MediaController.z().H(this.h);
            if (!H || (H && MediaController.z().G())) {
                this.E = (byte) 0;
            } else {
                this.E = (byte) 1;
            }
            m29Var.a(0.0f);
        } else {
            os3.q(i).a(T0, null, this);
            if (ze4.H(this.n).U(T0)) {
                this.E = (byte) 3;
                Float s = kr5.z().s(T0);
                if (s != null) {
                    m29Var.a(s.floatValue());
                } else {
                    m29Var.a(0.0f);
                }
            } else {
                this.E = (byte) 2;
                m29Var.a(0.0f);
            }
        }
        w();
    }

    public final void w() {
        int i;
        TextPaint textPaint = this.r;
        e97 e97Var = this.h;
        if (e97Var == null) {
            return;
        }
        k5a k5aVar = this.s;
        if (!k5aVar.e) {
            k5aVar.g(e97Var.b0);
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
        String h0 = pl.h0(i, true, false);
        this.K = (int) Math.ceil(textPaint.measureText(h0));
        this.I = new StaticLayout(h0, textPaint, this.K, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // j5a
    public final void h(float f) {
    }

    @Override // ms3
    public final void m(long j, long j2) {
    }
}
