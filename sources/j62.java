// default package

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j62 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ j62(ne neVar, File file, String str, int i, Object obj, int i2) {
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
        ah4 G;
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
                v22 v22Var = chatAttachAlertPhotoLayout.d;
                if (!v22Var.J0 || v22Var.K0) {
                    b = this.c;
                } else {
                    PhotoViewer.s0().U1(null, eVar, null);
                    PhotoViewer s0 = PhotoViewer.s0();
                    s0.h = 0;
                    s0.n = false;
                    b = 3;
                }
                if (v22Var.L0) {
                    b = 13;
                }
                PhotoViewer.s0().p1(list, this.b, b, false, chatAttachAlertPhotoLayout.F1, v22Var.L0 ? null : yv1Var);
                PhotoViewer.s0().H1(v22Var.U0);
                if (v22Var.J0 && !v22Var.K0) {
                    PhotoViewer.s0().S = false;
                } else if (v22Var.c2 != 0) {
                    PhotoViewer.s0().S = true;
                    PhotoViewer.s0().T = v22Var.d2 != null;
                }
                if (v22Var.K0) {
                    PhotoViewer.s0().U(null, null, false, v22Var.N0);
                }
                if (ChatAttachAlertPhotoLayout.k0()) {
                    PhotoViewer s02 = PhotoViewer.s0();
                    Editable text = v22Var.j0().getText();
                    s02.z7 = true;
                    s02.A7 = text;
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
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (G = og4.G(obj)) != null)) {
                    xa7 xa7Var = obj instanceof xa7 ? (xa7) obj : null;
                    long j = G.a;
                    if (ywh.d(j >= 0 ? 1 : pe2.V(gj7.w1(i).O0(Long.valueOf(-j))) ? 4 : 2, G, xa7Var, i)) {
                        nm.e(file.toString());
                    }
                }
                yv7.f(i).k(yv7.a2, str, file);
                xt5 xt5Var = (xt5) neVar.c;
                xt5Var.s.b(new xw2(xt5Var, str, this.c, file, (byte) 1));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ j62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, yv1 yv1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = yv1Var;
    }
}
