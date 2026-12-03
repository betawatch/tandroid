// default package

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ja8 implements x57 {
    public final /* synthetic */ ob8 a;

    public ja8(ob8 ob8Var) {
        this.a = ob8Var;
    }

    @Override // x57
    public final void F0(String str) {
        ga8 ga8Var = this.a.V1;
        ga8Var.a0();
        ga8Var.V0.d(str);
    }

    @Override // x57
    public final Paint.FontMetricsInt Z() {
        return this.a.V1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override // x57
    public final void m0(TLRPC.TL_document tL_document, String str, Object obj) {
        ob8 ob8Var = this.a;
        rj.X(ob8Var.w2, ob8Var.v1, 1, new jv0(this, tL_document, str, obj, (byte) 13));
    }

    @Override // x57
    public final void y(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        ob8 ob8Var = this.a;
        rj.X(ob8Var.w2, ob8Var.v1, 1, new p42(this, botInlineResult, z, i, (byte) 1));
    }

    @Override // x57
    public final void z0(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.V1.x1(i, i2, charSequence, z);
    }
}
