// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class t91 extends i01 {
    public static final /* synthetic */ int l1 = 0;
    public final /* synthetic */ byte k1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t91(int i, h8c h8cVar, Context context, boolean z) {
        super(i, h8cVar, context, z);
        this.k1 = (byte) 2;
    }

    @Override // i01
    public final boolean B() {
        switch (this.k1) {
            case 0:
                return false;
            default:
                return super.B();
        }
    }

    @Override // i01
    public final void l0() {
        switch (this.k1) {
            case 2:
                super.l0();
                try {
                    int u0 = l8c.u0(l8c.b5, this.K0);
                    if (this.I0 != u0) {
                        F(u0);
                        break;
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
                break;
            default:
                super.l0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t91(byte b, Context context, boolean z) {
        super(context, z);
        this.k1 = b;
    }
}
