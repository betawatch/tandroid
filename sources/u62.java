// default package

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u62 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ u62(fs5 fs5Var, File file, String str, int i, Object obj, int i2) {
        this.d = fs5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        sf4 F;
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
                kw1 kw1Var = (kw1) obj;
                boolean z = ChatAttachAlertPhotoLayout.J1;
                f32 f32Var = chatAttachAlertPhotoLayout.d;
                if (!f32Var.G0 || f32Var.H0) {
                    b = this.c;
                } else {
                    PhotoViewer.r0().T1(null, eVar, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.h = 0;
                    r0.n = false;
                    b = 3;
                }
                if (f32Var.I0) {
                    b = 13;
                }
                PhotoViewer.r0().o1(list, this.b, b, false, chatAttachAlertPhotoLayout.w1, f32Var.I0 ? null : kw1Var);
                PhotoViewer.r0().G1(f32Var.R0);
                if (f32Var.G0 && !f32Var.H0) {
                    PhotoViewer.r0().P = false;
                } else if (f32Var.Z1 != 0) {
                    PhotoViewer.r0().P = true;
                    PhotoViewer.r0().Q = f32Var.a2 != null;
                }
                if (f32Var.H0) {
                    PhotoViewer.r0().V(null, null, false, f32Var.K0);
                }
                if (ChatAttachAlertPhotoLayout.i0()) {
                    PhotoViewer r02 = PhotoViewer.r0();
                    Editable text = f32Var.j0().getText();
                    r02.w7 = true;
                    r02.x7 = text;
                    r02.J1(null, text, false, false);
                    r02.E2(null);
                    break;
                }
                break;
            default:
                fs5 fs5Var = (fs5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                fs5Var.getClass();
                int i = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (F = hf4.F(obj)) != null)) {
                    pa7 pa7Var = obj instanceof pa7 ? (pa7) obj : null;
                    long j = F.a;
                    if (t7f.d(j >= 0 ? 1 : we2.V(xi7.s1(i).M0(Long.valueOf(-j))) ? 4 : 2, F, pa7Var, i)) {
                        bm.e(file.toString());
                    }
                }
                dv7.f(i).k(dv7.a2, str, file);
                vs5 vs5Var = fs5Var.b;
                vs5Var.s.b(new hx2(vs5Var, str, this.c, file, (byte) 1));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ u62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, kw1 kw1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = kw1Var;
    }
}
