// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class u71 extends qy0 {
    public static final /* synthetic */ int i1 = 0;
    public final /* synthetic */ byte h1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u71(int i, nvb nvbVar, Context context, boolean z) {
        super(i, nvbVar, context, z);
        this.h1 = (byte) 2;
    }

    @Override // qy0
    public final boolean B() {
        switch (this.h1) {
            case 0:
                return false;
            default:
                return super.B();
        }
    }

    @Override // qy0
    public final void l0() {
        switch (this.h1) {
            case 2:
                super.l0();
                try {
                    int w0 = svb.w0(svb.h5, this.H0);
                    if (this.F0 != w0) {
                        G(w0);
                        break;
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
                break;
            default:
                super.l0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u71(byte b, Context context, boolean z) {
        super(context, z);
        this.h1 = b;
    }
}
