// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class q4a extends View {
    public p4a a;
    public final sn b;
    public final in0 c;
    public id9 d;
    public boolean e;
    private final Path f;
    public final RectF h;
    public final RectF n;
    public boolean r;
    public final /* synthetic */ r4a s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4a(r4a r4aVar, Context context) {
        super(context);
        this.s = r4aVar;
        this.b = new sn(this, 0L, 260L, h63.h);
        this.f = new Path();
        this.h = new RectF();
        this.n = new RectF();
        cxh.a(this);
        kn0 kn0Var = r4aVar.w;
        if (kn0Var != null) {
            in0 c = kn0Var.c(this, null, false);
            c.q(r4aVar.x);
            c.v(nm.M(5.0f));
            c.s = false;
            gn0 gn0Var = c.k0;
            if (gn0Var != null) {
                gn0Var.g(false);
            }
            vs8.s(c, nm.M(6.0f), 4.0f);
            this.c = c;
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        p4a p4aVar = this.a;
        if (p4aVar != null) {
            p4aVar.o = z;
            sn snVar = this.b;
            if (z2) {
                p4aVar.h = p4aVar.M;
                p4aVar.f = p4aVar.N;
                p4aVar.g = p4aVar.O;
                snVar.f(true, 0.0f);
            } else {
                snVar.f(true, 1.0f);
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
        p4a p4aVar = this.a;
        if (p4aVar != null) {
            p4aVar.a();
        }
        this.r = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.r) {
            p4a p4aVar = this.a;
            if (p4aVar != null) {
                p4aVar.b();
            }
            this.r = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        r4a r4aVar = this.s;
        Paint paint = r4aVar.y;
        int width = (getWidth() - this.a.z) / 2;
        int height = getHeight();
        p4a p4aVar = this.a;
        int i = p4aVar.A;
        int i2 = (height - i) / 2;
        in0 in0Var = this.c;
        if (in0Var != null) {
            Rect rect = nm.Q;
            rect.set(width, i2, p4aVar.z + width, i + i2);
            RectF rectF = this.n;
            rectF.set(rect);
            RectF rectF2 = this.h;
            if (!rectF.equals(rectF2)) {
                rectF2.set(rectF);
                jd9.h(rectF2, rectF, this.f);
            }
            rect.inset(-nm.M(4.0f), -nm.M(4.0f));
            rect.right = nm.M(1.0f) + rect.right;
            in0Var.setBounds(rect);
            canvas.save();
            canvas.clipPath(this.f);
            in0Var.draw(canvas);
            wie wieVar = r4aVar.c;
            paint.setColor((wieVar == null ? !aje.I.o() : !wieVar.a()) ? -1 : 687865855);
            canvas.drawPath(this.f, paint);
            canvas.restore();
        }
        this.a.d(canvas, width, i2, this.b.f(false, 1.0f), 1.0f, false, false, 0.0f);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M = nm.M(8.67f);
        p4a p4aVar = this.a;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M + (p4aVar != null ? p4aVar.z : nm.M(44.33f)), TLObject.FLAG_30), i2);
    }
}
