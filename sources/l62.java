// default package

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
    public /* synthetic */ l62(uq5 uq5Var, File file, String str, int i, Object obj, int i2) {
        this.d = uq5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        kf4 F;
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
                uq5 uq5Var = (uq5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                uq5Var.getClass();
                int i = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (F = ze4.F(obj)) != null)) {
                    e97 e97Var = obj instanceof e97 ? (e97) obj : null;
                    long j = F.a;
                    if (u6f.d(j >= 0 ? 1 : ne2.V(kh7.s1(i).M0(Long.valueOf(-j))) ? 4 : 2, F, e97Var, i)) {
                        pl.e(file.toString());
                    }
                }
                rt7.f(i).k(rt7.a2, str, file);
                kr5 kr5Var = uq5Var.b;
                kr5Var.s.b(new xw2(kr5Var, str, this.c, file, (byte) 1));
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
