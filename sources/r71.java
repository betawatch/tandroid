// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r71 extends ny0 {
    public static final /* synthetic */ int l1 = 0;
    public final /* synthetic */ byte k1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r71(byte b, Context context, boolean z) {
        super(context, z);
        this.k1 = b;
    }

    @Override // ny0
    public final boolean A() {
        switch (this.k1) {
            case 0:
                return false;
            default:
                return super.A();
        }
    }

    @Override // ny0
    public final void m0() {
        switch (this.k1) {
            case 2:
                super.m0();
                try {
                    int u0 = eve.u0(eve.b5, this.K0);
                    if (this.I0 != u0) {
                        E(u0);
                        break;
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
                break;
            case 3:
                super.m0();
                try {
                    int u02 = eve.u0(eve.U6, this.K0);
                    p0(u02);
                    if (this.I0 != u02) {
                        E(u02);
                        break;
                    }
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
                break;
            default:
                super.m0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r71(Context context, boolean z, int i, ave aveVar, byte b) {
        super(i, aveVar, context, z);
        this.k1 = b;
    }
}
