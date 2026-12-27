// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r30 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y40 b;

    public /* synthetic */ r30(y40 y40Var, byte b) {
        this.a = b;
        this.b = y40Var;
    }

    @Override // ege
    public final void a(Object obj) {
        TLRPC.Document I0;
        byte b = this.a;
        y40 y40Var = this.b;
        switch (b) {
            case 0:
                hh7 hh7Var = (hh7) obj;
                if (hh7Var != null && y40Var.o2 != null && (I0 = hh7Var.I0()) != null) {
                    if (I0.id == 0) {
                        df dfVar = new df(3, null, y40Var.getContext());
                        dfVar.r(180L);
                        File file = new File(hh7Var.k.attachPath);
                        if (file.exists()) {
                            gk4.I(y40Var.a).i0(new ho7(y40Var, dfVar, I0, (byte) 6), file.getAbsolutePath());
                            break;
                        }
                    } else {
                        osc oscVar = new osc();
                        TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                        oscVar.id = tL_inputDocument;
                        tL_inputDocument.id = I0.id;
                        tL_inputDocument.access_hash = I0.access_hash;
                        tL_inputDocument.file_reference = I0.file_reference;
                        rp7 rp7Var = y40Var.o2;
                        if (rp7Var != null) {
                            rp7Var.c.add(0, rp7Var.d(I0));
                            rp7Var.e();
                        }
                        y40Var.p2.clear();
                        y40Var.p2.addAll(y40Var.o2.c);
                        y40Var.s1.f();
                        ConnectionsManager.getInstance(y40Var.a).sendRequest(oscVar, null);
                        break;
                    }
                }
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) y40Var.b;
                bqd bqdVar = y40Var.K0;
                new w51(frameLayout, bqdVar).o(v51.J, bqdVar).j();
                break;
        }
    }
}
