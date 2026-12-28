// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class i81 extends dz0 {
    public static final /* synthetic */ int l1 = 0;
    public final /* synthetic */ byte k1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i81(int i, wie wieVar, Context context, boolean z) {
        super(i, wieVar, context, z);
        this.k1 = (byte) 2;
    }

    @Override // dz0
    public final boolean A() {
        switch (this.k1) {
            case 0:
                return false;
            default:
                return super.A();
        }
    }

    @Override // dz0
    public final void m0() {
        switch (this.k1) {
            case 2:
                super.m0();
                try {
                    int u0 = aje.u0(aje.b5, this.K0);
                    if (this.I0 != u0) {
                        E(u0);
                        break;
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
                break;
            default:
                super.m0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i81(byte b, Context context, boolean z) {
        super(context, z);
        this.k1 = b;
    }
}
