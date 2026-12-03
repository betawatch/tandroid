// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class p71 extends ly0 {
    public static final /* synthetic */ int i1 = 0;
    public final /* synthetic */ byte h1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p71(int i, stb stbVar, Context context, boolean z) {
        super(i, stbVar, context, z);
        this.h1 = (byte) 2;
    }

    @Override // ly0
    public final boolean A() {
        switch (this.h1) {
            case 0:
                return false;
            default:
                return super.A();
        }
    }

    @Override // ly0
    public final void l0() {
        switch (this.h1) {
            case 2:
                super.l0();
                try {
                    int v0 = wtb.v0(wtb.h5, this.H0);
                    if (this.F0 != v0) {
                        H(v0);
                        break;
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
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
