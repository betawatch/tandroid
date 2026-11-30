// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class r61 extends nx0 {
    public static final /* synthetic */ int m1 = 0;
    public final /* synthetic */ byte l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r61(int i, trb trbVar, Context context, boolean z) {
        super(i, trbVar, context, z);
        this.l1 = (byte) 2;
    }

    @Override // nx0
    public final boolean E() {
        switch (this.l1) {
            case 0:
                return false;
            default:
                return super.E();
        }
    }

    @Override // nx0
    public final void q0() {
        switch (this.l1) {
            case 2:
                super.q0();
                try {
                    int v0 = xrb.v0(xrb.h5, this.J0);
                    if (this.H0 != v0) {
                        K(v0);
                        break;
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
                break;
            default:
                super.q0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r61(byte b, Context context, boolean z) {
        super(context, z);
        this.l1 = b;
    }
}
