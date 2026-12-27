// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r30 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y40 b;

    public /* synthetic */ r30(y40 y40Var, byte b) {
        this.a = b;
        this.b = y40Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        TLRPC.Document I0;
        byte b = this.a;
        y40 y40Var = this.b;
        switch (b) {
            case 0:
                vh7 vh7Var = (vh7) obj;
                if (vh7Var != null && y40Var.o2 != null && (I0 = vh7Var.I0()) != null) {
                    if (I0.id == 0) {
                        df dfVar = new df(3, null, y40Var.getContext());
                        dfVar.r(180L);
                        File file = new File(vh7Var.k.attachPath);
                        if (file.exists()) {
                            hk4.I(y40Var.a).i0(new vo7(y40Var, dfVar, I0, (byte) 6), file.getAbsolutePath());
                            break;
                        }
                    } else {
                        wtc wtcVar = new wtc();
                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                        wtcVar.id = tL_inputDocument;
                        tL_inputDocument.id = I0.id;
                        tL_inputDocument.access_hash = I0.access_hash;
                        tL_inputDocument.file_reference = I0.file_reference;
                        fq7 fq7Var = y40Var.o2;
                        if (fq7Var != null) {
                            fq7Var.c.add(0, fq7Var.d(I0));
                            fq7Var.e();
                        }
                        y40Var.p2.clear();
                        y40Var.p2.addAll(y40Var.o2.c);
                        y40Var.s1.f();
                        ConnectionsManager.getInstance(y40Var.a).sendRequest(wtcVar, null);
                        break;
                    }
                }
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) y40Var.b;
                krd krdVar = y40Var.K0;
                new x51(frameLayout, krdVar).o(w51.J, krdVar).j();
                break;
        }
    }
}
