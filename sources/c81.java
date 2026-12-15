// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class c81 extends vy0 {
    public static final /* synthetic */ int i1 = 0;
    public final /* synthetic */ byte h1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c81(int i, rxb rxbVar, Context context, boolean z) {
        super(i, rxbVar, context, z);
        this.h1 = (byte) 2;
    }

    @Override // vy0
    public final boolean B() {
        switch (this.h1) {
            case 0:
                return false;
            default:
                return super.B();
        }
    }

    @Override // vy0
    public final void l0() {
        switch (this.h1) {
            case 2:
                super.l0();
                try {
                    int u0 = vxb.u0(vxb.b5, this.H0);
                    if (this.F0 != u0) {
                        H(u0);
                        break;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
                break;
            default:
                super.l0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c81(byte b, Context context, boolean z) {
        super(context, z);
        this.h1 = b;
    }
}
