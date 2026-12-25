// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tda extends View {
    public sda a;
    public final io b;
    public final ho0 c;
    public pl9 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final /* synthetic */ uda s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tda(uda udaVar, Context context) {
        super(context);
        this.s = udaVar;
        this.b = new io(this, 0L, 260L, k93.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        slf.a(this);
        jo0 jo0Var = udaVar.w;
        if (jo0Var != null) {
            ho0 c = jo0Var.c(this, null, false);
            c.q(udaVar.x);
            c.v(cn.M(5.0f));
            c.s = false;
            fo0 fo0Var = c.k0;
            if (fo0Var != null) {
                fo0Var.g(false);
            }
            k09.s(c, cn.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        sda sdaVar = this.a;
        if (sdaVar != null) {
            sdaVar.o = z;
            io ioVar = this.b;
            if (z2) {
                sdaVar.h = sdaVar.M;
                sdaVar.f = sdaVar.N;
                sdaVar.g = sdaVar.O;
                ioVar.f(true, 0.0f);
            } else {
                ioVar.f(true, 1.0f);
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
        sda sdaVar = this.a;
        if (sdaVar != null) {
            sdaVar.a();
        }
        this.r = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            sda sdaVar = this.a;
            if (sdaVar != null) {
                sdaVar.b();
            }
            this.r = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        uda udaVar = this.s;
        Paint paint = udaVar.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        sda sdaVar = this.a;
        int i = sdaVar.A;
        int i2 = (height - i) / 2;
        ho0 ho0Var = this.c;
        if (ho0Var != null) {
            Rect rect = cn.Q;
            rect.set(width, i2, sdaVar.z + width, i + i2);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                ql9.h(rectF2, rectF, this.f);
            }
            rect.inset(-cn.M(4.0f), -cn.M(4.0f));
            rect.right = cn.M(1.0f) + rect.right;
            ho0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            ho0Var.draw(canvas);
            z6c z6cVar = udaVar.c;
            paint.setColor((z6cVar == null ? !d7c.I.o() : !z6cVar.a()) ? -1 : 687865855);
            canvas.drawPath(this.f, paint);
            canvas.restore();
        }
        this.a.d(canvas, width, i2, this.b.f(false, 1.0f), 1.0f, false, false, 0.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M = cn.M(8.67f);
        sda sdaVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M + (sdaVar != null ? sdaVar.z : cn.M(44.33f)), TLObject.FLAG_30), i2);
    }
}
