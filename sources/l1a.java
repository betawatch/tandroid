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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class l1a extends View implements l6c {
    public boolean H;
    public hy9 I;
    public final int a;
    public h8c b;
    public fi7 c;
    public TL_iv.RichMessage d;
    public t2a e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public m6c w;
    public int x;
    public int y;

    public l1a(int i, h8c h8cVar, Context context) {
        super(context);
        this.x = -1;
        this.y = -1;
        this.H = true;
        this.a = i;
        this.b = h8cVar;
        j38.i(this);
    }

    @Override // l6c
    public final void g(ArrayList arrayList) {
        if (this.e != null) {
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                arrayList.add(new y2a((w6c) this.e.n.get(i3), i, i2, (byte) 3));
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t2a t2aVar = this.e;
        if (t2aVar != null) {
            t2aVar.b(this);
            this.e.a0(0);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t2a t2aVar = this.e;
        if (t2aVar != null) {
            t2aVar.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            float height = (getHeight() - this.h) - this.r;
            boolean z = this.e.t() > (getHeight() - this.h) - this.r;
            canvas.save();
            if (z) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), j38.d4, 31);
            }
            canvas.translate(this.f, this.h);
            t2a t2aVar = this.e;
            t2aVar.R(this.f, Math.max(0, (getWidth() - this.e.C) - this.f));
            t2aVar.w.linkColor = l8c.u0(t2aVar.D() ? l8c.Sc : l8c.Rc, t2aVar.D);
            t2aVar.h(canvas, null, height > 0.0f, 0.0f, height);
            if (this.e.B()) {
                this.e.i(canvas, null);
            }
            if (z) {
                canvas.translate(-this.f, -this.h);
                canvas.save();
                RectF rectF = cn.P;
                rectF.set(0.0f, getHeight() - cn.M(24.0f), getWidth(), getHeight());
                this.e.z.l(canvas, rectF, 3, 1.0f);
                canvas.restore();
                canvas.restore();
            }
            canvas.restore();
            m6c m6cVar = this.w;
            if (m6cVar == null || !m6cVar.w()) {
                return;
            }
            int i = this.f;
            int i2 = this.h;
            for (int i3 = 0; i3 < this.e.n.size(); i3++) {
                w6c w6cVar = (w6c) this.e.n.get(i3);
                canvas.save();
                canvas.translate(w6cVar.getX() + i, w6cVar.getY() + i2);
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
            t2a t2aVar = this.e;
            if (t2aVar == null || t2aVar.K(richMessage, i3)) {
                t2a t2aVar2 = this.e;
                if (t2aVar2 != null) {
                    t2aVar2.f(this);
                }
                t2a t2aVar3 = new t2a(this.c, i3, (t2a) null);
                this.e = t2aVar3;
                t2aVar3.O = this.s;
                t2aVar3.D = this.b;
                t2aVar3.v = true;
                t2aVar3.c(null, null);
                if (isAttachedToWindow()) {
                    this.e.b(this);
                    this.e.a0(0);
                }
            }
        }
        t2a t2aVar4 = this.e;
        int t = (t2aVar4 != null ? t2aVar4.t() : 0) + this.h + this.r;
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
                hy9 hy9Var = this.I;
                if (hy9Var == null) {
                    hy9Var = new hy9(this, b);
                    this.I = hy9Var;
                }
                removeCallbacks(hy9Var);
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
        fi7 fi7Var = this.c;
        if (fi7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            fi7 fi7Var2 = new fi7(this.a, tL_message, false, false);
            this.c = fi7Var2;
            fi7Var = fi7Var2;
        }
        fi7Var.k.rich_message = richMessage;
        t2a t2aVar = this.e;
        if (t2aVar != null) {
            t2aVar.f(this);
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

    public void setResourcesProvider(h8c h8cVar) {
        this.b = h8cVar;
        t2a t2aVar = this.e;
        if (t2aVar != null) {
            t2aVar.D = h8cVar;
        }
    }

    public void setTextSelectionHelper(m6c m6cVar) {
        this.w = m6cVar;
    }

    public void setTranslationLoading(boolean z) {
        this.s = z;
        t2a t2aVar = this.e;
        if (t2aVar != null) {
            t2aVar.O = z;
        }
        invalidate();
    }
}
