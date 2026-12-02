// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class j1a extends View {
    public i1a a;
    public final lm b;
    public final ul0 c;
    public o99 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final /* synthetic */ k1a s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1a(k1a k1aVar, Context context) {
        super(context);
        this.s = k1aVar;
        this.b = new lm(this, 0L, 260L, q53.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        g4f.a(this);
        wl0 wl0Var = k1aVar.w;
        if (wl0Var != null) {
            ul0 c = wl0Var.c(this, null, false);
            c.q(k1aVar.x);
            c.v(gl.M(5.0f));
            c.s = false;
            sl0 sl0Var = c.h0;
            if (sl0Var != null) {
                sl0Var.g(false);
            }
            zo8.r(c, gl.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        i1a i1aVar = this.a;
        if (i1aVar != null) {
            i1aVar.o = z;
            lm lmVar = this.b;
            if (z2) {
                i1aVar.h = i1aVar.M;
                i1aVar.f = i1aVar.N;
                i1aVar.g = i1aVar.O;
                lmVar.e(true, 0.0f);
            } else {
                lmVar.e(true, 1.0f);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.r) {
            return;
        }
        i1a i1aVar = this.a;
        if (i1aVar != null) {
            i1aVar.a();
        }
        this.r = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            i1a i1aVar = this.a;
            if (i1aVar != null) {
                i1aVar.b();
            }
            this.r = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        k1a k1aVar = this.s;
        Paint paint = k1aVar.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        i1a i1aVar = this.a;
        int i = i1aVar.A;
        int i2 = (height - i) / 2;
        ul0 ul0Var = this.c;
        if (ul0Var != null) {
            Rect rect = gl.Q;
            rect.set(width, i2, i1aVar.z + width, i + i2);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                p99.h(rectF2, rectF, this.f);
            }
            rect.inset(-gl.M(4.0f), -gl.M(4.0f));
            rect.right = gl.M(1.0f) + rect.right;
            ul0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            ul0Var.draw(canvas);
            atb atbVar = k1aVar.c;
            paint.setColor((atbVar == null ? !etb.I.o() : !atbVar.b()) ? -1 : 687865855);
            canvas.drawPath(this.f, paint);
            canvas.restore();
        }
        this.a.d(canvas, width, i2, this.b.e(false, 1.0f), 1.0f, false, false, 0.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M = gl.M(8.67f);
        i1a i1aVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M + (i1aVar != null ? i1aVar.z : gl.M(44.33f)), TLObject.FLAG_30), i2);
    }
}
