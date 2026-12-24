// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_saveMusic;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t30 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a50 b;

    public /* synthetic */ t30(a50 a50Var, byte b) {
        this.a = b;
        this.b = a50Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        TLRPC.Document I0;
        byte b = this.a;
        a50 a50Var = this.b;
        switch (b) {
            case 0:
                fi7 fi7Var = (fi7) obj;
                if (fi7Var != null && a50Var.o2 != null && (I0 = fi7Var.I0()) != null) {
                    if (I0.id == 0) {
                        ef efVar = new ef(3, null, a50Var.getContext());
                        efVar.r(180L);
                        File file = new File(fi7Var.k.attachPath);
                        if (file.exists()) {
                            ok4.I(a50Var.a).i0(new se(a50Var, efVar, I0, (byte) 5), file.getAbsolutePath());
                            break;
                        }
                    } else {
                        TLMethod_account_saveMusic tLMethod_account_saveMusic = new TLMethod_account_saveMusic();
                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                        tLMethod_account_saveMusic.id = tL_inputDocument;
                        tL_inputDocument.id = I0.id;
                        tL_inputDocument.access_hash = I0.access_hash;
                        tL_inputDocument.file_reference = I0.file_reference;
                        kq7 kq7Var = a50Var.o2;
                        if (kq7Var != null) {
                            kq7Var.c.add(0, kq7Var.d(I0));
                            kq7Var.e();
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
                h8c h8cVar = a50Var.K0;
                new d61(frameLayout, h8cVar).o(c61.J, h8cVar).j();
                break;
        }
    }
}
