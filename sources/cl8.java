// default package

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cl8 implements ne7 {
    public final /* synthetic */ fm8 a;

    public cl8(fm8 fm8Var) {
        this.a = fm8Var;
    }

    @Override // ne7
    public final void C0(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.F1.E1(i, i2, charSequence, z);
    }

    @Override // ne7
    public final void L0(String str) {
        yk8 yk8Var = this.a.F1;
        yk8Var.b0();
        yk8Var.Y0.d(str);
    }

    @Override // ne7
    public final Paint.FontMetricsInt W() {
        return this.a.F1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override // ne7
    public final void j0(TLRPC.TL_document tL_document, String str, Object obj) {
        fm8 fm8Var = this.a;
        dl.X(fm8Var.g2, fm8Var.f1, 1, new bx0(this, tL_document, str, obj, (byte) 14));
    }

    @Override // ne7
    public final void w(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
        fm8 fm8Var = this.a;
        dl.X(fm8Var.g2, fm8Var.f1, 1, new k62(this, botInlineResult, z, i, (byte) 1));
    }
}
