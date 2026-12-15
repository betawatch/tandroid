// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i20 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p30 b;

    public /* synthetic */ i20(p30 p30Var, byte b) {
        this.a = b;
        this.b = p30Var;
    }

    @Override // qmc
    public final void a(Object obj) {
        TLRPC.Document F0;
        byte b = this.a;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                xa7 xa7Var = (xa7) obj;
                if (xa7Var != null && p30Var.l2 != null && (F0 = xa7Var.F0()) != null) {
                    if (F0.id == 0) {
                        de deVar = new de(3, null, p30Var.getContext());
                        deVar.r(180L);
                        File file = new File(xa7Var.k.attachPath);
                        if (file.exists()) {
                            uf4.H(p30Var.a).h0(new rd(p30Var, deVar, F0, (byte) 5), file.getAbsolutePath());
                            break;
                        }
                    } else {
                        TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                        tL_account_saveMusic.id = tL_inputDocument;
                        tL_inputDocument.id = F0.id;
                        tL_inputDocument.access_hash = F0.access_hash;
                        tL_inputDocument.file_reference = F0.file_reference;
                        dj7 dj7Var = p30Var.l2;
                        if (dj7Var != null) {
                            dj7Var.c.add(0, dj7Var.d(F0));
                            dj7Var.e();
                        }
                        p30Var.m2.clear();
                        p30Var.m2.addAll(p30Var.l2.c);
                        p30Var.p1.f();
                        ConnectionsManager.getInstance(p30Var.a).sendRequest(tL_account_saveMusic, null);
                        break;
                    }
                }
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) p30Var.b;
                rxb rxbVar = p30Var.H0;
                new m41(frameLayout, rxbVar).o(l41.G, rxbVar).j();
                break;
        }
    }
}
