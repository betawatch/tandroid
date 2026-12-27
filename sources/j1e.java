// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j1e implements e6, ip7, m22, v68, gn9 {
    public final /* synthetic */ h2e a;

    public /* synthetic */ j1e(h2e h2eVar) {
        this.a = h2eVar;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        int i = h8fVar.a.f(519).d;
        h2e h2eVar = this.a;
        h2eVar.k1 = i;
        d2e d2eVar = h2eVar.v0;
        if (d2eVar != null) {
            d2eVar.setPadding(0, 0, 0, i);
        }
        l0e l0eVar = h2eVar.n;
        if (l0eVar != null) {
            ((TextView) l0eVar.d).setTranslationY((-h2eVar.k1) - h2eVar.j1);
        }
        h2eVar.h.setTranslationY(((-h2eVar.b1) - h2eVar.k1) - h2eVar.j1);
        h2eVar.K0();
        return h8f.b;
    }

    @Override // ip7
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.S0(tL_error);
    }

    @Override // gn9
    public final boolean d(float f, float f2, int i, View view) {
        return this.a.R0(view, f);
    }

    @Override // m22
    public final void f(boolean z, boolean z2) {
        h2e h2eVar = this.a;
        h2eVar.Y0.j(h2eVar.V0.b(), z, z2);
    }

    @Override // e6
    public final void i(Canvas canvas, float f, Rect rect, Paint paint) {
        if (pwa.f()) {
            h2e h2eVar = this.a;
            if (h2eVar.m1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                h2eVar.m1.h(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
                canvas.restore();
                int alpha = paint.getAlpha();
                paint.setAlpha(q28.H2);
                canvas.drawRect(rect, paint);
                paint.setAlpha(alpha);
                return;
            }
        }
        canvas.drawRect(rect, paint);
    }

    @Override // gn9
    public final void g() {
    }

    @Override // gn9
    public final void j(float f) {
    }
}
