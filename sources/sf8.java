// default package

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class sf8 implements i97 {
    public final /* synthetic */ vg8 a;

    public sf8(vg8 vg8Var) {
        this.a = vg8Var;
    }

    @Override // i97
    public final void E(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.C1.y1(i, i2, charSequence, z);
    }

    @Override // i97
    public final void I(String str) {
        pf8 pf8Var = this.a.C1;
        pf8Var.a0();
        pf8Var.V0.d(str);
    }

    @Override // i97
    public final void k(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        vg8 vg8Var = this.a;
        dk.X(vg8Var.d2, vg8Var.c1, 1, new n42(this, botInlineResult, z, i, (byte) 1));
    }

    @Override // i97
    public final Paint.FontMetricsInt r() {
        return this.a.C1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override // i97
    public final void z(TLRPC.TL_document tL_document, String str, Object obj) {
        vg8 vg8Var = this.a;
        dk.X(vg8Var.d2, vg8Var.c1, 1, new pv0(this, tL_document, str, obj, (byte) 14));
    }
}
