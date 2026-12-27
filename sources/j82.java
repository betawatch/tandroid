// default package

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j82 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ j82(xy5 xy5Var, File file, String str, int i, Object obj, int i2) {
        this.d = xy5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        tk4 G;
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
                rx1 rx1Var = (rx1) obj;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                t42 t42Var = chatAttachAlertPhotoLayout.d;
                if (!t42Var.J0 || t42Var.K0) {
                    b = this.c;
                } else {
                    PhotoViewer.s0().U1(null, eVar, null);
                    PhotoViewer s0 = PhotoViewer.s0();
                    s0.h = 0;
                    s0.n = false;
                    b = 3;
                }
                if (t42Var.L0) {
                    b = 13;
                }
                PhotoViewer.s0().p1(list, this.b, b, false, chatAttachAlertPhotoLayout.F1, t42Var.L0 ? null : rx1Var);
                PhotoViewer.s0().H1(t42Var.U0);
                if (t42Var.J0 && !t42Var.K0) {
                    PhotoViewer.s0().S = false;
                } else if (t42Var.c2 != 0) {
                    PhotoViewer.s0().S = true;
                    PhotoViewer.s0().T = t42Var.d2 != null;
                }
                if (t42Var.K0) {
                    PhotoViewer.s0().V(null, null, false, t42Var.N0);
                }
                if (ChatAttachAlertPhotoLayout.k0()) {
                    PhotoViewer s02 = PhotoViewer.s0();
                    Editable text = t42Var.j0().getText();
                    s02.z7 = true;
                    s02.A7 = text;
                    s02.K1(null, text, false, false);
                    s02.F2(null);
                    break;
                }
                break;
            default:
                xy5 xy5Var = (xy5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                xy5Var.getClass();
                int i = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (G = hk4.G(obj)) != null)) {
                    vh7 vh7Var = obj instanceof vh7 ? (vh7) obj : null;
                    long j = G.a;
                    if (i6h.d(j >= 0 ? 1 : yg2.V(kq7.w1(i).O0(Long.valueOf(-j))) ? 4 : 2, G, vh7Var, i)) {
                        an.e(file.toString());
                    }
                }
                e38.f(i).k(e38.a2, str, file);
                nz5 nz5Var = xy5Var.b;
                nz5Var.s.b(new rz2(nz5Var, str, this.c, file, (byte) 1));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ j82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, rx1 rx1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = rx1Var;
    }
}
