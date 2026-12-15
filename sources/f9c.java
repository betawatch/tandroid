// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f9c implements e6, zi7, v02, yz7, xf9 {
    public final /* synthetic */ dac a;

    public /* synthetic */ f9c(dac dacVar) {
        this.a = dacVar;
    }

    @Override // zi7
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.L0(tL_error);
    }

    @Override // v02
    public final void d(boolean z, boolean z2) {
        dac dacVar = this.a;
        dacVar.V0.j(dacVar.S0.b(), z, z2);
    }

    @Override // xf9
    public final boolean g(float f, float f2, int i, View view) {
        return this.a.K0(view, f);
    }

    @Override // e6
    public final void i(Canvas canvas, float f, Rect rect, Paint paint) {
        if (joa.f()) {
            dac dacVar = this.a;
            if (dacVar.j1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                dacVar.j1.J(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
                canvas.restore();
                int alpha = paint.getAlpha();
                paint.setAlpha(uv7.H2);
                canvas.drawRect(rect, paint);
                paint.setAlpha(alpha);
                return;
            }
        }
        canvas.drawRect(rect, paint);
    }

    @Override // yz7
    public final rdd r1(View view, rdd rddVar) {
        int i = rddVar.a.f(519).d;
        dac dacVar = this.a;
        dacVar.h1 = i;
        z9c z9cVar = dacVar.s0;
        if (z9cVar != null) {
            z9cVar.setPadding(0, 0, 0, i);
        }
        h8c h8cVar = dacVar.n;
        if (h8cVar != null) {
            ((TextView) h8cVar.d).setTranslationY((-dacVar.h1) - dacVar.g1);
        }
        dacVar.h.setTranslationY(((-dacVar.Y0) - dacVar.h1) - dacVar.g1);
        dacVar.D0();
        return rdd.b;
    }

    @Override // xf9
    public final void e() {
    }

    @Override // xf9
    public final void h(float f) {
    }
}
