// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_saveMusic;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class t30 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a50 b;

    public /* synthetic */ t30(a50 a50Var, byte b) {
        this.a = b;
        this.b = a50Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        TLRPC.Document I0;
        byte b = this.a;
        a50 a50Var = this.b;
        switch (b) {
            case 0:
                qh7 qh7Var = (qh7) obj;
                if (qh7Var != null && a50Var.o2 != null && (I0 = qh7Var.I0()) != null) {
                    if (I0.id == 0) {
                        ef efVar = new ef(3, null, a50Var.getContext());
                        efVar.r(180L);
                        File file = new File(qh7Var.k.attachPath);
                        if (file.exists()) {
                            mk4.I(a50Var.a).i0(new se(a50Var, efVar, I0, (byte) 5), file.getAbsolutePath());
                            break;
                        }
                    } else {
                        TLMethod_account_saveMusic tLMethod_account_saveMusic = new TLMethod_account_saveMusic();
                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                        tLMethod_account_saveMusic.id = tL_inputDocument;
                        tL_inputDocument.id = I0.id;
                        tL_inputDocument.access_hash = I0.access_hash;
                        tL_inputDocument.file_reference = I0.file_reference;
                        xp7 xp7Var = a50Var.o2;
                        if (xp7Var != null) {
                            xp7Var.c.add(0, xp7Var.d(I0));
                            xp7Var.e();
                        }
                        a50Var.p2.clear();
                        a50Var.p2.addAll(a50Var.o2.c);
                        a50Var.s1.f();
                        ConnectionsManager.getInstance(a50Var.a).sendRequest(tLMethod_account_saveMusic, null);
                        break;
                    }
                }
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) a50Var.b;
                z6c z6cVar = a50Var.K0;
                new b61(frameLayout, z6cVar).o(a61.J, z6cVar).j();
                break;
        }
    }
}
