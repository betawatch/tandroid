// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class q71 extends my0 {
    public static final /* synthetic */ int m1 = 0;
    public final /* synthetic */ byte l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q71(int i, wqb wqbVar, Context context, boolean z) {
        super(i, wqbVar, context, z);
        this.l1 = (byte) 2;
    }

    @Override // my0
    public final boolean E() {
        switch (this.l1) {
            case 0:
                return false;
            default:
                return super.E();
        }
    }

    @Override // my0
    public final void q0() {
        switch (this.l1) {
            case 2:
                super.q0();
                try {
                    int v0 = brb.v0(brb.h5, this.J0);
                    if (this.H0 != v0) {
                        K(v0);
                        break;
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
                break;
            default:
                super.q0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q71(byte b, Context context, boolean z) {
        super(context, z);
        this.l1 = b;
    }
}
