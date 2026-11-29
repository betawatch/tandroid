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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rm9 extends View implements bpb {
    public boolean E;
    public j89 F;
    public final int a;
    public wqb b;
    public s67 c;
    public TL_iv.RichMessage d;
    public zn9 e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public cpb w;
    public int x;
    public int y;

    public rm9(int i, wqb wqbVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.E = true;
        this.a = i;
        this.b = wqbVar;
        op7.i(this);
    }

    @Override // bpb
    public final void k(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new eo9((mpb) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        zn9 zn9Var = this.e;
        if (zn9Var != null) {
            zn9Var.b(this);
            this.e.a0(0);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zn9 zn9Var = this.e;
        if (zn9Var != null) {
            zn9Var.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            float height = (getHeight() - this.h) - this.r;
            boolean z = this.e.t() > (getHeight() - this.h) - this.r;
            canvas.save();
            if (z) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), op7.d4, 31);
            }
            canvas.translate(this.f, this.h);
            zn9 zn9Var = this.e;
            zn9Var.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            zn9Var.w.linkColor = brb.v0(zn9Var.D() ? brb.Yc : brb.Xc, zn9Var.D);
            zn9Var.h(canvas, null, height > 0.0f, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = hm.P;
                rectF.set(0.0f, getHeight() - hm.L(24.0f), getWidth(), getHeight());
                this.e.z.r(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            cpb cpbVar = this.w;
            if (cpbVar == null || !cpbVar.w()) {
                return;
            }
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                mpb mpbVar = (mpb) this.e.n.get(i3);
                canvas.save();
                canvas.translate(mpbVar.getX() + i, mpbVar.getY() + i2);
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
            zn9 zn9Var = this.e;
            if (zn9Var == null || zn9Var.K(richMessage, i3)) {
                zn9 zn9Var2 = this.e;
                if (zn9Var2 != null) {
                    zn9Var2.f(this);
                }
                zn9 zn9Var3 = new zn9(this.c, i3, (zn9) null);
                this.e = zn9Var3;
                zn9Var3.O = this.s;
                zn9Var3.D = this.b;
                zn9Var3.v = true;
                zn9Var3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        }
        zn9 zn9Var4 = this.e;
        int t = (zn9Var4 != null ? zn9Var4.t() : 0) + this.h + this.r;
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
                j89 j89Var = this.F;
                if (j89Var == null) {
                    j89Var = new j89(this, (byte) 11);
                    this.F = j89Var;
                }
                removeCallbacks(j89Var);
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
        s67 s67Var = this.c;
        if (s67Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            s67 s67Var2 = new s67(this.a, tL_message, false, false);
            this.c = s67Var2;
            s67Var = s67Var2;
        }
        s67Var.k.rich_message = richMessage;
        zn9 zn9Var = this.e;
        if (zn9Var != null) {
            zn9Var.f(this);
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

    public void setResourcesProvider(wqb wqbVar) {
        this.b = wqbVar;
        zn9 zn9Var = this.e;
        if (zn9Var != null) {
            zn9Var.D = wqbVar;
        }
    }

    public void setTextSelectionHelper(cpb cpbVar) {
        this.w = cpbVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        zn9 zn9Var = this.e;
        if (zn9Var != null) {
            zn9Var.O = z;
        }
        invalidate();
    }
}
