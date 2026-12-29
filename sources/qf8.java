// default package

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qf8 implements j97 {
    public final /* synthetic */ tg8 a;

    public qf8(tg8 tg8Var) {
        this.a = tg8Var;
    }

    @Override // j97
    public final void H0(String str) {
        nf8 nf8Var = this.a.F1;
        nf8Var.c0();
        nf8Var.Y0.d(str);
    }

    @Override // j97
    public final Paint.FontMetricsInt S() {
        return this.a.F1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override // j97
    public final void g0(TLRPC.TL_document tL_document, String str, Object obj) {
        tg8 tg8Var = this.a;
        qk.X(tg8Var.g2, tg8Var.f1, 1, new bw0(this, tL_document, str, obj, (byte) 14));
    }

    @Override // j97
    public final void t0(ntb ntbVar, boolean z, int i) {
        tg8 tg8Var = this.a;
        qk.X(tg8Var.g2, tg8Var.f1, 1, new o42(this, ntbVar, z, i, (byte) 1));
    }

    @Override // j97
    public final void x0(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.F1.E1(i, i2, charSequence, z);
    }
}
