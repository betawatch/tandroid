// default package

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uk8 implements wd7 {
    public final /* synthetic */ xl8 a;

    public uk8(xl8 xl8Var) {
        this.a = xl8Var;
    }

    @Override // wd7
    public final Paint.FontMetricsInt F() {
        return this.a.F1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override // wd7
    public final void Q(TLRPC.TL_document tL_document, String str, Object obj) {
        xl8 xl8Var = this.a;
        ek.X(xl8Var.g2, xl8Var.f1, 1, new hw0(this, tL_document, str, obj, (byte) 14));
    }

    @Override // wd7
    public final void W(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.F1.A1(i, i2, charSequence, z);
    }

    @Override // wd7
    public final void X(String str) {
        rk8 rk8Var = this.a.F1;
        rk8Var.a0();
        rk8Var.Y0.d(str);
    }

    @Override // wd7
    public final void s(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        xl8 xl8Var = this.a;
        ek.X(xl8Var.g2, xl8Var.f1, 1, new v52(this, botInlineResult, z, i, (byte) 1));
    }
}
