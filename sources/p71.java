// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class p71 extends ly0 {
    public static final /* synthetic */ int i1 = 0;
    public final /* synthetic */ byte h1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p71(int i, hvb hvbVar, Context context, boolean z) {
        super(i, hvbVar, context, z);
        this.h1 = (byte) 2;
    }

    @Override // ly0
    public final boolean B() {
        switch (this.h1) {
            case 0:
                return false;
            default:
                return super.B();
        }
    }

    @Override // ly0
    public final void l0() {
        switch (this.h1) {
            case 2:
                super.l0();
                try {
                    int v0 = lvb.v0(lvb.h5, this.H0);
                    if (this.F0 != v0) {
                        G(v0);
                        break;
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
                break;
            default:
                super.l0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p71(byte b, Context context, boolean z) {
        super(context, z);
        this.h1 = b;
    }
}
