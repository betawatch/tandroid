// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sj9 extends View implements ete {
    public boolean H;
    public vf9 I;
    public final int a;
    public ave b;
    public n57 c;
    public prc d;
    public al9 e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public fte w;
    public int x;
    public int y;

    public sj9(int i, ave aveVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.H = true;
        this.a = i;
        this.b = aveVar;
        jq7.i(this);
    }

    @Override // ete
    public final void i(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new fl9((ote) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        al9 al9Var = this.e;
        if (al9Var != null) {
            al9Var.b(this);
            this.e.a0(0);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        al9 al9Var = this.e;
        if (al9Var != null) {
            al9Var.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            float height = (getHeight() - this.h) - this.r;
            boolean z = this.e.t() > (getHeight() - this.h) - this.r;
            canvas.save();
            if (z) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), jq7.d4, 31);
            }
            canvas.translate(this.f, this.h);
            al9 al9Var = this.e;
            al9Var.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            al9Var.w.linkColor = eve.u0(al9Var.D() ? eve.Sc : eve.Rc, al9Var.D);
            al9Var.h(canvas, null, height > 0.0f, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = pm.P;
                rectF.set(0.0f, getHeight() - pm.M(24.0f), getWidth(), getHeight());
                this.e.z.l(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            fte fteVar = this.w;
            if (fteVar == null || !fteVar.w()) {
                return;
            }
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                ote oteVar = (ote) this.e.n.get(i3);
                canvas.save();
                canvas.translate(oteVar.getX() + i, oteVar.getY() + i2);
                this.w.Y(canvas, this, i3);
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        prc prcVar;
        int size = View.MeasureSpec.getSize(i);
        int i3 = (size - this.f) - this.n;
        if (i3 <= 0 || (prcVar = this.d) == null) {
            this.e = null;
        } else {
            al9 al9Var = this.e;
            if (al9Var == null || al9Var.K(prcVar, i3)) {
                al9 al9Var2 = this.e;
                if (al9Var2 != null) {
                    al9Var2.f(this);
                }
                al9 al9Var3 = new al9(this.c, i3, (al9) null);
                this.e = al9Var3;
                al9Var3.O = this.s;
                al9Var3.D = this.b;
                al9Var3.v = true;
                al9Var3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        }
        al9 al9Var4 = this.e;
        int t = (al9Var4 != null ? al9Var4.t() : 0) + this.h + this.r;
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
        if (!this.H) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.w != null) {
            int action = motionEvent.getAction();
            byte b = 3;
            if (action == 0) {
                this.w.j0(this, (int) motionEvent.getX(), (int) motionEvent.getY());
                vf9 vf9Var = this.I;
                if (vf9Var == null) {
                    vf9Var = new vf9(this, b);
                    this.I = vf9Var;
                }
                removeCallbacks(vf9Var);
                postDelayed(this.I, ViewConfiguration.getLongPressTimeout());
            } else if ((action == 1 || action == 2 || action == 3) && (runnable = this.I) != null) {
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

    public void set(prc prcVar) {
        if (this.d == prcVar) {
            return;
        }
        this.d = prcVar;
        n57 n57Var = this.c;
        if (n57Var == null) {
            lgc lgcVar = new lgc();
            lgcVar.out = true;
            n57 n57Var2 = new n57(this.a, lgcVar, false, false);
            this.c = n57Var2;
            n57Var = n57Var2;
        }
        n57Var.k.rich_message = prcVar;
        al9 al9Var = this.e;
        if (al9Var != null) {
            al9Var.f(this);
        }
        this.e = null;
        requestLayout();
        invalidate();
    }

    public void setAllowActions(boolean z) {
        this.H = z;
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

    public void setResourcesProvider(ave aveVar) {
        this.b = aveVar;
        al9 al9Var = this.e;
        if (al9Var != null) {
            al9Var.D = aveVar;
        }
    }

    public void setTextSelectionHelper(fte fteVar) {
        this.w = fteVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        al9 al9Var = this.e;
        if (al9Var != null) {
            al9Var.O = z;
        }
        invalidate();
    }
}
