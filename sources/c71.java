// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class c71 extends yx0 {
    public static final /* synthetic */ int i1 = 0;
    public final /* synthetic */ byte h1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c71(int i, ysb ysbVar, Context context, boolean z) {
        super(i, ysbVar, context, z);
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
                    int v0 = ctb.v0(ctb.h5, this.H0);
                    if (this.F0 != v0) {
                        H(v0);
                        break;
                    }
                } catch (Exception e) {
                    ae4.g(e, true);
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
