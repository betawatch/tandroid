// default package

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ja8 implements w57 {
    public final /* synthetic */ ob8 a;

    public ja8(ob8 ob8Var) {
        this.a = ob8Var;
    }

    @Override // w57
    public final void F0(String str) {
        ga8 ga8Var = this.a.V1;
        ga8Var.a0();
        ga8Var.V0.d(str);
    }

    @Override // w57
    public final Paint.FontMetricsInt Z() {
        return this.a.V1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override // w57
    public final void m0(TLRPC.TL_document tL_document, String str, Object obj) {
        ob8 ob8Var = this.a;
        qj.X(ob8Var.w2, ob8Var.v1, 1, new iv0(this, tL_document, str, obj, (byte) 13));
    }

    @Override // w57
    public final void y(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        ob8 ob8Var = this.a;
        qj.X(ob8Var.w2, ob8Var.v1, 1, new o42(this, botInlineResult, z, i, (byte) 1));
    }

    @Override // w57
    public final void z0(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.V1.y1(i, i2, charSequence, z);
    }
}
