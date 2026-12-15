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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class us9 extends View implements ewb {
    public boolean E;
    public i49 F;
    public final int a;
    public yxb b;
    public ab7 c;
    public TL_iv.RichMessage d;
    public cu9 e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public fwb w;
    public int x;
    public int y;

    public us9(int i, yxb yxbVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.E = true;
        this.a = i;
        this.b = yxbVar;
        rv7.i(this);
    }

    @Override // ewb
    public final void j(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new hu9((pwb) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        cu9 cu9Var = this.e;
        if (cu9Var != null) {
            cu9Var.b(this);
            this.e.a0(0);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cu9 cu9Var = this.e;
        if (cu9Var != null) {
            cu9Var.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            float height = (getHeight() - this.h) - this.r;
            boolean z = this.e.t() > (getHeight() - this.h) - this.r;
            canvas.save();
            if (z) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), rv7.d4, 31);
            }
            canvas.translate(this.f, this.h);
            cu9 cu9Var = this.e;
            cu9Var.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            cu9Var.w.linkColor = cyb.u0(cu9Var.D() ? cyb.Sc : cyb.Rc, cu9Var.D);
            cu9Var.h(canvas, null, height > 0.0f, 0.0f, height);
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
            fwb fwbVar = this.w;
            if (fwbVar == null || !fwbVar.w()) {
                return;
            }
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                pwb pwbVar = (pwb) this.e.n.get(i3);
                canvas.save();
                canvas.translate(pwbVar.getX() + i, pwbVar.getY() + i2);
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
            cu9 cu9Var = this.e;
            if (cu9Var == null || cu9Var.K(richMessage, i3)) {
                cu9 cu9Var2 = this.e;
                if (cu9Var2 != null) {
                    cu9Var2.f(this);
                }
                cu9 cu9Var3 = new cu9(this.c, i3, (cu9) null);
                this.e = cu9Var3;
                cu9Var3.O = this.s;
                cu9Var3.D = this.b;
                cu9Var3.v = true;
                cu9Var3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        }
        cu9 cu9Var4 = this.e;
        int t = (cu9Var4 != null ? cu9Var4.t() : 0) + this.h + this.r;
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
                i49 i49Var = this.F;
                if (i49Var == null) {
                    i49Var = new i49(this, (byte) 25);
                    this.F = i49Var;
                }
                removeCallbacks(i49Var);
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
        ab7 ab7Var = this.c;
        if (ab7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            ab7 ab7Var2 = new ab7(this.a, tL_message, false, false);
            this.c = ab7Var2;
            ab7Var = ab7Var2;
        }
        ab7Var.k.rich_message = richMessage;
        cu9 cu9Var = this.e;
        if (cu9Var != null) {
            cu9Var.f(this);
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

    public void setResourcesProvider(yxb yxbVar) {
        this.b = yxbVar;
        cu9 cu9Var = this.e;
        if (cu9Var != null) {
            cu9Var.D = yxbVar;
        }
    }

    public void setTextSelectionHelper(fwb fwbVar) {
        this.w = fwbVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        cu9 cu9Var = this.e;
        if (cu9Var != null) {
            cu9Var.O = z;
        }
        invalidate();
    }
}
