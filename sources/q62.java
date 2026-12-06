// default package

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class q62 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q62(br5 br5Var, File file, String str, int i, Object obj, int i2) {
        this.d = br5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        of4 F;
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
                boolean z = ChatAttachAlertPhotoLayout.J1;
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
                PhotoViewer.r0().o1(list, this.b, b, false, chatAttachAlertPhotoLayout.w1, b32Var.I0 ? null : gw1Var);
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
                if (ChatAttachAlertPhotoLayout.i0()) {
                    PhotoViewer r02 = PhotoViewer.r0();
                    Editable text = b32Var.j0().getText();
                    r02.v7 = true;
                    r02.w7 = text;
                    r02.J1(null, text, false, false);
                    r02.E2(null);
                    break;
                }
                break;
            default:
                br5 br5Var = (br5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                br5Var.getClass();
                int i = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (F = df4.F(obj)) != null)) {
                    k97 k97Var = obj instanceof k97 ? (k97) obj : null;
                    long j = F.a;
                    if (y6f.d(j >= 0 ? 1 : se2.V(qh7.s1(i).M0(Long.valueOf(-j))) ? 4 : 2, F, k97Var, i)) {
                        ul.e(file.toString());
                    }
                }
                yt7.f(i).k(yt7.a2, str, file);
                rr5 rr5Var = br5Var.b;
                rr5Var.s.b(new cx2(rr5Var, str, this.c, file, (byte) 1));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, gw1 gw1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = gw1Var;
    }
}
