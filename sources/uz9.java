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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class uz9 extends View implements j4c {
    public boolean H;
    public bb9 I;
    public final int a;
    public f6c b;
    public ug7 c;
    public TL_iv.RichMessage d;
    public d1a e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public k4c w;
    public int x;
    public int y;

    public uz9(int i, f6c f6cVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.H = true;
        this.a = i;
        this.b = f6cVar;
        v18.i(this);
    }

    @Override // j4c
    public final void j(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new i1a((u4c) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d1a d1aVar = this.e;
        if (d1aVar != null) {
            d1aVar.b(this);
            this.e.a0(0);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d1a d1aVar = this.e;
        if (d1aVar != null) {
            d1aVar.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            float height = (getHeight() - this.h) - this.r;
            boolean z = this.e.t() > (getHeight() - this.h) - this.r;
            canvas.save();
            if (z) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), v18.d4, 31);
            }
            canvas.translate(this.f, this.h);
            d1a d1aVar = this.e;
            d1aVar.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            d1aVar.w.linkColor = j6c.u0(d1aVar.D() ? j6c.Sc : j6c.Rc, d1aVar.D);
            d1aVar.h(canvas, null, height > 0.0f, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = cm.P;
                rectF.set(0.0f, getHeight() - cm.M(24.0f), getWidth(), getHeight());
                this.e.z.n(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            k4c k4cVar = this.w;
            if (k4cVar == null || !k4cVar.w()) {
                return;
            }
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                u4c u4cVar = (u4c) this.e.n.get(i3);
                canvas.save();
                canvas.translate(u4cVar.getX() + i, u4cVar.getY() + i2);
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
            d1a d1aVar = this.e;
            if (d1aVar == null || d1aVar.K(richMessage, i3)) {
                d1a d1aVar2 = this.e;
                if (d1aVar2 != null) {
                    d1aVar2.f(this);
                }
                d1a d1aVar3 = new d1a(this.c, i3, (d1a) null);
                this.e = d1aVar3;
                d1aVar3.O = this.s;
                d1aVar3.D = this.b;
                d1aVar3.v = true;
                d1aVar3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        }
        d1a d1aVar4 = this.e;
        int t = (d1aVar4 != null ? d1aVar4.t() : 0) + this.h + this.r;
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
            if (action == 0) {
                this.w.j0(this, (int) motionEvent.getX(), (int) motionEvent.getY());
                bb9 bb9Var = this.I;
                if (bb9Var == null) {
                    bb9Var = new bb9(this, (byte) 27);
                    this.I = bb9Var;
                }
                removeCallbacks(bb9Var);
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

    public void set(TL_iv.RichMessage richMessage) {
        if (this.d == richMessage) {
            return;
        }
        this.d = richMessage;
        ug7 ug7Var = this.c;
        if (ug7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            ug7 ug7Var2 = new ug7(this.a, tL_message, false, false);
            this.c = ug7Var2;
            ug7Var = ug7Var2;
        }
        ug7Var.k.rich_message = richMessage;
        d1a d1aVar = this.e;
        if (d1aVar != null) {
            d1aVar.f(this);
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

    public void setResourcesProvider(f6c f6cVar) {
        this.b = f6cVar;
        d1a d1aVar = this.e;
        if (d1aVar != null) {
            d1aVar.D = f6cVar;
        }
    }

    public void setTextSelectionHelper(k4c k4cVar) {
        this.w = k4cVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        d1a d1aVar = this.e;
        if (d1aVar != null) {
            d1aVar.O = z;
        }
        invalidate();
    }
}
