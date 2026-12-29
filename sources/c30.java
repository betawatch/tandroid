// default package

import android.widget.FrameLayout;
import java.io.File;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class c30 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j40 b;

    public /* synthetic */ c30(j40 j40Var, byte b) {
        this.a = b;
        this.b = j40Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        TLRPC.Document I0;
        byte b = this.a;
        j40 j40Var = this.b;
        switch (b) {
            case 0:
                dc7 dc7Var = (dc7) obj;
                if (dc7Var != null && j40Var.o2 != null && (I0 = dc7Var.I0()) != null) {
                    if (I0.id == 0) {
                        ze zeVar = new ze(3, null, j40Var.getContext());
                        zeVar.r(180L);
                        File file = new File(dc7Var.k.attachPath);
                        if (file.exists()) {
                            pg4.I(j40Var.a).i0(new xi7(j40Var, zeVar, I0, (byte) 6), file.getAbsolutePath());
                            break;
                        }
                    } else {
                        wod wodVar = new wod();
                        z5c z5cVar = new z5c((byte) 0);
                        wodVar.id = z5cVar;
                        z5cVar.id = I0.id;
                        z5cVar.access_hash = I0.access_hash;
                        z5cVar.file_reference = I0.file_reference;
                        hk7 hk7Var = j40Var.o2;
                        if (hk7Var != null) {
                            hk7Var.c.add(0, hk7Var.d(I0));
                            hk7Var.e();
                        }
                        j40Var.p2.clear();
                        j40Var.p2.addAll(j40Var.o2.c);
                        j40Var.s1.f();
                        ConnectionsManager.getInstance(j40Var.a).sendRequest(wodVar, null);
                        break;
                    }
                }
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) j40Var.b;
                ule uleVar = j40Var.K0;
                new v41(frameLayout, uleVar).o(u41.J, uleVar).j();
                break;
        }
    }
}
