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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gl8 extends ah0 implements gy9, ar3, xue {
    public int H;
    public int I;
    public boolean J;
    public StaticLayout K;
    public int L;
    public int M;
    public int N;
    public boolean e;
    public n57 f;
    public int h;
    public TextPaint n;
    public hy9 r;
    public ox8 s;
    public int w;
    public int x;
    public byte y;

    @Override // ar3
    public final void F(boolean z) {
        t();
    }

    @Override // ar3
    public final void T(String str) {
        t();
    }

    @Override // gy9
    public final void e(float f) {
        n57 n57Var = this.f;
        if (n57Var == null) {
            return;
        }
        n57Var.b0 = f;
        MediaController.x().f0(this.f, f);
    }

    @Override // ar3
    public final void f(long j, long j2) {
        this.s.a(Math.min(1.0f, j / j2));
        if (this.y != 3) {
            t();
        }
        invalidate();
    }

    public final n57 getMessageObject() {
        return this.f;
    }

    @Override // ar3
    public int getObserverTag() {
        return this.N;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cr3.q(this.h).v(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f != null) {
            if (!this.e) {
                requestLayout();
                return;
            }
            Point point = pm.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            eve.k3.o((int) getY(), i2, i);
            q47 q47Var = eve.k3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (q47Var != null) {
                q47Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            eve.k3.draw(canvas);
            if (this.f == null) {
                return;
            }
            canvas.save();
            byte b = this.y;
            if (b == 0 || b == 1) {
                canvas.translate(this.w, this.x);
                this.r.b(canvas);
            } else {
                canvas.translate(pm.M(12.0f) + this.w, this.x);
                ox8 ox8Var = this.s;
                float f = ox8Var.e / 2;
                float f2 = ox8Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, ox8Var.d, f2 + f, ox8Var.a);
                float f3 = ox8Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, ox8Var.c * ox8Var.d, f2 + f3, ox8Var.b);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = eve.O4[b2][this.J ? 1 : 0];
            int M = pm.M(36.0f);
            ah0.q(((M - drawable.getIntrinsicWidth()) / 2) + this.H, ((M - drawable.getIntrinsicHeight()) / 2) + this.I, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.L, pm.M(18.0f));
            this.K.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ox8 ox8Var = this.s;
        if (this.f != null) {
            this.w = pm.M(54.0f);
            this.H = pm.M(10.0f);
            this.L = (getMeasuredWidth() - this.M) - pm.M(16.0f);
            this.r.h((getMeasuredWidth() - pm.M(70.0f)) - this.M, pm.M(30.0f));
            ox8Var.d = (getMeasuredWidth() - pm.M(94.0f)) - this.M;
            ox8Var.e = pm.M(30.0f);
            this.x = pm.M(13.0f);
            this.I = pm.M(10.0f);
            u();
            if (z || !this.e) {
                this.e = true;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(56.0f));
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
        int M = pm.M(36.0f);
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
                    if (!this.f.b4()) {
                        a9c a9cVar = this.f.k;
                        if (a9cVar.media_unread && a9cVar.peer_id.channel_id == 0) {
                            rd7.w1(this.h).C3(this.f);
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
                    sc4.I(this.h).a0(this.f.I0(), this.f, 1, 0);
                    this.y = (byte) 4;
                    invalidate();
                } else if (b == 3) {
                    sc4.I(this.h).g(this.f.I0());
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

    public void setMessageObject(n57 n57Var) {
        if (this.f != n57Var) {
            this.h = n57Var.K1;
            hy9 hy9Var = this.r;
            int i = eve.fe;
            int v0 = eve.v0(null, i, false);
            int v02 = eve.v0(null, i, false);
            int i2 = eve.ie;
            hy9Var.f(v0, v02, eve.v0(null, i2, false), eve.v0(null, i2, false), eve.v0(null, eve.he, false));
            ox8 ox8Var = this.s;
            ox8Var.a.setColor(-2497813);
            ox8Var.b.setColor(-7944712);
            this.f = n57Var;
            this.e = false;
            requestLayout();
        }
        t();
    }

    public final void t() {
        ox8 ox8Var = this.s;
        String W0 = this.f.W0();
        sc4.I(this.h);
        boolean exists = sc4.P(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            cr3.q(i).v(this);
            boolean H = MediaController.x().H(this.f);
            if (!H || (H && MediaController.x().G())) {
                this.y = (byte) 0;
            } else {
                this.y = (byte) 1;
            }
            ox8Var.a(0.0f);
        } else {
            cr3.q(i).a(W0, null, this);
            if (sc4.I(this.h).V(W0)) {
                this.y = (byte) 3;
                Float s = uo5.z().s(W0);
                if (s != null) {
                    ox8Var.a(s.floatValue());
                } else {
                    ox8Var.a(0.0f);
                }
            } else {
                this.y = (byte) 2;
                ox8Var.a(0.0f);
            }
        }
        u();
    }

    public final void u() {
        int i;
        TextPaint textPaint = this.n;
        n57 n57Var = this.f;
        if (n57Var == null) {
            return;
        }
        hy9 hy9Var = this.r;
        if (!hy9Var.e) {
            hy9Var.g(n57Var.b0);
        }
        if (!MediaController.x().H(this.f)) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.f.I0().attributes.size()) {
                    i = 0;
                    break;
                }
                esb esbVar = this.f.I0().attributes.get(i2);
                if (esbVar instanceof gsb) {
                    i = (int) esbVar.duration;
                    break;
                }
                i2++;
            }
        } else {
            i = this.f.i0;
        }
        String h0 = pm.h0(i, true, false);
        this.M = (int) Math.ceil(textPaint.measureText(h0));
        this.K = new StaticLayout(h0, textPaint, this.M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    @Override // xue
    public final void updateColors() {
        try {
            hy9 hy9Var = this.r;
            if (hy9Var == null || this.f == null) {
                return;
            }
            int i = eve.fe;
            int v0 = eve.v0(null, i, false);
            int v02 = eve.v0(null, i, false);
            int i2 = eve.ie;
            hy9Var.f(v0, v02, eve.v0(null, i2, false), eve.v0(null, i2, false), eve.v0(null, eve.he, false));
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // gy9
    public final void h(float f) {
    }

    @Override // ar3
    public final void o(long j, long j2) {
    }
}
