// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class o71 extends ky0 {
    public static final /* synthetic */ int i1 = 0;
    public final /* synthetic */ byte h1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o71(int i, stb stbVar, Context context, boolean z) {
        super(i, stbVar, context, z);
        this.h1 = (byte) 2;
    }

    @Override // ky0
    public final boolean A() {
        switch (this.h1) {
            case 0:
                return false;
            default:
                return super.A();
        }
    }

    @Override // ky0
    public final void l0() {
        switch (this.h1) {
            case 2:
                super.l0();
                try {
                    int v0 = xtb.v0(xtb.h5, this.H0);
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
    public /* synthetic */ o71(byte b, Context context, boolean z) {
        super(context, z);
        this.h1 = b;
    }
}
