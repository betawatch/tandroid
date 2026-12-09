// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l4a extends View {
    public k4a a;
    public final gn b;
    public final qm0 c;
    public bd9 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final /* synthetic */ m4a s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4a(m4a m4aVar, Context context) {
        super(context);
        this.s = m4aVar;
        this.b = new gn(this, 0L, 260L, t63.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        w7f.a(this);
        sm0 sm0Var = m4aVar.w;
        if (sm0Var != null) {
            qm0 c = sm0Var.c(this, null, false);
            c.q(m4aVar.x);
            c.v(bm.M(5.0f));
            c.s = false;
            om0 om0Var = c.j0;
            if (om0Var != null) {
                om0Var.g(false);
            }
            js8.r(c, bm.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        k4a k4aVar = this.a;
        if (k4aVar != null) {
            k4aVar.o = z;
            gn gnVar = this.b;
            if (z2) {
                k4aVar.h = k4aVar.M;
                k4aVar.f = k4aVar.N;
                k4aVar.g = k4aVar.O;
                gnVar.e(true, 0.0f);
            } else {
                gnVar.e(true, 1.0f);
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
        k4a k4aVar = this.a;
        if (k4aVar != null) {
            k4aVar.a();
        }
        this.r = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            k4a k4aVar = this.a;
            if (k4aVar != null) {
                k4aVar.b();
            }
            this.r = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        m4a m4aVar = this.s;
        Paint paint = m4aVar.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        k4a k4aVar = this.a;
        int i = k4aVar.A;
        int i2 = (height - i) / 2;
        qm0 qm0Var = this.c;
        if (qm0Var != null) {
            Rect rect = bm.Q;
            rect.set(width, i2, k4aVar.z + width, i + i2);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                cd9.h(rectF2, rectF, this.f);
            }
            rect.inset(-bm.M(4.0f), -bm.M(4.0f));
            rect.right = bm.M(1.0f) + rect.right;
            qm0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            qm0Var.draw(canvas);
            iwb iwbVar = m4aVar.c;
            paint.setColor((iwbVar == null ? !nwb.I.o() : !iwbVar.b()) ? -1 : 687865855);
            canvas.drawPath(this.f, paint);
            canvas.restore();
        }
        this.a.d(canvas, width, i2, this.b.e(false, 1.0f), 1.0f, false, false, 0.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M = bm.M(8.67f);
        k4a k4aVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M + (k4aVar != null ? k4aVar.z : bm.M(44.33f)), TLObject.FLAG_30), i2);
    }
}
