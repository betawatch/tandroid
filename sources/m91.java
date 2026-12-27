// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class m91 extends d01 {
    public static final /* synthetic */ int l1 = 0;
    public final /* synthetic */ byte k1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m91(int i, bqd bqdVar, Context context, boolean z) {
        super(i, bqdVar, context, z);
        this.k1 = (byte) 2;
    }

    @Override // d01
    public final boolean A() {
        switch (this.k1) {
            case 0:
                return false;
            default:
                return super.A();
        }
    }

    @Override // d01
    public final void m0() {
        switch (this.k1) {
            case 2:
                super.m0();
                try {
                    int u0 = fqd.u0(fqd.b5, this.K0);
                    if (this.I0 != u0) {
                        E(u0);
                        break;
                    }
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
                break;
            default:
                super.m0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m91(byte b, Context context, boolean z) {
        super(context, z);
        this.k1 = b;
    }
}
