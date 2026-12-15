// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b9c implements e6, wi7, v02, vz7, uf9 {
    public final /* synthetic */ z9c a;

    public /* synthetic */ b9c(z9c z9cVar) {
        this.a = z9cVar;
    }

    @Override // wi7
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.L0(tL_error);
    }

    @Override // v02
    public final void d(boolean z, boolean z2) {
        z9c z9cVar = this.a;
        z9cVar.V0.j(z9cVar.S0.b(), z, z2);
    }

    @Override // uf9
    public final boolean g(float f, float f2, int i, View view) {
        return this.a.K0(view, f);
    }

    @Override // e6
    public final void i(Canvas canvas, float f, Rect rect, Paint paint) {
        if (goa.f()) {
            z9c z9cVar = this.a;
            if (z9cVar.j1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                z9cVar.j1.J(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
                canvas.restore();
                int alpha = paint.getAlpha();
                paint.setAlpha(rv7.H2);
                canvas.drawRect(rect, paint);
                paint.setAlpha(alpha);
                return;
            }
        }
        canvas.drawRect(rect, paint);
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        int i = nddVar.a.f(519).d;
        z9c z9cVar = this.a;
        z9cVar.h1 = i;
        v9c v9cVar = z9cVar.s0;
        if (v9cVar != null) {
            v9cVar.setPadding(0, 0, 0, i);
        }
        d8c d8cVar = z9cVar.n;
        if (d8cVar != null) {
            ((TextView) d8cVar.d).setTranslationY((-z9cVar.h1) - z9cVar.g1);
        }
        z9cVar.h.setTranslationY(((-z9cVar.Y0) - z9cVar.h1) - z9cVar.g1);
        z9cVar.D0();
        return ndd.b;
    }

    @Override // uf9
    public final void e() {
    }

    @Override // uf9
    public final void h(float f) {
    }
}
