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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class rs9 extends View implements xvb {
    public boolean E;
    public f49 F;
    public final int a;
    public rxb b;
    public xa7 c;
    public TL_iv.RichMessage d;
    public zt9 e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public yvb w;
    public int x;
    public int y;

    public rs9(int i, rxb rxbVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.E = true;
        this.a = i;
        this.b = rxbVar;
        ov7.i(this);
    }

    @Override // xvb
    public final void j(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new eu9((iwb) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        zt9 zt9Var = this.e;
        if (zt9Var != null) {
            zt9Var.b(this);
            this.e.a0(0);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zt9 zt9Var = this.e;
        if (zt9Var != null) {
            zt9Var.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            float height = (getHeight() - this.h) - this.r;
            boolean z = this.e.t() > (getHeight() - this.h) - this.r;
            canvas.save();
            if (z) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), ov7.d4, 31);
            }
            canvas.translate(this.f, this.h);
            zt9 zt9Var = this.e;
            zt9Var.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            zt9Var.w.linkColor = vxb.u0(zt9Var.D() ? vxb.Sc : vxb.Rc, zt9Var.D);
            zt9Var.h(canvas, null, height > 0.0f, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = bm.P;
                rectF.set(0.0f, getHeight() - bm.M(24.0f), getWidth(), getHeight());
                this.e.z.q(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            yvb yvbVar = this.w;
            if (yvbVar == null || !yvbVar.w()) {
                return;
            }
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                iwb iwbVar = (iwb) this.e.n.get(i3);
                canvas.save();
                canvas.translate(iwbVar.getX() + i, iwbVar.getY() + i2);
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
            zt9 zt9Var = this.e;
            if (zt9Var == null || zt9Var.K(richMessage, i3)) {
                zt9 zt9Var2 = this.e;
                if (zt9Var2 != null) {
                    zt9Var2.f(this);
                }
                zt9 zt9Var3 = new zt9(this.c, i3, (zt9) null);
                this.e = zt9Var3;
                zt9Var3.O = this.s;
                zt9Var3.D = this.b;
                zt9Var3.v = true;
                zt9Var3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        }
        zt9 zt9Var4 = this.e;
        int t = (zt9Var4 != null ? zt9Var4.t() : 0) + this.h + this.r;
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
                f49 f49Var = this.F;
                if (f49Var == null) {
                    f49Var = new f49(this, (byte) 25);
                    this.F = f49Var;
                }
                removeCallbacks(f49Var);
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
        xa7 xa7Var = this.c;
        if (xa7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            xa7 xa7Var2 = new xa7(this.a, tL_message, false, false);
            this.c = xa7Var2;
            xa7Var = xa7Var2;
        }
        xa7Var.k.rich_message = richMessage;
        zt9 zt9Var = this.e;
        if (zt9Var != null) {
            zt9Var.f(this);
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

    public void setResourcesProvider(rxb rxbVar) {
        this.b = rxbVar;
        zt9 zt9Var = this.e;
        if (zt9Var != null) {
            zt9Var.D = rxbVar;
        }
    }

    public void setTextSelectionHelper(yvb yvbVar) {
        this.w = yvbVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        zt9 zt9Var = this.e;
        if (zt9Var != null) {
            zt9Var.O = z;
        }
        invalidate();
    }
}
