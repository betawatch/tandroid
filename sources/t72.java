// default package

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t72 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ t72(zx5 zx5Var, File file, String str, int i, Object obj, int i2) {
        this.d = zx5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        wj4 F;
        byte b2 = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b2) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj4;
                e eVar = (e) obj3;
                List list = (List) obj2;
                zw1 zw1Var = (zw1) obj;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                d42 d42Var = chatAttachAlertPhotoLayout.d;
                if (!d42Var.J0 || d42Var.K0) {
                    b = this.c;
                } else {
                    PhotoViewer.q0().T1(null, eVar, null);
                    PhotoViewer q0 = PhotoViewer.q0();
                    q0.h = 0;
                    q0.n = false;
                    b = 3;
                }
                if (d42Var.L0) {
                    b = 13;
                }
                PhotoViewer.q0().o1(list, this.b, b, false, chatAttachAlertPhotoLayout.F1, d42Var.L0 ? null : zw1Var);
                PhotoViewer.q0().G1(d42Var.U0);
                if (d42Var.J0 && !d42Var.K0) {
                    PhotoViewer.q0().S = false;
                } else if (d42Var.c2 != 0) {
                    PhotoViewer.q0().S = true;
                    PhotoViewer.q0().T = d42Var.d2 != null;
                }
                if (d42Var.K0) {
                    PhotoViewer.q0().U(null, null, false, d42Var.N0);
                }
                if (ChatAttachAlertPhotoLayout.j0()) {
                    PhotoViewer q02 = PhotoViewer.q0();
                    Editable text = d42Var.i0().getText();
                    q02.z7 = true;
                    q02.A7 = text;
                    q02.J1(null, text, false, false);
                    q02.E2(null);
                    break;
                }
                break;
            default:
                zx5 zx5Var = (zx5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                zx5Var.getClass();
                int i = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (F = kj4.F(obj)) != null)) {
                    ug7 ug7Var = obj instanceof ug7 ? (ug7) obj : null;
                    long j = F.a;
                    if (kkf.d(j >= 0 ? 1 : dg2.V(ep7.s1(i).M0(Long.valueOf(-j))) ? 4 : 2, F, ug7Var, i)) {
                        cm.e(file.toString());
                    }
                }
                v18.f(i).k(v18.a2, str, file);
                py5 py5Var = zx5Var.b;
                py5Var.s.b(new wy2(py5Var, str, this.c, file, (byte) 1));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ t72(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, zw1 zw1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = zw1Var;
    }
}
