// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class se4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gf4 b;

    public /* synthetic */ se4(gf4 gf4Var, byte b) {
        this.a = b;
        this.b = gf4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final bvb bvbVar) {
        byte b = this.a;
        final gf4 gf4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pm.h3(new Runnable() { // from class: te4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        bvb bvbVar2 = bvbVar;
                        gf4 gf4Var2 = gf4Var;
                        switch (b3) {
                            case 0:
                                gf4Var2.I = 0;
                                if (bvbVar2 == null) {
                                    sr2.u(null, 2131750665, d41.b0(gf4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                gf4Var2.m0(bvbVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                gf4Var.getClass();
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: te4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        bvb bvbVar2 = bvbVar;
                        gf4 gf4Var2 = gf4Var;
                        switch (b32) {
                            case 0:
                                gf4Var2.I = 0;
                                if (bvbVar2 == null) {
                                    sr2.u(null, 2131750665, d41.b0(gf4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                gf4Var2.m0(bvbVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
