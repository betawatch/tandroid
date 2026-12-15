// default package

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class de8 implements g87 {
    public final /* synthetic */ hf8 a;

    public de8(hf8 hf8Var) {
        this.a = hf8Var;
    }

    @Override // g87
    public final void F(TLRPC.TL_document tL_document, String str, Object obj) {
        hf8 hf8Var = this.a;
        dk.X(hf8Var.d2, hf8Var.c1, 1, new tv0(this, tL_document, str, obj, (byte) 14));
    }

    @Override // g87
    public final void J(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.C1.x1(i, i2, charSequence, z);
    }

    @Override // g87
    public final void L(String str) {
        ae8 ae8Var = this.a.C1;
        ae8Var.a0();
        ae8Var.V0.d(str);
    }

    @Override // g87
    public final void f(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        hf8 hf8Var = this.a;
        dk.X(hf8Var.d2, hf8Var.c1, 1, new t42(this, botInlineResult, z, i, (byte) 1));
    }

    @Override // g87
    public final Paint.FontMetricsInt x() {
        return this.a.C1.getEditField().getPaint().getFontMetricsInt();
    }
}
