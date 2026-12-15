// default package

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r62 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ r62(bt5 bt5Var, File file, String str, int i, Object obj, int i2) {
        this.d = bt5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        hg4 F;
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
                gw1 gw1Var = (gw1) obj;
                boolean z = ChatAttachAlertPhotoLayout.W1;
                b32 b32Var = chatAttachAlertPhotoLayout.d;
                if (!b32Var.G0 || b32Var.H0) {
                    b = this.c;
                } else {
                    PhotoViewer.r0().T1(null, eVar, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.h = 0;
                    r0.n = false;
                    b = 3;
                }
                if (b32Var.I0) {
                    b = 13;
                }
                PhotoViewer.r0().o1(list, this.b, b, false, chatAttachAlertPhotoLayout.I1, b32Var.I0 ? null : gw1Var);
                PhotoViewer.r0().G1(b32Var.R0);
                if (b32Var.G0 && !b32Var.H0) {
                    PhotoViewer.r0().P = false;
                } else if (b32Var.Z1 != 0) {
                    PhotoViewer.r0().P = true;
                    PhotoViewer.r0().Q = b32Var.a2 != null;
                }
                if (b32Var.H0) {
                    PhotoViewer.r0().V(null, null, false, b32Var.K0);
                }
                if (ChatAttachAlertPhotoLayout.k0()) {
                    PhotoViewer r02 = PhotoViewer.r0();
                    Editable text = b32Var.j0().getText();
                    r02.w7 = true;
                    r02.x7 = text;
                    r02.J1(null, text, false, false);
                    r02.E2(null);
                    break;
                }
                break;
            default:
                bt5 bt5Var = (bt5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                bt5Var.getClass();
                int i = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (F = wf4.F(obj)) != null)) {
                    ab7 ab7Var = obj instanceof ab7 ? (ab7) obj : null;
                    long j = F.a;
                    if (p9f.d(j >= 0 ? 1 : bf2.V(lj7.s1(i).M0(Long.valueOf(-j))) ? 4 : 2, F, ab7Var, i)) {
                        bm.e(file.toString());
                    }
                }
                rv7.f(i).k(rv7.a2, str, file);
                rt5 rt5Var = bt5Var.b;
                rt5Var.s.b(new sx2(rt5Var, str, this.c, file, (byte) 1));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ r62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, gw1 gw1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = gw1Var;
    }
}
