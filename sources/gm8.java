// default package

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gm8 implements jf7 {
    public final /* synthetic */ jn8 a;

    public gm8(jn8 jn8Var) {
        this.a = jn8Var;
    }

    @Override // jf7
    public final Paint.FontMetricsInt E() {
        return this.a.F1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override // jf7
    public final void J(TLRPC.TL_document tL_document, String str, Object obj) {
        jn8 jn8Var = this.a;
        el.X(jn8Var.g2, jn8Var.f1, 1, new gx0(this, tL_document, str, obj, (byte) 14));
    }

    @Override // jf7
    public final void W(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.F1.E1(i, i2, charSequence, z);
    }

    @Override // jf7
    public final void X(String str) {
        dm8 dm8Var = this.a.F1;
        dm8Var.b0();
        dm8Var.Y0.d(str);
    }

    @Override // jf7
    public final void t(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        jn8 jn8Var = this.a;
        el.X(jn8Var.g2, jn8Var.f1, 1, new s62(this, botInlineResult, z, i, (byte) 1));
    }
}
