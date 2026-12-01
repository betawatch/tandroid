// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l10 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s20 b;

    public /* synthetic */ l10(s20 s20Var, byte b) {
        this.a = b;
        this.b = s20Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        TLRPC.Document F0;
        byte b = this.a;
        s20 s20Var = this.b;
        switch (b) {
            case 0:
                z77 z77Var = (z77) obj;
                if (z77Var != null && s20Var.l2 != null && (F0 = z77Var.F0()) != null) {
                    if (F0.id == 0) {
                        hd hdVar = new hd(3, null, s20Var.getContext());
                        hdVar.q(180L);
                        File file = new File(z77Var.k.attachPath);
                        if (file.exists()) {
                            ud4.H(s20Var.a).h0(new et(s20Var, hdVar, F0, (byte) 4), file.getAbsolutePath());
                            break;
                        }
                    } else {
                        TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                        tL_account_saveMusic.id = tL_inputDocument;
                        tL_inputDocument.id = F0.id;
                        tL_inputDocument.access_hash = F0.access_hash;
                        tL_inputDocument.file_reference = F0.file_reference;
                        ag7 ag7Var = s20Var.l2;
                        if (ag7Var != null) {
                            ag7Var.c.add(0, ag7Var.d(F0));
                            ag7Var.e();
                        }
                        s20Var.m2.clear();
                        s20Var.m2.addAll(s20Var.l2.c);
                        s20Var.p1.f();
                        ConnectionsManager.getInstance(s20Var.a).sendRequest(tL_account_saveMusic, null);
                        break;
                    }
                }
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) s20Var.b;
                atb atbVar = s20Var.H0;
                new p31(frameLayout, atbVar).o(o31.G, atbVar).j();
                break;
        }
    }
}
