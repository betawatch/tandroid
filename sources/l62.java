// default package

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l62 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ l62(lq5 lq5Var, File file, String str, int i, Object obj, int i2) {
        this.d = lq5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        ze4 F;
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
                bw1 bw1Var = (bw1) obj;
                boolean z = ChatAttachAlertPhotoLayout.J1;
                w22 w22Var = chatAttachAlertPhotoLayout.d;
                if (!w22Var.G0 || w22Var.H0) {
                    b = this.c;
                } else {
                    PhotoViewer.r0().T1(null, eVar, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.h = 0;
                    r0.n = false;
                    b = 3;
                }
                if (w22Var.I0) {
                    b = 13;
                }
                PhotoViewer.r0().o1(list, this.b, b, false, chatAttachAlertPhotoLayout.w1, w22Var.I0 ? null : bw1Var);
                PhotoViewer.r0().G1(w22Var.R0);
                if (w22Var.G0 && !w22Var.H0) {
                    PhotoViewer.r0().P = false;
                } else if (w22Var.Z1 != 0) {
                    PhotoViewer.r0().P = true;
                    PhotoViewer.r0().Q = w22Var.a2 != null;
                }
                if (w22Var.H0) {
                    PhotoViewer.r0().V(null, null, false, w22Var.K0);
                }
                if (ChatAttachAlertPhotoLayout.i0()) {
                    PhotoViewer r02 = PhotoViewer.r0();
                    Editable text = w22Var.j0().getText();
                    r02.v7 = true;
                    r02.w7 = text;
                    r02.J1(null, text, false, false);
                    r02.E2(null);
                    break;
                }
                break;
            default:
                lq5 lq5Var = (lq5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                lq5Var.getClass();
                int i = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (F = pe4.F(obj)) != null)) {
                    s87 s87Var = obj instanceof s87 ? (s87) obj : null;
                    long j = F.a;
                    if (z4f.d(j >= 0 ? 1 : ne2.V(yg7.s1(i).M0(Long.valueOf(-j))) ? 4 : 2, F, s87Var, i)) {
                        ol.e(file.toString());
                    }
                }
                ds7.f(i).k(ds7.Y1, str, file);
                br5 br5Var = lq5Var.b;
                br5Var.s.c(new xw2(br5Var, str, this.c, file, (byte) 1));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ l62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, bw1 bw1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = bw1Var;
    }
}
