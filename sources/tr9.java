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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class tr9 extends View implements oub {
    public boolean E;
    public o39 F;
    public final int a;
    public iwb b;
    public pa7 c;
    public TL_iv.RichMessage d;
    public bt9 e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public pub w;
    public int x;
    public int y;

    public tr9(int i, iwb iwbVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.E = true;
        this.a = i;
        this.b = iwbVar;
        dv7.i(this);
    }

    @Override // oub
    public final void j(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new gt9((zub) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bt9 bt9Var = this.e;
        if (bt9Var != null) {
            bt9Var.b(this);
            this.e.a0(0);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bt9 bt9Var = this.e;
        if (bt9Var != null) {
            bt9Var.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            float height = (getHeight() - this.h) - this.r;
            boolean z = this.e.t() > (getHeight() - this.h) - this.r;
            canvas.save();
            if (z) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), dv7.d4, 31);
            }
            canvas.translate(this.f, this.h);
            bt9 bt9Var = this.e;
            bt9Var.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            bt9Var.w.linkColor = nwb.w0(bt9Var.D() ? nwb.Yc : nwb.Xc, bt9Var.D);
            bt9Var.h(canvas, null, height > 0.0f, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = bm.P;
                rectF.set(0.0f, getHeight() - bm.M(24.0f), getWidth(), getHeight());
                this.e.z.r(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            pub pubVar = this.w;
            if (pubVar == null || !pubVar.w()) {
                return;
            }
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                zub zubVar = (zub) this.e.n.get(i3);
                canvas.save();
                canvas.translate(zubVar.getX() + i, zubVar.getY() + i2);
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
            bt9 bt9Var = this.e;
            if (bt9Var == null || bt9Var.K(richMessage, i3)) {
                bt9 bt9Var2 = this.e;
                if (bt9Var2 != null) {
                    bt9Var2.f(this);
                }
                bt9 bt9Var3 = new bt9(this.c, i3, (bt9) null);
                this.e = bt9Var3;
                bt9Var3.O = this.s;
                bt9Var3.D = this.b;
                bt9Var3.v = true;
                bt9Var3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        }
        bt9 bt9Var4 = this.e;
        int t = (bt9Var4 != null ? bt9Var4.t() : 0) + this.h + this.r;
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
                o39 o39Var = this.F;
                if (o39Var == null) {
                    o39Var = new o39(this, (byte) 24);
                    this.F = o39Var;
                }
                removeCallbacks(o39Var);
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
        pa7 pa7Var = this.c;
        if (pa7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            pa7 pa7Var2 = new pa7(this.a, tL_message, false, false);
            this.c = pa7Var2;
            pa7Var = pa7Var2;
        }
        pa7Var.k.rich_message = richMessage;
        bt9 bt9Var = this.e;
        if (bt9Var != null) {
            bt9Var.f(this);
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

    public void setResourcesProvider(iwb iwbVar) {
        this.b = iwbVar;
        bt9 bt9Var = this.e;
        if (bt9Var != null) {
            bt9Var.D = iwbVar;
        }
    }

    public void setTextSelectionHelper(pub pubVar) {
        this.w = pubVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        bt9 bt9Var = this.e;
        if (bt9Var != null) {
            bt9Var.O = z;
        }
        invalidate();
    }
}
