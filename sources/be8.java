// default package

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class be8 implements e87 {
    public final /* synthetic */ ff8 a;

    public be8(ff8 ff8Var) {
        this.a = ff8Var;
    }

    @Override // e87
    public final void F(TLRPC.TL_document tL_document, String str, Object obj) {
        ff8 ff8Var = this.a;
        dk.X(ff8Var.d2, ff8Var.c1, 1, new tv0(this, tL_document, str, obj, (byte) 14));
    }

    @Override // e87
    public final void J(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.C1.x1(i, i2, charSequence, z);
    }

    @Override // e87
    public final void L(String str) {
        yd8 yd8Var = this.a.C1;
        yd8Var.a0();
        yd8Var.V0.d(str);
    }

    @Override // e87
    public final void f(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        ff8 ff8Var = this.a;
        dk.X(ff8Var.d2, ff8Var.c1, 1, new t42(this, botInlineResult, z, i, (byte) 1));
    }

    @Override // e87
    public final Paint.FontMetricsInt x() {
        return this.a.C1.getEditField().getPaint().getFontMetricsInt();
    }
}
