// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f0a extends View implements god {
    public boolean H;
    public bx9 I;
    public final int a;
    public bqd b;
    public hh7 c;
    public j6c d;
    public n1a e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public hod w;
    public int x;
    public int y;

    public f0a(int i, bqd bqdVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.H = true;
        this.a = i;
        this.b = bqdVar;
        q28.i(this);
    }

    @Override // god
    public final void g(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new s1a((rod) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        n1a n1aVar = this.e;
        if (n1aVar != null) {
            n1aVar.b(this);
            this.e.a0(0);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        n1a n1aVar = this.e;
        if (n1aVar != null) {
            n1aVar.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            float height = (getHeight() - this.h) - this.r;
            boolean z = this.e.t() > (getHeight() - this.h) - this.r;
            canvas.save();
            if (z) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), q28.d4, 31);
            }
            canvas.translate(this.f, this.h);
            n1a n1aVar = this.e;
            n1aVar.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            n1aVar.w.linkColor = fqd.u0(n1aVar.D() ? fqd.Sc : fqd.Rc, n1aVar.D);
            n1aVar.h(canvas, null, height > 0.0f, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = an.P;
                rectF.set(0.0f, getHeight() - an.M(24.0f), getWidth(), getHeight());
                this.e.z.l(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            hod hodVar = this.w;
            if (hodVar == null || !hodVar.w()) {
                return;
            }
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                rod rodVar = (rod) this.e.n.get(i3);
                canvas.save();
                canvas.translate(rodVar.getX() + i, rodVar.getY() + i2);
                this.w.Y(canvas, this, i3);
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        j6c j6cVar;
        int size = View.MeasureSpec.getSize(i);
        int i3 = (size - this.f) - this.n;
        if (i3 <= 0 || (j6cVar = this.d) == null) {
            this.e = null;
        } else {
            n1a n1aVar = this.e;
            if (n1aVar == null || n1aVar.K(j6cVar, i3)) {
                n1a n1aVar2 = this.e;
                if (n1aVar2 != null) {
                    n1aVar2.f(this);
                }
                n1a n1aVar3 = new n1a(this.c, i3, (n1a) null);
                this.e = n1aVar3;
                n1aVar3.O = this.s;
                n1aVar3.D = this.b;
                n1aVar3.v = true;
                n1aVar3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        }
        n1a n1aVar4 = this.e;
        int t = (n1aVar4 != null ? n1aVar4.t() : 0) + this.h + this.r;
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
            byte b = 2;
            if (action == 0) {
                this.w.j0(this, (int) motionEvent.getX(), (int) motionEvent.getY());
                bx9 bx9Var = this.I;
                if (bx9Var == null) {
                    bx9Var = new bx9(this, b);
                    this.I = bx9Var;
                }
                removeCallbacks(bx9Var);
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

    public void set(j6c j6cVar) {
        if (this.d == j6cVar) {
            return;
        }
        this.d = j6cVar;
        hh7 hh7Var = this.c;
        if (hh7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            hh7 hh7Var2 = new hh7(this.a, tL_message, false, false);
            this.c = hh7Var2;
            hh7Var = hh7Var2;
        }
        hh7Var.k.rich_message = j6cVar;
        n1a n1aVar = this.e;
        if (n1aVar != null) {
            n1aVar.f(this);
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

    public void setResourcesProvider(bqd bqdVar) {
        this.b = bqdVar;
        n1a n1aVar = this.e;
        if (n1aVar != null) {
            n1aVar.D = bqdVar;
        }
    }

    public void setTextSelectionHelper(hod hodVar) {
        this.w = hodVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        n1a n1aVar = this.e;
        if (n1aVar != null) {
            n1aVar.O = z;
        }
        invalidate();
    }
}
