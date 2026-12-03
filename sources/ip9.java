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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ip9 extends View implements xrb {
    public boolean E;
    public ta9 F;
    public final int a;
    public rtb b;
    public s87 c;
    public TL_iv.RichMessage d;
    public qq9 e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public yrb w;
    public int x;
    public int y;

    public ip9(int i, rtb rtbVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.E = true;
        this.a = i;
        this.b = rtbVar;
        ds7.i(this);
    }

    @Override // xrb
    public final void k(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new vq9((isb) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qq9 qq9Var = this.e;
        if (qq9Var != null) {
            qq9Var.b(this);
            this.e.a0(0);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        qq9 qq9Var = this.e;
        if (qq9Var != null) {
            qq9Var.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            float height = (getHeight() - this.h) - this.r;
            boolean z = this.e.t() > (getHeight() - this.h) - this.r;
            canvas.save();
            if (z) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ds7.d4, 31);
            }
            canvas.translate(this.f, this.h);
            qq9 qq9Var = this.e;
            qq9Var.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            qq9Var.w.linkColor = wtb.v0(qq9Var.D() ? wtb.Yc : wtb.Xc, qq9Var.D);
            qq9Var.h(canvas, null, height > 0.0f, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = ol.P;
                rectF.set(0.0f, getHeight() - ol.M(24.0f), getWidth(), getHeight());
                this.e.z.r(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            yrb yrbVar = this.w;
            if (yrbVar == null || !yrbVar.w()) {
                return;
            }
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                isb isbVar = (isb) this.e.n.get(i3);
                canvas.save();
                canvas.translate(isbVar.getX() + i, isbVar.getY() + i2);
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
            qq9 qq9Var = this.e;
            if (qq9Var == null || qq9Var.K(richMessage, i3)) {
                qq9 qq9Var2 = this.e;
                if (qq9Var2 != null) {
                    qq9Var2.f(this);
                }
                qq9 qq9Var3 = new qq9(this.c, i3, (qq9) null);
                this.e = qq9Var3;
                qq9Var3.O = this.s;
                qq9Var3.D = this.b;
                qq9Var3.v = true;
                qq9Var3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        }
        qq9 qq9Var4 = this.e;
        int t = (qq9Var4 != null ? qq9Var4.t() : 0) + this.h + this.r;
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
                ta9 ta9Var = this.F;
                if (ta9Var == null) {
                    ta9Var = new ta9(this, (byte) 13);
                    this.F = ta9Var;
                }
                removeCallbacks(ta9Var);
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
        s87 s87Var = this.c;
        if (s87Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            s87 s87Var2 = new s87(this.a, tL_message, false, false);
            this.c = s87Var2;
            s87Var = s87Var2;
        }
        s87Var.k.rich_message = richMessage;
        qq9 qq9Var = this.e;
        if (qq9Var != null) {
            qq9Var.f(this);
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

    public void setResourcesProvider(rtb rtbVar) {
        this.b = rtbVar;
        qq9 qq9Var = this.e;
        if (qq9Var != null) {
            qq9Var.D = rtbVar;
        }
    }

    public void setTextSelectionHelper(yrb yrbVar) {
        this.w = yrbVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        qq9 qq9Var = this.e;
        if (qq9Var != null) {
            qq9Var.O = z;
        }
        invalidate();
    }
}
