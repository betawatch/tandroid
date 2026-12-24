// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class j7a extends View {
    public i7a a;
    public final gn b;
    public final qm0 c;
    public vf9 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final /* synthetic */ k7a s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7a(k7a k7aVar, Context context) {
        super(context);
        this.s = k7aVar;
        this.b = new gn(this, 0L, 260L, a73.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        cdf.a(this);
        sm0 sm0Var = k7aVar.w;
        if (sm0Var != null) {
            qm0 c = sm0Var.c(this, null, false);
            c.q(k7aVar.x);
            c.v(bm.M(5.0f));
            c.s = false;
            om0 om0Var = c.h0;
            if (om0Var != null) {
                om0Var.g(false);
            }
            vu8.s(c, bm.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        i7a i7aVar = this.a;
        if (i7aVar != null) {
            i7aVar.o = z;
            gn gnVar = this.b;
            if (z2) {
                i7aVar.h = i7aVar.M;
                i7aVar.f = i7aVar.N;
                i7aVar.g = i7aVar.O;
                gnVar.f(true, 0.0f);
            } else {
                gnVar.f(true, 1.0f);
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
        i7a i7aVar = this.a;
        if (i7aVar != null) {
            i7aVar.a();
        }
        this.r = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            i7a i7aVar = this.a;
            if (i7aVar != null) {
                i7aVar.b();
            }
            this.r = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        k7a k7aVar = this.s;
        Paint paint = k7aVar.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        i7a i7aVar = this.a;
        int i = i7aVar.A;
        int i2 = (height - i) / 2;
        qm0 qm0Var = this.c;
        if (qm0Var != null) {
            Rect rect = bm.Q;
            rect.set(width, i2, i7aVar.z + width, i + i2);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                wf9.h(rectF2, rectF, this.f);
            }
            rect.inset(-bm.M(4.0f), -bm.M(4.0f));
            rect.right = bm.M(1.0f) + rect.right;
            qm0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            qm0Var.draw(canvas);
            k0c k0cVar = k7aVar.c;
            paint.setColor((k0cVar == null ? !p0c.I.o() : !k0cVar.a()) ? -1 : 687865855);
            canvas.drawPath(this.f, paint);
            canvas.restore();
        }
        this.a.d(canvas, width, i2, this.b.f(false, 1.0f), 1.0f, false, false, 0.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M = bm.M(8.67f);
        i7a i7aVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M + (i7aVar != null ? i7aVar.z : bm.M(44.33f)), TLObject.FLAG_30), i2);
    }
}
