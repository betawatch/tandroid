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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class to9 extends View implements frb {
    public boolean E;
    public v89 F;
    public final int a;
    public atb b;
    public z77 c;
    public TL_iv.RichMessage d;
    public bq9 e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public grb w;
    public int x;
    public int y;

    public to9(int i, atb atbVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.E = true;
        this.a = i;
        this.b = atbVar;
        or7.i(this);
    }

    @Override // frb
    public final void k(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new gq9((qrb) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bq9 bq9Var = this.e;
        if (bq9Var != null) {
            bq9Var.b(this);
            this.e.a0(0);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bq9 bq9Var = this.e;
        if (bq9Var != null) {
            bq9Var.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            float height = (getHeight() - this.h) - this.r;
            boolean z = this.e.t() > (getHeight() - this.h) - this.r;
            canvas.save();
            if (z) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), or7.d4, 31);
            }
            canvas.translate(this.f, this.h);
            bq9 bq9Var = this.e;
            bq9Var.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            bq9Var.w.linkColor = etb.v0(bq9Var.D() ? etb.Yc : etb.Xc, bq9Var.D);
            bq9Var.h(canvas, null, height > 0.0f, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = gl.P;
                rectF.set(0.0f, getHeight() - gl.M(24.0f), getWidth(), getHeight());
                this.e.z.s(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            grb grbVar = this.w;
            if (grbVar == null || !grbVar.w()) {
                return;
            }
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                qrb qrbVar = (qrb) this.e.n.get(i3);
                canvas.save();
                canvas.translate(qrbVar.getX() + i, qrbVar.getY() + i2);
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
            bq9 bq9Var = this.e;
            if (bq9Var == null || bq9Var.K(richMessage, i3)) {
                bq9 bq9Var2 = this.e;
                if (bq9Var2 != null) {
                    bq9Var2.f(this);
                }
                bq9 bq9Var3 = new bq9(this.c, i3, (bq9) null);
                this.e = bq9Var3;
                bq9Var3.O = this.s;
                bq9Var3.D = this.b;
                bq9Var3.v = true;
                bq9Var3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        }
        bq9 bq9Var4 = this.e;
        int t = (bq9Var4 != null ? bq9Var4.t() : 0) + this.h + this.r;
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
                v89 v89Var = this.F;
                if (v89Var == null) {
                    v89Var = new v89(this, (byte) 14);
                    this.F = v89Var;
                }
                removeCallbacks(v89Var);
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
        z77 z77Var = this.c;
        if (z77Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            z77 z77Var2 = new z77(this.a, tL_message, false, false);
            this.c = z77Var2;
            z77Var = z77Var2;
        }
        z77Var.k.rich_message = richMessage;
        bq9 bq9Var = this.e;
        if (bq9Var != null) {
            bq9Var.f(this);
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

    public void setResourcesProvider(atb atbVar) {
        this.b = atbVar;
        bq9 bq9Var = this.e;
        if (bq9Var != null) {
            bq9Var.D = atbVar;
        }
    }

    public void setTextSelectionHelper(grb grbVar) {
        this.w = grbVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        bq9 bq9Var = this.e;
        if (bq9Var != null) {
            bq9Var.O = z;
        }
        invalidate();
    }
}
