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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fo8 extends bh0 implements q2a, js3, tue {
    public int H;
    public int I;
    public boolean J;
    public StaticLayout K;
    public int L;
    public int M;
    public int N;
    public boolean e;
    public z77 f;
    public int h;
    public TextPaint n;
    public r2a r;
    public x09 s;
    public int w;
    public int x;
    public byte y;

    @Override // js3
    public final void G(boolean z) {
        t();
    }

    @Override // js3
    public final void S(String str) {
        t();
    }

    @Override // q2a
    public final void g(float f) {
        z77 z77Var = this.f;
        if (z77Var == null) {
            return;
        }
        z77Var.b0 = f;
        MediaController.x().f0(this.f, f);
    }

    public final z77 getMessageObject() {
        return this.f;
    }

    @Override // js3
    public int getObserverTag() {
        return this.N;
    }

    @Override // js3
    public final void i(long j, long j2) {
        this.s.a(Math.min(1.0f, j / j2));
        if (this.y != 3) {
            t();
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ls3.q(this.h).v(this);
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
            ave.k3.o((int) getY(), i2, i);
            c77 c77Var = ave.k3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (c77Var != null) {
                c77Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            ave.k3.draw(canvas);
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
                x09 x09Var = this.s;
                float f = x09Var.e / 2;
                float f2 = x09Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, x09Var.d, f2 + f, x09Var.a);
                float f3 = x09Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, x09Var.c * x09Var.d, f2 + f3, x09Var.b);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = ave.O4[b2][this.J ? 1 : 0];
            int M = pm.M(36.0f);
            bh0.q(((M - drawable.getIntrinsicWidth()) / 2) + this.H, ((M - drawable.getIntrinsicHeight()) / 2) + this.I, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.L, pm.M(18.0f));
            this.K.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        x09 x09Var = this.s;
        if (this.f != null) {
            this.w = pm.M(54.0f);
            this.H = pm.M(10.0f);
            this.L = (getMeasuredWidth() - this.M) - pm.M(16.0f);
            this.r.h((getMeasuredWidth() - pm.M(70.0f)) - this.M, pm.M(30.0f));
            x09Var.d = (getMeasuredWidth() - pm.M(94.0f)) - this.M;
            x09Var.e = pm.M(30.0f);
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
                        fac facVar = this.f.k;
                        if (facVar.media_unread && facVar.peer_id.channel_id == 0) {
                            gg7.w1(this.h).C3(this.f);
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
                    le4.I(this.h).a0(this.f.I0(), this.f, 1, 0);
                    this.y = (byte) 4;
                    invalidate();
                } else if (b == 3) {
                    le4.I(this.h).g(this.f.I0());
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

    public void setMessageObject(z77 z77Var) {
        if (this.f != z77Var) {
            this.h = z77Var.K1;
            r2a r2aVar = this.r;
            int i = ave.fe;
            int v0 = ave.v0(null, i, false);
            int v02 = ave.v0(null, i, false);
            int i2 = ave.ie;
            r2aVar.f(v0, v02, ave.v0(null, i2, false), ave.v0(null, i2, false), ave.v0(null, ave.he, false));
            x09 x09Var = this.s;
            x09Var.a.setColor(-2497813);
            x09Var.b.setColor(-7944712);
            this.f = z77Var;
            this.e = false;
            requestLayout();
        }
        t();
    }

    public final void t() {
        x09 x09Var = this.s;
        String W0 = this.f.W0();
        le4.I(this.h);
        boolean exists = le4.P(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            ls3.q(i).v(this);
            boolean H = MediaController.x().H(this.f);
            if (!H || (H && MediaController.x().G())) {
                this.y = (byte) 0;
            } else {
                this.y = (byte) 1;
            }
            x09Var.a(0.0f);
        } else {
            ls3.q(i).a(W0, null, this);
            if (le4.I(this.h).V(W0)) {
                this.y = (byte) 3;
                Float s = sq5.z().s(W0);
                if (s != null) {
                    x09Var.a(s.floatValue());
                } else {
                    x09Var.a(0.0f);
                }
            } else {
                this.y = (byte) 2;
                x09Var.a(0.0f);
            }
        }
        u();
    }

    public final void u() {
        int i;
        TextPaint textPaint = this.n;
        z77 z77Var = this.f;
        if (z77Var == null) {
            return;
        }
        r2a r2aVar = this.r;
        if (!r2aVar.e) {
            r2aVar.g(z77Var.b0);
        }
        if (!MediaController.x().H(this.f)) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.f.I0().attributes.size()) {
                    i = 0;
                    break;
                }
                jvb jvbVar = this.f.I0().attributes.get(i2);
                if (jvbVar instanceof TLRPC.TL_documentAttributeAudio) {
                    i = (int) jvbVar.duration;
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

    @Override // tue
    public final void updateColors() {
        try {
            r2a r2aVar = this.r;
            if (r2aVar == null || this.f == null) {
                return;
            }
            int i = ave.fe;
            int v0 = ave.v0(null, i, false);
            int v02 = ave.v0(null, i, false);
            int i2 = ave.ie;
            r2aVar.f(v0, v02, ave.v0(null, i2, false), ave.v0(null, i2, false), ave.v0(null, ave.he, false));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // q2a
    public final void h(float f) {
    }

    @Override // js3
    public final void m(long j, long j2) {
    }
}
