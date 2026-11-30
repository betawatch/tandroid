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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class hm9 extends View implements pob {
    public boolean E;
    public d89 F;
    public final int a;
    public kqb b;
    public y57 c;
    public TL_iv.RichMessage d;
    public pn9 e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public qob w;
    public int x;
    public int y;

    public hm9(int i, kqb kqbVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.E = true;
        this.a = i;
        this.b = kqbVar;
        ep7.i(this);
    }

    @Override // pob
    public final void k(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new un9((apb) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pn9 pn9Var = this.e;
        if (pn9Var != null) {
            pn9Var.b(this);
            this.e.a0(0);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pn9 pn9Var = this.e;
        if (pn9Var != null) {
            pn9Var.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            float height = (getHeight() - this.h) - this.r;
            boolean z = this.e.t() > (getHeight() - this.h) - this.r;
            canvas.save();
            if (z) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ep7.d4, 31);
            }
            canvas.translate(this.f, this.h);
            pn9 pn9Var = this.e;
            pn9Var.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            pn9Var.w.linkColor = pqb.v0(pn9Var.D() ? pqb.Yc : pqb.Xc, pn9Var.D);
            pn9Var.h(canvas, null, height > 0.0f, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = gl.P;
                rectF.set(0.0f, getHeight() - gl.M(24.0f), getWidth(), getHeight());
                this.e.z.r(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            qob qobVar = this.w;
            if (qobVar == null || !qobVar.w()) {
                return;
            }
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                apb apbVar = (apb) this.e.n.get(i3);
                canvas.save();
                canvas.translate(apbVar.getX() + i, apbVar.getY() + i2);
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
            pn9 pn9Var = this.e;
            if (pn9Var == null || pn9Var.K(richMessage, i3)) {
                pn9 pn9Var2 = this.e;
                if (pn9Var2 != null) {
                    pn9Var2.f(this);
                }
                pn9 pn9Var3 = new pn9(this.c, i3, (pn9) null);
                this.e = pn9Var3;
                pn9Var3.O = this.s;
                pn9Var3.D = this.b;
                pn9Var3.v = true;
                pn9Var3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        }
        pn9 pn9Var4 = this.e;
        int t = (pn9Var4 != null ? pn9Var4.t() : 0) + this.h + this.r;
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
                d89 d89Var = this.F;
                if (d89Var == null) {
                    d89Var = new d89(this, (byte) 10);
                    this.F = d89Var;
                }
                removeCallbacks(d89Var);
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
        y57 y57Var = this.c;
        if (y57Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            y57 y57Var2 = new y57(this.a, tL_message, false, false);
            this.c = y57Var2;
            y57Var = y57Var2;
        }
        y57Var.k.rich_message = richMessage;
        pn9 pn9Var = this.e;
        if (pn9Var != null) {
            pn9Var.f(this);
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

    public void setResourcesProvider(kqb kqbVar) {
        this.b = kqbVar;
        pn9 pn9Var = this.e;
        if (pn9Var != null) {
            pn9Var.D = kqbVar;
        }
    }

    public void setTextSelectionHelper(qob qobVar) {
        this.w = qobVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        pn9 pn9Var = this.e;
        if (pn9Var != null) {
            pn9Var.O = z;
        }
        invalidate();
    }
}
