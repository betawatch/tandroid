// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zg4 b;

    public /* synthetic */ lg4(zg4 zg4Var, byte b) {
        this.a = b;
        this.b = zg4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        final zg4 zg4Var = this.b;
        switch (b) {
            case 0:
                final byte b2 = 0;
                pm.h3(new Runnable() { // from class: mg4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        jxb jxbVar2 = jxbVar;
                        zg4 zg4Var2 = zg4Var;
                        switch (b3) {
                            case 0:
                                zg4Var2.I = 0;
                                if (jxbVar2 == null) {
                                    os2.v(null, 2131750665, j41.b0(zg4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                zg4Var2.n0(jxbVar2);
                                break;
                        }
                    }
                });
                break;
            default:
                zg4Var.getClass();
                final byte b3 = 1;
                pm.h3(new Runnable() { // from class: mg4
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        jxb jxbVar2 = jxbVar;
                        zg4 zg4Var2 = zg4Var;
                        switch (b32) {
                            case 0:
                                zg4Var2.I = 0;
                                if (jxbVar2 == null) {
                                    os2.v(null, 2131750665, j41.b0(zg4Var2), R.raw.contact_check, 36);
                                    break;
                                }
                                break;
                            default:
                                zg4Var2.n0(jxbVar2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
