// default package

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i82 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ i82(vy5 vy5Var, File file, String str, int i, Object obj, int i2) {
        this.d = vy5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        sk4 G;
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
                qx1 qx1Var = (qx1) obj;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                s42 s42Var = chatAttachAlertPhotoLayout.d;
                if (!s42Var.J0 || s42Var.K0) {
                    b = this.c;
                } else {
                    PhotoViewer.s0().U1(null, eVar, null);
                    PhotoViewer s0 = PhotoViewer.s0();
                    s0.h = 0;
                    s0.n = false;
                    b = 3;
                }
                if (s42Var.L0) {
                    b = 13;
                }
                PhotoViewer.s0().p1(list, this.b, b, false, chatAttachAlertPhotoLayout.F1, s42Var.L0 ? null : qx1Var);
                PhotoViewer.s0().H1(s42Var.U0);
                if (s42Var.J0 && !s42Var.K0) {
                    PhotoViewer.s0().S = false;
                } else if (s42Var.c2 != 0) {
                    PhotoViewer.s0().S = true;
                    PhotoViewer.s0().T = s42Var.d2 != null;
                }
                if (s42Var.K0) {
                    PhotoViewer.s0().V(null, null, false, s42Var.N0);
                }
                if (ChatAttachAlertPhotoLayout.k0()) {
                    PhotoViewer s02 = PhotoViewer.s0();
                    Editable text = s42Var.j0().getText();
                    s02.z7 = true;
                    s02.A7 = text;
                    s02.K1(null, text, false, false);
                    s02.F2(null);
                    break;
                }
                break;
            default:
                vy5 vy5Var = (vy5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                vy5Var.getClass();
                int i = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (G = gk4.G(obj)) != null)) {
                    hh7 hh7Var = obj instanceof hh7 ? (hh7) obj : null;
                    long j = G.a;
                    if (u4h.d(j >= 0 ? 1 : xg2.V(wp7.w1(i).O0(Long.valueOf(-j))) ? 4 : 2, G, hh7Var, i)) {
                        an.e(file.toString());
                    }
                }
                q28.f(i).k(q28.a2, str, file);
                lz5 lz5Var = vy5Var.b;
                lz5Var.s.b(new qz2(lz5Var, str, this.c, file, (byte) 1));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ i82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, qx1 qx1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = qx1Var;
    }
}
