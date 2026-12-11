// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class b7c implements e6, wh7, v02, ty7, pe9 {
    public final /* synthetic */ z7c a;

    public /* synthetic */ b7c(z7c z7cVar) {
        this.a = z7cVar;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        int i = kbdVar.a.f(519).d;
        z7c z7cVar = this.a;
        z7cVar.h1 = i;
        v7c v7cVar = z7cVar.s0;
        if (v7cVar != null) {
            v7cVar.setPadding(0, 0, 0, i);
        }
        d6c d6cVar = z7cVar.n;
        if (d6cVar != null) {
            ((TextView) d6cVar.d).setTranslationY((-z7cVar.h1) - z7cVar.g1);
        }
        z7cVar.h.setTranslationY(((-z7cVar.Y0) - z7cVar.h1) - z7cVar.g1);
        z7cVar.D0();
        return kbd.b;
    }

    @Override // wh7
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.L0(tL_error);
    }

    @Override // pe9
    public final boolean c(float f, float f2, int i, View view) {
        return this.a.K0(view, f);
    }

    @Override // v02
    public final void e(boolean z, boolean z2) {
        z7c z7cVar = this.a;
        z7cVar.V0.j(z7cVar.S0.b(), z, z2);
    }

    @Override // e6
    public final void j(Canvas canvas, float f, Rect rect, Paint paint) {
        if (uma.f()) {
            z7c z7cVar = this.a;
            if (z7cVar.j1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                z7cVar.j1.P(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
                canvas.restore();
                int alpha = paint.getAlpha();
                paint.setAlpha(ru7.H2);
                canvas.drawRect(rect, paint);
                paint.setAlpha(alpha);
                return;
            }
        }
        canvas.drawRect(rect, paint);
    }

    @Override // pe9
    public final void g() {
    }

    @Override // pe9
    public final void n(float f) {
    }
}
