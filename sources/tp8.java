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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tp8 extends mg0 implements t5a, qs3, kvb {
    public int E;
    public int F;
    public boolean G;
    public StaticLayout H;
    public int I;
    public int J;
    public int K;
    public boolean e;
    public k97 f;
    public int h;
    public TextPaint n;
    public u5a r;
    public v29 s;
    public int w;
    public int x;
    public byte y;

    @Override // qs3
    public final void C(boolean z) {
        w();
    }

    @Override // qs3
    public final void O(String str) {
        w();
    }

    @Override // t5a
    public final void f(float f) {
        k97 k97Var = this.f;
        if (k97Var == null) {
            return;
        }
        k97Var.b0 = f;
        MediaController.z().k0(this.f, f);
    }

    public final k97 getMessageObject() {
        return this.f;
    }

    @Override // qs3
    public int getObserverTag() {
        return this.K;
    }

    @Override // qs3
    public final void h(long j, long j2) {
        this.s.a(Math.min(1.0f, j / j2));
        if (this.y != 3) {
            w();
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ss3.q(this.h).v(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f != null) {
            if (!this.e) {
                requestLayout();
                return;
            }
            Point point = ul.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            svb.q3.o((int) getY(), i2, i);
            j87 j87Var = svb.q3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (j87Var != null) {
                j87Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            svb.q3.draw(canvas);
            if (this.f == null) {
                return;
            }
            canvas.save();
            byte b = this.y;
            if (b == 0 || b == 1) {
                canvas.translate(this.w, this.x);
                this.r.b(canvas);
            } else {
                canvas.translate(ul.M(12.0f) + this.w, this.x);
                v29 v29Var = this.s;
                float f = v29Var.e / 2;
                float f2 = v29Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, v29Var.d, f2 + f, v29Var.a);
                float f3 = v29Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, v29Var.c * v29Var.d, f2 + f3, v29Var.b);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = svb.U4[b2][this.G ? 1 : 0];
            int M = ul.M(36.0f);
            mg0.s(((M - drawable.getIntrinsicWidth()) / 2) + this.E, ((M - drawable.getIntrinsicHeight()) / 2) + this.F, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.I, ul.M(18.0f));
            this.H.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        v29 v29Var = this.s;
        if (this.f != null) {
            this.w = ul.M(54.0f);
            this.E = ul.M(10.0f);
            this.I = (getMeasuredWidth() - this.J) - ul.M(16.0f);
            this.r.h((getMeasuredWidth() - ul.M(70.0f)) - this.J, ul.M(30.0f));
            v29Var.d = (getMeasuredWidth() - ul.M(94.0f)) - this.J;
            v29Var.e = ul.M(30.0f);
            this.x = ul.M(13.0f);
            this.F = ul.M(10.0f);
            x();
            if (z || !this.e) {
                this.e = true;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ul.M(56.0f));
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
        int M = ul.M(36.0f);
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
                    boolean V = MediaController.z().V(this.f);
                    if (!this.f.O3()) {
                        TLRPC.Message message = this.f.k;
                        if (message.media_unread && message.peer_id.channel_id == 0) {
                            qh7.s1(this.h).z3(this.f);
                            this.f.k.media_unread = false;
                        }
                    }
                    if (V) {
                        this.y = (byte) 1;
                        invalidate();
                    }
                } else if (b == 1) {
                    if (MediaController.z().U(this.f, true)) {
                        this.y = (byte) 0;
                        invalidate();
                    }
                } else if (b == 2) {
                    df4.H(this.h).Z(this.f.F0(), this.f, 1, 0);
                    this.y = (byte) 4;
                    invalidate();
                } else if (b == 3) {
                    df4.H(this.h).g(this.f.F0());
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

    public void setMessageObject(k97 k97Var) {
        if (this.f != k97Var) {
            this.h = k97Var.K1;
            u5a u5aVar = this.r;
            int i = svb.le;
            int x0 = svb.x0(null, i, false);
            int x02 = svb.x0(null, i, false);
            int i2 = svb.oe;
            u5aVar.f(x0, x02, svb.x0(null, i2, false), svb.x0(null, i2, false), svb.x0(null, svb.ne, false));
            v29 v29Var = this.s;
            v29Var.a.setColor(-2497813);
            v29Var.b.setColor(-7944712);
            this.f = k97Var;
            this.e = false;
            requestLayout();
        }
        w();
    }

    @Override // kvb
    public final void updateColors() {
        try {
            u5a u5aVar = this.r;
            if (u5aVar == null || this.f == null) {
                return;
            }
            int i = svb.le;
            int x0 = svb.x0(null, i, false);
            int x02 = svb.x0(null, i, false);
            int i2 = svb.oe;
            u5aVar.f(x0, x02, svb.x0(null, i2, false), svb.x0(null, i2, false), svb.x0(null, svb.ne, false));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void w() {
        v29 v29Var = this.s;
        String T0 = this.f.T0();
        df4.H(this.h);
        boolean exists = df4.O(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            ss3.q(i).v(this);
            boolean H = MediaController.z().H(this.f);
            if (!H || (H && MediaController.z().G())) {
                this.y = (byte) 0;
            } else {
                this.y = (byte) 1;
            }
            v29Var.a(0.0f);
        } else {
            ss3.q(i).a(T0, null, this);
            if (df4.H(this.h).U(T0)) {
                this.y = (byte) 3;
                Float s = rr5.z().s(T0);
                if (s != null) {
                    v29Var.a(s.floatValue());
                } else {
                    v29Var.a(0.0f);
                }
            } else {
                this.y = (byte) 2;
                v29Var.a(0.0f);
            }
        }
        x();
    }

    public final void x() {
        int i;
        TextPaint textPaint = this.n;
        k97 k97Var = this.f;
        if (k97Var == null) {
            return;
        }
        u5a u5aVar = this.r;
        if (!u5aVar.e) {
            u5aVar.g(k97Var.b0);
        }
        if (!MediaController.z().H(this.f)) {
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
        String h0 = ul.h0(i, true, false);
        this.J = (int) Math.ceil(textPaint.measureText(h0));
        this.H = new StaticLayout(h0, textPaint, this.J, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // t5a
    public final void g(float f) {
    }

    @Override // qs3
    public final void m(long j, long j2) {
    }
}
