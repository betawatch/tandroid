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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class kt8 extends rg0 implements m9a, mt3, h0c {
    public int E;
    public int F;
    public boolean G;
    public StaticLayout H;
    public int I;
    public int J;
    public int K;
    public boolean e;
    public fc7 f;
    public int h;
    public TextPaint n;
    public n9a r;
    public x69 s;
    public int w;
    public int x;
    public byte y;

    @Override // mt3
    public final void C(boolean z) {
        u();
    }

    @Override // mt3
    public final void N(String str) {
        u();
    }

    @Override // m9a
    public final void c(float f) {
        fc7 fc7Var = this.f;
        if (fc7Var == null) {
            return;
        }
        fc7Var.b0 = f;
        MediaController.y().f0(this.f, f);
    }

    public final fc7 getMessageObject() {
        return this.f;
    }

    @Override // mt3
    public int getObserverTag() {
        return this.K;
    }

    @Override // mt3
    public final void h(long j, long j2) {
        this.s.a(Math.min(1.0f, j / j2));
        if (this.y != 3) {
            u();
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ot3.q(this.h).v(this);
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
            p0c.k3.o((int) getY(), i2, i);
            eb7 eb7Var = p0c.k3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (eb7Var != null) {
                eb7Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            p0c.k3.draw(canvas);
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
                x69 x69Var = this.s;
                float f = x69Var.e / 2;
                float f2 = x69Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, x69Var.d, f2 + f, x69Var.a);
                float f3 = x69Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, x69Var.c * x69Var.d, f2 + f3, x69Var.b);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = p0c.O4[b2][this.G ? 1 : 0];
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
        x69 x69Var = this.s;
        if (this.f != null) {
            this.w = bm.M(54.0f);
            this.E = bm.M(10.0f);
            this.I = (getMeasuredWidth() - this.J) - bm.M(16.0f);
            this.r.h((getMeasuredWidth() - bm.M(70.0f)) - this.J, bm.M(30.0f));
            x69Var.d = (getMeasuredWidth() - bm.M(94.0f)) - this.J;
            x69Var.e = bm.M(30.0f);
            this.x = bm.M(13.0f);
            this.F = bm.M(10.0f);
            v();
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
                    if (!this.f.X3()) {
                        TLRPC.Message message = this.f.k;
                        if (message.media_unread && message.peer_id.channel_id == 0) {
                            pk7.u1(this.h).B3(this.f);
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
                    uf4.I(this.h).a0(this.f.I0(), this.f, 1, 0);
                    this.y = (byte) 4;
                    invalidate();
                } else if (b == 3) {
                    uf4.I(this.h).g(this.f.I0());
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

    public void setMessageObject(fc7 fc7Var) {
        if (this.f != fc7Var) {
            this.h = fc7Var.K1;
            n9a n9aVar = this.r;
            int i = p0c.fe;
            int v0 = p0c.v0(null, i, false);
            int v02 = p0c.v0(null, i, false);
            int i2 = p0c.ie;
            n9aVar.f(v0, v02, p0c.v0(null, i2, false), p0c.v0(null, i2, false), p0c.v0(null, p0c.he, false));
            x69 x69Var = this.s;
            x69Var.a.setColor(-2497813);
            x69Var.b.setColor(-7944712);
            this.f = fc7Var;
            this.e = false;
            requestLayout();
        }
        u();
    }

    public final void u() {
        x69 x69Var = this.s;
        String W0 = this.f.W0();
        uf4.I(this.h);
        boolean exists = uf4.P(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            ot3.q(i).v(this);
            boolean H = MediaController.y().H(this.f);
            if (!H || (H && MediaController.y().G())) {
                this.y = (byte) 0;
            } else {
                this.y = (byte) 1;
            }
            x69Var.a(0.0f);
        } else {
            ot3.q(i).a(W0, null, this);
            if (uf4.I(this.h).V(W0)) {
                this.y = (byte) 3;
                Float s = fu5.z().s(W0);
                if (s != null) {
                    x69Var.a(s.floatValue());
                } else {
                    x69Var.a(0.0f);
                }
            } else {
                this.y = (byte) 2;
                x69Var.a(0.0f);
            }
        }
        v();
    }

    @Override // h0c
    public final void updateColors() {
        try {
            n9a n9aVar = this.r;
            if (n9aVar == null || this.f == null) {
                return;
            }
            int i = p0c.fe;
            int v0 = p0c.v0(null, i, false);
            int v02 = p0c.v0(null, i, false);
            int i2 = p0c.ie;
            n9aVar.f(v0, v02, p0c.v0(null, i2, false), p0c.v0(null, i2, false), p0c.v0(null, p0c.he, false));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void v() {
        int i;
        TextPaint textPaint = this.n;
        fc7 fc7Var = this.f;
        if (fc7Var == null) {
            return;
        }
        n9a n9aVar = this.r;
        if (!n9aVar.e) {
            n9aVar.g(fc7Var.b0);
        }
        if (!MediaController.y().H(this.f)) {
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
        String h0 = bm.h0(i, true, false);
        this.J = (int) Math.ceil(textPaint.measureText(h0));
        this.H = new StaticLayout(h0, textPaint, this.J, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // m9a
    public final void g(float f) {
    }

    @Override // mt3
    public final void m(long j, long j2) {
    }
}
