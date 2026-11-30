// default package

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p88 implements e47 {
    public final /* synthetic */ t98 a;

    public p88(t98 t98Var) {
        this.a = t98Var;
    }

    @Override // e47
    public final void B0(TLRPC.TL_document tL_document, String str, Object obj) {
        t98 t98Var = this.a;
        jj.X(t98Var.s2, t98Var.r1, 1, new ku0(this, tL_document, str, obj, (byte) 13));
    }

    @Override // e47
    public final void W0(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.R1.y1(i, i2, charSequence, z);
    }

    @Override // e47
    public final void e1(String str) {
        m88 m88Var = this.a.R1;
        m88Var.a0();
        m88Var.V0.d(str);
    }

    @Override // e47
    public final Paint.FontMetricsInt p0() {
        return this.a.R1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override // e47
    public final void v(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        t98 t98Var = this.a;
        jj.X(t98Var.s2, t98Var.r1, 1, new l32(this, i, botInlineResult, z, (byte) 1));
    }
}
