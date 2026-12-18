// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mhc implements e6, qo7, x12, i68, sm9 {
    public final /* synthetic */ lic a;

    public /* synthetic */ mhc(lic licVar) {
        this.a = licVar;
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        int i = codVar.a.f(519).d;
        lic licVar = this.a;
        licVar.k1 = i;
        hic hicVar = licVar.v0;
        if (hicVar != null) {
            hicVar.setPadding(0, 0, 0, i);
        }
        ogc ogcVar = licVar.n;
        if (ogcVar != null) {
            ((TextView) ogcVar.d).setTranslationY((-licVar.k1) - licVar.j1);
        }
        licVar.h.setTranslationY(((-licVar.b1) - licVar.k1) - licVar.j1);
        licVar.K0();
        return cod.b;
    }

    @Override // qo7
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.S0(tL_error);
    }

    @Override // sm9
    public final boolean f(float f, float f2, int i, View view) {
        return this.a.R0(view, f);
    }

    @Override // x12
    public final void g(boolean z, boolean z2) {
        lic licVar = this.a;
        licVar.Y0.j(licVar.V0.b(), z, z2);
    }

    @Override // e6
    public final void i(Canvas canvas, float f, Rect rect, Paint paint) {
        if (hwa.f()) {
            lic licVar = this.a;
            if (licVar.m1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                licVar.m1.t(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
                canvas.restore();
                int alpha = paint.getAlpha();
                paint.setAlpha(v18.H2);
                canvas.drawRect(rect, paint);
                paint.setAlpha(alpha);
                return;
            }
        }
        canvas.drawRect(rect, paint);
    }

    @Override // sm9
    public final void e() {
    }

    @Override // sm9
    public final void j(float f) {
    }
}
