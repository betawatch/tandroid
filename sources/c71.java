// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class c71 extends yx0 {
    public static final /* synthetic */ int i1 = 0;
    public final /* synthetic */ byte h1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c71(int i, atb atbVar, Context context, boolean z) {
        super(i, atbVar, context, z);
        this.h1 = (byte) 2;
    }

    @Override // yx0
    public final boolean C() {
        switch (this.h1) {
            case 0:
                return false;
            default:
                return super.C();
        }
    }

    @Override // yx0
    public final void l0() {
        switch (this.h1) {
            case 2:
                super.l0();
                try {
                    int v0 = etb.v0(etb.h5, this.H0);
                    if (this.F0 != v0) {
                        H(v0);
                        break;
                    }
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
                break;
            default:
                super.l0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c71(byte b, Context context, boolean z) {
        super(context, z);
        this.h1 = b;
    }
}
