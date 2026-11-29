// default package

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c62 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ c62(mo5 mo5Var, File file, String str, int i, Object obj, int i2) {
        this.d = mo5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        kd4 E;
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
                boolean z = ChatAttachAlertPhotoLayout.x1;
                o22 o22Var = chatAttachAlertPhotoLayout.b;
                if (!o22Var.z1 || o22Var.A1) {
                    b = this.c;
                } else {
                    PhotoViewer.r0().T1(null, eVar, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.h = 0;
                    r0.n = false;
                    b = 3;
                }
                if (o22Var.B1) {
                    b = 13;
                }
                PhotoViewer.r0().o1(list, this.b, b, false, chatAttachAlertPhotoLayout.m1, o22Var.B1 ? null : zv1Var);
                PhotoViewer.r0().G1(o22Var.K1);
                if (o22Var.z1 && !o22Var.A1) {
                    PhotoViewer.r0().P = false;
                } else if (o22Var.N2 != 0) {
                    PhotoViewer.r0().P = true;
                    PhotoViewer.r0().Q = o22Var.O2 != null;
                }
                if (o22Var.A1) {
                    PhotoViewer.r0().U(null, null, false, o22Var.D1);
                }
                if (ChatAttachAlertPhotoLayout.U()) {
                    PhotoViewer r02 = PhotoViewer.r0();
                    Editable text = o22Var.V0().getText();
                    r02.v7 = true;
                    r02.w7 = text;
                    r02.J1(null, text, false, false);
                    r02.E2(null);
                    break;
                }
                break;
            default:
                mo5 mo5Var = (mo5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                mo5Var.getClass();
                int i = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (E = ad4.E(obj)) != null)) {
                    s67 s67Var = obj instanceof s67 ? (s67) obj : null;
                    long j = E.a;
                    if (o1f.d(j >= 0 ? 1 : de2.V(ye7.t1(i).N0(Long.valueOf(-j))) ? 4 : 2, E, s67Var, i)) {
                        hm.e(file.toString());
                    }
                }
                op7.f(i).k(op7.Y1, str, file);
                dp5 dp5Var = mo5Var.b;
                dp5Var.s.c(new gw2(dp5Var, str, this.c, file, (byte) 1));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ c62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, zv1 zv1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = zv1Var;
    }
}
