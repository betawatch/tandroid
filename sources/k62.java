// default package

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class k62 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ k62(ne neVar, File file, String str, int i, Object obj, int i2) {
        this.d = neVar;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        bh4 G;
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
                yv1 yv1Var = (yv1) obj;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                w22 w22Var = chatAttachAlertPhotoLayout.d;
                if (!w22Var.J0 || w22Var.K0) {
                    b = this.c;
                } else {
                    PhotoViewer.s0().U1(null, eVar, null);
                    PhotoViewer s0 = PhotoViewer.s0();
                    s0.h = 0;
                    s0.n = false;
                    b = 3;
                }
                if (w22Var.L0) {
                    b = 13;
                }
                PhotoViewer.s0().p1(list, this.b, b, false, chatAttachAlertPhotoLayout.F1, w22Var.L0 ? null : yv1Var);
                PhotoViewer.s0().H1(w22Var.U0);
                if (w22Var.J0 && !w22Var.K0) {
                    PhotoViewer.s0().S = false;
                } else if (w22Var.c2 != 0) {
                    PhotoViewer.s0().S = true;
                    PhotoViewer.s0().T = w22Var.d2 != null;
                }
                if (w22Var.K0) {
                    PhotoViewer.s0().U(null, null, false, w22Var.N0);
                }
                if (ChatAttachAlertPhotoLayout.k0()) {
                    PhotoViewer s02 = PhotoViewer.s0();
                    Editable text = w22Var.j0().getText();
                    s02.D7 = true;
                    s02.E7 = text;
                    s02.K1(null, text, false, false);
                    s02.F2(null);
                    break;
                }
                break;
            default:
                ne neVar = (ne) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                neVar.getClass();
                int i = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (G = pg4.G(obj)) != null)) {
                    dc7 dc7Var = obj instanceof dc7 ? (dc7) obj : null;
                    long j = G.a;
                    if (q0i.d(j >= 0 ? 1 : qe2.V(mk7.w1(i).O0(Long.valueOf(-j))) ? 4 : 2, G, dc7Var, i)) {
                        nm.e(file.toString());
                    }
                }
                ex7.f(i).k(ex7.a2, str, file);
                zt5 zt5Var = (zt5) neVar.c;
                zt5Var.s.b(new yw2(zt5Var, str, this.c, file, (byte) 1));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ k62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, yv1 yv1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = yv1Var;
    }
}
