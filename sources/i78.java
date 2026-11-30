// default package

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class i78 implements c37 {
    public final /* synthetic */ m88 a;

    public i78(m88 m88Var) {
        this.a = m88Var;
    }

    @Override // c37
    public final void H0(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.L1.y1(i, i2, charSequence, z);
    }

    @Override // c37
    public final void T0(String str) {
        f78 f78Var = this.a.L1;
        f78Var.Z();
        f78Var.V0.d(str);
    }

    @Override // c37
    public final void m0(TLRPC.TL_document tL_document, String str, Object obj) {
        m88 m88Var = this.a;
        ij.X(m88Var.m2, m88Var.l1, 1, new ku0(this, tL_document, str, obj, (byte) 13));
    }

    @Override // c37
    public final void s(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        m88 m88Var = this.a;
        ij.X(m88Var.m2, m88Var.l1, 1, new l32(this, i, botInlineResult, z, (byte) 1));
    }

    @Override // c37
    public final Paint.FontMetricsInt w() {
        return this.a.L1.getEditField().getPaint().getFontMetricsInt();
    }
}
