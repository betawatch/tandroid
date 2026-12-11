// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class i20 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p30 b;

    public /* synthetic */ i20(p30 p30Var, byte b) {
        this.a = b;
        this.b = p30Var;
    }

    @Override // xkc
    public final void a(Object obj) {
        TLRPC.Document F0;
        byte b = this.a;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                ca7 ca7Var = (ca7) obj;
                if (ca7Var != null && p30Var.l2 != null && (F0 = ca7Var.F0()) != null) {
                    if (F0.id == 0) {
                        ce ceVar = new ce(3, null, p30Var.getContext());
                        ceVar.r(180L);
                        File file = new File(ca7Var.k.attachPath);
                        if (file.exists()) {
                            gf4.H(p30Var.a).h0(new qd(p30Var, ceVar, F0, (byte) 5), file.getAbsolutePath());
                            break;
                        }
                    } else {
                        TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                        tL_account_saveMusic.id = tL_inputDocument;
                        tL_inputDocument.id = F0.id;
                        tL_inputDocument.access_hash = F0.access_hash;
                        tL_inputDocument.file_reference = F0.file_reference;
                        gi7 gi7Var = p30Var.l2;
                        if (gi7Var != null) {
                            gi7Var.c.add(0, gi7Var.d(F0));
                            gi7Var.e();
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
                ewb ewbVar = p30Var.H0;
                new m41(frameLayout, ewbVar).o(l41.G, ewbVar).j();
                break;
        }
    }
}
