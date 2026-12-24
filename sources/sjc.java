// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sjc implements e6, bq7, u22, x78, lo9 {
    public final /* synthetic */ qkc a;

    public /* synthetic */ sjc(qkc qkcVar) {
        this.a = qkcVar;
    }

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        int i = rqdVar.a.f(519).d;
        qkc qkcVar = this.a;
        qkcVar.k1 = i;
        mkc mkcVar = qkcVar.v0;
        if (mkcVar != null) {
            mkcVar.setPadding(0, 0, 0, i);
        }
        uic uicVar = qkcVar.n;
        if (uicVar != null) {
            ((TextView) uicVar.d).setTranslationY((-qkcVar.k1) - qkcVar.j1);
        }
        qkcVar.h.setTranslationY(((-qkcVar.b1) - qkcVar.k1) - qkcVar.j1);
        qkcVar.K0();
        return rqd.b;
    }

    @Override // bq7
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.S0(tL_error);
    }

    @Override // lo9
    public final boolean f(float f, float f2, int i, View view) {
        return this.a.R0(view, f);
    }

    @Override // u22
    public final void g(boolean z, boolean z2) {
        qkc qkcVar = this.a;
        qkcVar.Y0.j(qkcVar.V0.b(), z, z2);
    }

    @Override // e6
    public final void l(Canvas canvas, float f, Rect rect, Paint paint) {
        if (yxa.f()) {
            qkc qkcVar = this.a;
            if (qkcVar.m1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                qkcVar.m1.h(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
                canvas.restore();
                int alpha = paint.getAlpha();
                paint.setAlpha(j38.H2);
                canvas.drawRect(rect, paint);
                paint.setAlpha(alpha);
                return;
            }
        }
        canvas.drawRect(rect, paint);
    }

    @Override // lo9
    public final void e() {
    }

    @Override // lo9
    public final void j(float f) {
    }
}
