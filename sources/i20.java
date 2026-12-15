// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i20 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p30 b;

    public /* synthetic */ i20(p30 p30Var, byte b) {
        this.a = b;
        this.b = p30Var;
    }

    @Override // xmc
    public final void a(Object obj) {
        TLRPC.Document F0;
        byte b = this.a;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                ab7 ab7Var = (ab7) obj;
                if (ab7Var != null && p30Var.l2 != null && (F0 = ab7Var.F0()) != null) {
                    if (F0.id == 0) {
                        de deVar = new de(3, null, p30Var.getContext());
                        deVar.r(180L);
                        File file = new File(ab7Var.k.attachPath);
                        if (file.exists()) {
                            wf4.H(p30Var.a).h0(new rd(p30Var, deVar, F0, (byte) 5), file.getAbsolutePath());
                            break;
                        }
                    } else {
                        TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                        tL_account_saveMusic.id = tL_inputDocument;
                        tL_inputDocument.id = F0.id;
                        tL_inputDocument.access_hash = F0.access_hash;
                        tL_inputDocument.file_reference = F0.file_reference;
                        gj7 gj7Var = p30Var.l2;
                        if (gj7Var != null) {
                            gj7Var.c.add(0, gj7Var.d(F0));
                            gj7Var.e();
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
                yxb yxbVar = p30Var.H0;
                new m41(frameLayout, yxbVar).o(l41.G, yxbVar).j();
                break;
        }
    }
}
