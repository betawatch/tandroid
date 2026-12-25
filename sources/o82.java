// default package

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class o82 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ o82(cz5 cz5Var, File file, String str, int i, Object obj, int i2) {
        this.d = cz5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        yk4 G;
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
                wx1 wx1Var = (wx1) obj;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                y42 y42Var = chatAttachAlertPhotoLayout.d;
                if (!y42Var.J0 || y42Var.K0) {
                    b = this.c;
                } else {
                    PhotoViewer.r0().U1(null, eVar, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.h = 0;
                    r0.n = false;
                    b = 3;
                }
                if (y42Var.L0) {
                    b = 13;
                }
                PhotoViewer.r0().p1(list, this.b, b, false, chatAttachAlertPhotoLayout.F1, y42Var.L0 ? null : wx1Var);
                PhotoViewer.r0().H1(y42Var.U0);
                if (y42Var.J0 && !y42Var.K0) {
                    PhotoViewer.r0().S = false;
                } else if (y42Var.c2 != 0) {
                    PhotoViewer.r0().S = true;
                    PhotoViewer.r0().T = y42Var.d2 != null;
                }
                if (y42Var.K0) {
                    PhotoViewer.r0().V(null, null, false, y42Var.N0);
                }
                if (ChatAttachAlertPhotoLayout.j0()) {
                    PhotoViewer r02 = PhotoViewer.r0();
                    Editable text = y42Var.i0().getText();
                    r02.z7 = true;
                    r02.A7 = text;
                    r02.K1(null, text, false, false);
                    r02.F2(null);
                    break;
                }
                break;
            default:
                cz5 cz5Var = (cz5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                cz5Var.getClass();
                int i = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (G = mk4.G(obj)) != null)) {
                    qh7 qh7Var = obj instanceof qh7 ? (qh7) obj : null;
                    long j = G.a;
                    if (plf.d(j >= 0 ? 1 : fh2.V(cq7.w1(i).O0(Long.valueOf(-j))) ? 4 : 2, G, qh7Var, i)) {
                        cn.e(file.toString());
                    }
                }
                v28.f(i).k(v28.a2, str, file);
                sz5 sz5Var = cz5Var.b;
                sz5Var.s.b(new xz2(sz5Var, str, this.c, file, (byte) 1));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ o82(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, wx1 wx1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = wx1Var;
    }
}
