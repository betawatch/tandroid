// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ubc implements e6, bk7, o02, l18, sh9 {
    public final /* synthetic */ scc a;

    public /* synthetic */ ubc(scc sccVar) {
        this.a = sccVar;
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        int i = bhdVar.a.f(519).d;
        scc sccVar = this.a;
        sccVar.h1 = i;
        occ occVar = sccVar.s0;
        if (occVar != null) {
            occVar.setPadding(0, 0, 0, i);
        }
        wac wacVar = sccVar.n;
        if (wacVar != null) {
            ((TextView) wacVar.d).setTranslationY((-sccVar.h1) - sccVar.g1);
        }
        sccVar.h.setTranslationY(((-sccVar.Y0) - sccVar.h1) - sccVar.g1);
        sccVar.D0();
        return bhd.b;
    }

    @Override // bk7
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.L0(tL_error);
    }

    @Override // e6
    public final void c(Canvas canvas, float f, Rect rect, Paint paint) {
        if (hqa.f()) {
            scc sccVar = this.a;
            if (sccVar.j1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                sccVar.j1.f(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
                canvas.restore();
                int alpha = paint.getAlpha();
                paint.setAlpha(xw7.H2);
                canvas.drawRect(rect, paint);
                paint.setAlpha(alpha);
                return;
            }
        }
        canvas.drawRect(rect, paint);
    }

    @Override // o02
    public final void d(boolean z, boolean z2) {
        scc sccVar = this.a;
        sccVar.V0.j(sccVar.S0.b(), z, z2);
    }

    @Override // sh9
    public final boolean f(float f, float f2, int i, View view) {
        return this.a.K0(view, f);
    }

    @Override // sh9
    public final void g() {
    }

    @Override // sh9
    public final void m(float f) {
    }
}
