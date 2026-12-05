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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nq9 extends View implements ltb {
    public boolean E;
    public l79 F;
    public final int a;
    public hvb b;
    public e97 c;
    public TL_iv.RichMessage d;
    public vr9 e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public mtb w;
    public int x;
    public int y;

    public nq9(int i, hvb hvbVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.E = true;
        this.a = i;
        this.b = hvbVar;
        rt7.i(this);
    }

    @Override // ltb
    public final void k(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new as9((wtb) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        vr9 vr9Var = this.e;
        if (vr9Var != null) {
            vr9Var.b(this);
            this.e.a0(0);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vr9 vr9Var = this.e;
        if (vr9Var != null) {
            vr9Var.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            float height = (getHeight() - this.h) - this.r;
            boolean z = this.e.t() > (getHeight() - this.h) - this.r;
            canvas.save();
            if (z) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), rt7.d4, 31);
            }
            canvas.translate(this.f, this.h);
            vr9 vr9Var = this.e;
            vr9Var.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            vr9Var.w.linkColor = lvb.v0(vr9Var.D() ? lvb.Yc : lvb.Xc, vr9Var.D);
            vr9Var.h(canvas, null, height > 0.0f, 0.0f, height);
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
            mtb mtbVar = this.w;
            if (mtbVar == null || !mtbVar.w()) {
                return;
            }
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                wtb wtbVar = (wtb) this.e.n.get(i3);
                canvas.save();
                canvas.translate(wtbVar.getX() + i, wtbVar.getY() + i2);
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
            vr9 vr9Var = this.e;
            if (vr9Var == null || vr9Var.K(richMessage, i3)) {
                vr9 vr9Var2 = this.e;
                if (vr9Var2 != null) {
                    vr9Var2.f(this);
                }
                vr9 vr9Var3 = new vr9(this.c, i3, (vr9) null);
                this.e = vr9Var3;
                vr9Var3.O = this.s;
                vr9Var3.D = this.b;
                vr9Var3.v = true;
                vr9Var3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        }
        vr9 vr9Var4 = this.e;
        int t = (vr9Var4 != null ? vr9Var4.t() : 0) + this.h + this.r;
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
                l79 l79Var = this.F;
                if (l79Var == null) {
                    l79Var = new l79(this, (byte) 18);
                    this.F = l79Var;
                }
                removeCallbacks(l79Var);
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
        e97 e97Var = this.c;
        if (e97Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            e97 e97Var2 = new e97(this.a, tL_message, false, false);
            this.c = e97Var2;
            e97Var = e97Var2;
        }
        e97Var.k.rich_message = richMessage;
        vr9 vr9Var = this.e;
        if (vr9Var != null) {
            vr9Var.f(this);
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

    public void setResourcesProvider(hvb hvbVar) {
        this.b = hvbVar;
        vr9 vr9Var = this.e;
        if (vr9Var != null) {
            vr9Var.D = hvbVar;
        }
    }

    public void setTextSelectionHelper(mtb mtbVar) {
        this.w = mtbVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        vr9 vr9Var = this.e;
        if (vr9Var != null) {
            vr9Var.O = z;
        }
        invalidate();
    }
}
