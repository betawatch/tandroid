// default package

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l62 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ l62(pt5 pt5Var, File file, String str, int i, Object obj, int i2) {
        this.d = pt5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        fg4 G;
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
                zv1 zv1Var = (zv1) obj;
                boolean z = ChatAttachAlertPhotoLayout.Q1;
                u22 u22Var = chatAttachAlertPhotoLayout.d;
                if (!u22Var.G0 || u22Var.H0) {
                    b = this.c;
                } else {
                    PhotoViewer.s0().U1(null, eVar, null);
                    PhotoViewer s0 = PhotoViewer.s0();
                    s0.h = 0;
                    s0.n = false;
                    b = 3;
                }
                if (u22Var.I0) {
                    b = 13;
                }
                PhotoViewer.s0().p1(list, this.b, b, false, chatAttachAlertPhotoLayout.C1, u22Var.I0 ? null : zv1Var);
                PhotoViewer.s0().H1(u22Var.R0);
                if (u22Var.G0 && !u22Var.H0) {
                    PhotoViewer.s0().P = false;
                } else if (u22Var.Z1 != 0) {
                    PhotoViewer.s0().P = true;
                    PhotoViewer.s0().Q = u22Var.a2 != null;
                }
                if (u22Var.H0) {
                    PhotoViewer.s0().V(null, null, false, u22Var.K0);
                }
                if (ChatAttachAlertPhotoLayout.j0()) {
                    PhotoViewer s02 = PhotoViewer.s0();
                    Editable text = u22Var.i0().getText();
                    s02.w7 = true;
                    s02.x7 = text;
                    s02.K1(null, text, false, false);
                    s02.F2(null);
                    break;
                }
                break;
            default:
                pt5 pt5Var = (pt5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                pt5Var.getClass();
                int i = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (G = uf4.G(obj)) != null)) {
                    fc7 fc7Var = obj instanceof fc7 ? (fc7) obj : null;
                    long j = G.a;
                    if (zcf.d(j >= 0 ? 1 : bf2.V(pk7.u1(i).M0(Long.valueOf(-j))) ? 4 : 2, G, fc7Var, i)) {
                        bm.e(file.toString());
                    }
                }
                xw7.f(i).k(xw7.a2, str, file);
                fu5 fu5Var = pt5Var.b;
                fu5Var.s.b(new px2(fu5Var, str, this.c, file, (byte) 1));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ l62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, zv1 zv1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = zv1Var;
    }
}
