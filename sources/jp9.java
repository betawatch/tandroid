// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class jp9 extends View implements yrb {
    public boolean E;
    public n99 F;
    public final int a;
    public stb b;
    public u87 c;
    public TL_iv.RichMessage d;
    public rq9 e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public zrb w;
    public int x;
    public int y;

    public jp9(int i, stb stbVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.E = true;
        this.a = i;
        this.b = stbVar;
        es7.i(this);
    }

    @Override // yrb
    public final void k(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new wq9((jsb) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rq9 rq9Var = this.e;
        if (rq9Var != null) {
            rq9Var.b(this);
            this.e.a0(0);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rq9 rq9Var = this.e;
        if (rq9Var != null) {
            rq9Var.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            float height = (getHeight() - this.h) - this.r;
            boolean z = this.e.t() > (getHeight() - this.h) - this.r;
            canvas.save();
            if (z) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), es7.d4, 31);
            }
            canvas.translate(this.f, this.h);
            rq9 rq9Var = this.e;
            rq9Var.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            rq9Var.w.linkColor = wtb.v0(rq9Var.D() ? wtb.Yc : wtb.Xc, rq9Var.D);
            rq9Var.h(canvas, null, height > 0.0f, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = pl.P;
                rectF.set(0.0f, getHeight() - pl.M(24.0f), getWidth(), getHeight());
                this.e.z.r(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            zrb zrbVar = this.w;
            if (zrbVar == null || !zrbVar.w()) {
                return;
            }
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                jsb jsbVar = (jsb) this.e.n.get(i3);
                canvas.save();
                canvas.translate(jsbVar.getX() + i, jsbVar.getY() + i2);
                this.w.Y(canvas, this, i3);
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        TL_iv.RichMessage richMessage;
        int size = View.MeasureSpec.getSize(i);
        int i3 = (size - this.f) - this.n;
        if (i3 <= 0 || (richMessage = this.d) == null) {
            this.e = null;
        } else {
            rq9 rq9Var = this.e;
            if (rq9Var == null || rq9Var.K(richMessage, i3)) {
                rq9 rq9Var2 = this.e;
                if (rq9Var2 != null) {
                    rq9Var2.f(this);
                }
                rq9 rq9Var3 = new rq9(this.c, i3, (rq9) null);
                this.e = rq9Var3;
                rq9Var3.O = this.s;
                rq9Var3.D = this.b;
                rq9Var3.v = true;
                rq9Var3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        }
        rq9 rq9Var4 = this.e;
        int t = (rq9Var4 != null ? rq9Var4.t() : 0) + this.h + this.r;
        int i4 = this.y;
        if (i4 > 0 && t > i4) {
            t = i4;
        }
        int i5 = this.x;
        if (i5 > 0 && t < i5) {
            t = i5;
        }
        int mode = View.MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE) {
            t = Math.min(t, View.MeasureSpec.getSize(i2));
        } else if (mode == 1073741824) {
            t = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(size, t);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Runnable runnable;
        if (!this.E) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.w != null) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.w.j0(this, (int) motionEvent.getX(), (int) motionEvent.getY());
                n99 n99Var = this.F;
                if (n99Var == null) {
                    n99Var = new n99(this, (byte) 14);
                    this.F = n99Var;
                }
                removeCallbacks(n99Var);
                postDelayed(this.F, ViewConfiguration.getLongPressTimeout());
            } else if ((action == 1 || action == 2 || action == 3) && (runnable = this.F) != null) {
                removeCallbacks(runnable);
            }
        }
        if (this.e != null) {
            motionEvent.offsetLocation(-this.f, -this.h);
            boolean L = this.e.L(motionEvent);
            motionEvent.offsetLocation(this.f, this.h);
            if (L) {
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void set(TL_iv.RichMessage richMessage) {
        if (this.d == richMessage) {
            return;
        }
        this.d = richMessage;
        u87 u87Var = this.c;
        if (u87Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            u87 u87Var2 = new u87(this.a, tL_message, false, false);
            this.c = u87Var2;
            u87Var = u87Var2;
        }
        u87Var.k.rich_message = richMessage;
        rq9 rq9Var = this.e;
        if (rq9Var != null) {
            rq9Var.f(this);
        }
        this.e = null;
        requestLayout();
        invalidate();
    }

    public void setAllowActions(boolean z) {
        this.E = z;
    }

    public void setMaxHeight(int i) {
        this.y = i;
    }

    public void setMinHeight(int i) {
        this.x = i;
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        if (this.f == i && this.h == i2 && this.n == i3 && this.r == i4) {
            return;
        }
        this.f = i;
        this.h = i2;
        this.n = i3;
        this.r = i4;
        requestLayout();
        invalidate();
    }

    public void setResourcesProvider(stb stbVar) {
        this.b = stbVar;
        rq9 rq9Var = this.e;
        if (rq9Var != null) {
            rq9Var.D = stbVar;
        }
    }

    public void setTextSelectionHelper(zrb zrbVar) {
        this.w = zrbVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        rq9 rq9Var = this.e;
        if (rq9Var != null) {
            rq9Var.O = z;
        }
        invalidate();
    }
}
