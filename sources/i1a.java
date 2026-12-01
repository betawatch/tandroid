// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class i1a extends View {
    public h1a a;
    public final lm b;
    public final ul0 c;
    public m99 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final /* synthetic */ j1a s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1a(j1a j1aVar, Context context) {
        super(context);
        this.s = j1aVar;
        this.b = new lm(this, 0L, 260L, q53.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        f4f.a(this);
        wl0 wl0Var = j1aVar.w;
        if (wl0Var != null) {
            ul0 c = wl0Var.c(this, null, false);
            c.q(j1aVar.x);
            c.v(gl.M(5.0f));
            c.s = false;
            sl0 sl0Var = c.h0;
            if (sl0Var != null) {
                sl0Var.g(false);
            }
            yo8.r(c, gl.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        h1a h1aVar = this.a;
        if (h1aVar != null) {
            h1aVar.o = z;
            lm lmVar = this.b;
            if (z2) {
                h1aVar.h = h1aVar.M;
                h1aVar.f = h1aVar.N;
                h1aVar.g = h1aVar.O;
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
        h1a h1aVar = this.a;
        if (h1aVar != null) {
            h1aVar.a();
        }
        this.r = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            h1a h1aVar = this.a;
            if (h1aVar != null) {
                h1aVar.b();
            }
            this.r = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        j1a j1aVar = this.s;
        Paint paint = j1aVar.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        h1a h1aVar = this.a;
        int i = h1aVar.A;
        int i2 = (height - i) / 2;
        ul0 ul0Var = this.c;
        if (ul0Var != null) {
            Rect rect = gl.Q;
            rect.set(width, i2, h1aVar.z + width, i + i2);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                n99.h(rectF2, rectF, this.f);
            }
            rect.inset(-gl.M(4.0f), -gl.M(4.0f));
            rect.right = gl.M(1.0f) + rect.right;
            ul0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            ul0Var.draw(canvas);
            ysb ysbVar = j1aVar.c;
            paint.setColor((ysbVar == null ? !ctb.I.o() : !ysbVar.b()) ? -1 : 687865855);
            canvas.drawPath(this.f, paint);
            canvas.restore();
        }
        this.a.d(canvas, width, i2, this.b.e(false, 1.0f), 1.0f, false, false, 0.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M = gl.M(8.67f);
        h1a h1aVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M + (h1aVar != null ? h1aVar.z : gl.M(44.33f)), TLObject.FLAG_30), i2);
    }
}
