// default package

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s78 implements w37 {
    public final /* synthetic */ x88 a;

    public s78(x88 x88Var) {
        this.a = x88Var;
    }

    @Override // w37
    public final void B0(TLRPC.TL_document tL_document, String str, Object obj) {
        x88 x88Var = this.a;
        jk.X(x88Var.s2, x88Var.r1, 1, new kv0(this, tL_document, str, obj, (byte) 13));
    }

    @Override // w37
    public final void W0(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.R1.A1(i, i2, charSequence, z);
    }

    @Override // w37
    public final void e1(String str) {
        p78 p78Var = this.a.R1;
        p78Var.a0();
        p78Var.V0.d(str);
    }

    @Override // w37
    public final Paint.FontMetricsInt p0() {
        return this.a.R1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override // w37
    public final void v(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        x88 x88Var = this.a;
        jk.X(x88Var.s2, x88Var.r1, 1, new h42(this, i, botInlineResult, z, (byte) 1));
    }
}
