// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class t81 extends jz0 {
    public static final /* synthetic */ int l1 = 0;
    public final /* synthetic */ byte k1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t81(int i, f6c f6cVar, Context context, boolean z) {
        super(i, f6cVar, context, z);
        this.k1 = (byte) 2;
    }

    @Override // jz0
    public final boolean A() {
        switch (this.k1) {
            case 0:
                return false;
            default:
                return super.A();
        }
    }

    @Override // jz0
    public final void k0() {
        switch (this.k1) {
            case 2:
                super.k0();
                try {
                    int u0 = j6c.u0(j6c.b5, this.K0);
                    if (this.I0 != u0) {
                        E(u0);
                        break;
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
                break;
            default:
                super.k0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t81(byte b, Context context, boolean z) {
        super(context, z);
        this.k1 = b;
    }
}
