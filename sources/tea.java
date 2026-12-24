// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tea extends View {
    public sea a;
    public final io b;
    public final io0 c;
    public pm9 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final /* synthetic */ uea s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tea(uea ueaVar, Context context) {
        super(context);
        this.s = ueaVar;
        this.b = new io(this, 0L, 260L, m93.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        anf.a(this);
        ko0 ko0Var = ueaVar.w;
        if (ko0Var != null) {
            io0 c = ko0Var.c(this, null, false);
            c.q(ueaVar.x);
            c.v(cn.M(5.0f));
            c.s = false;
            go0 go0Var = c.k0;
            if (go0Var != null) {
                go0Var.g(false);
            }
            j19.s(c, cn.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        sea seaVar = this.a;
        if (seaVar != null) {
            seaVar.o = z;
            io ioVar = this.b;
            if (z2) {
                seaVar.h = seaVar.M;
                seaVar.f = seaVar.N;
                seaVar.g = seaVar.O;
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
        sea seaVar = this.a;
        if (seaVar != null) {
            seaVar.a();
        }
        this.r = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            sea seaVar = this.a;
            if (seaVar != null) {
                seaVar.b();
            }
            this.r = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        uea ueaVar = this.s;
        Paint paint = ueaVar.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        sea seaVar = this.a;
        int i = seaVar.A;
        int i2 = (height - i) / 2;
        io0 io0Var = this.c;
        if (io0Var != null) {
            Rect rect = cn.Q;
            rect.set(width, i2, seaVar.z + width, i + i2);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                qm9.h(rectF2, rectF, this.f);
            }
            rect.inset(-cn.M(4.0f), -cn.M(4.0f));
            rect.right = cn.M(1.0f) + rect.right;
            io0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            io0Var.draw(canvas);
            h8c h8cVar = ueaVar.c;
            paint.setColor((h8cVar == null ? !l8c.I.o() : !h8cVar.a()) ? -1 : 687865855);
            canvas.drawPath(this.f, paint);
            canvas.restore();
        }
        this.a.d(canvas, width, i2, this.b.f(false, 1.0f), 1.0f, false, false, 0.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M = cn.M(8.67f);
        sea seaVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M + (seaVar != null ? seaVar.z : cn.M(44.33f)), TLObject.FLAG_30), i2);
    }
}
