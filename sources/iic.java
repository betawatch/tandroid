// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class iic implements e6, op7, s22, a78, ln9 {
    public final /* synthetic */ gjc a;

    public /* synthetic */ iic(gjc gjcVar) {
        this.a = gjcVar;
    }

    @Override // op7
    public final boolean b(TLRPC.TL_error tL_error) {
        return this.a.S0(tL_error);
    }

    @Override // ln9
    public final boolean f(float f, float f2, int i, View view) {
        return this.a.R0(view, f);
    }

    @Override // s22
    public final void g(boolean z, boolean z2) {
        gjc gjcVar = this.a;
        gjcVar.Y0.j(gjcVar.V0.b(), z, z2);
    }

    @Override // e6
    public final void i(Canvas canvas, float f, Rect rect, Paint paint) {
        if (xwa.f()) {
            gjc gjcVar = this.a;
            if (gjcVar.m1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                gjcVar.m1.h(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
                canvas.restore();
                int alpha = paint.getAlpha();
                paint.setAlpha(v28.H2);
                canvas.drawRect(rect, paint);
                paint.setAlpha(alpha);
                return;
            }
        }
        canvas.drawRect(rect, paint);
    }

    @Override // a78
    public final ipd z1(View view, ipd ipdVar) {
        int i = ipdVar.a.f(519).d;
        gjc gjcVar = this.a;
        gjcVar.k1 = i;
        cjc cjcVar = gjcVar.v0;
        if (cjcVar != null) {
            cjcVar.setPadding(0, 0, 0, i);
        }
        khc khcVar = gjcVar.n;
        if (khcVar != null) {
            ((TextView) khcVar.d).setTranslationY((-gjcVar.k1) - gjcVar.j1);
        }
        gjcVar.h.setTranslationY(((-gjcVar.b1) - gjcVar.k1) - gjcVar.j1);
        gjcVar.K0();
        return ipd.b;
    }

    @Override // ln9
    public final void e() {
    }

    @Override // ln9
    public final void j(float f) {
    }
}
