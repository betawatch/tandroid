// default package

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m62 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m62(nq5 nq5Var, File file, String str, int i, Object obj, int i2) {
        this.d = nq5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        bf4 F;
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
                cw1 cw1Var = (cw1) obj;
                boolean z = ChatAttachAlertPhotoLayout.J1;
                x22 x22Var = chatAttachAlertPhotoLayout.d;
                if (!x22Var.G0 || x22Var.H0) {
                    b = this.c;
                } else {
                    PhotoViewer.r0().T1(null, eVar, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.h = 0;
                    r0.n = false;
                    b = 3;
                }
                if (x22Var.I0) {
                    b = 13;
                }
                PhotoViewer.r0().o1(list, this.b, b, false, chatAttachAlertPhotoLayout.w1, x22Var.I0 ? null : cw1Var);
                PhotoViewer.r0().G1(x22Var.R0);
                if (x22Var.G0 && !x22Var.H0) {
                    PhotoViewer.r0().P = false;
                } else if (x22Var.Z1 != 0) {
                    PhotoViewer.r0().P = true;
                    PhotoViewer.r0().Q = x22Var.a2 != null;
                }
                if (x22Var.H0) {
                    PhotoViewer.r0().V(null, null, false, x22Var.K0);
                }
                if (ChatAttachAlertPhotoLayout.i0()) {
                    PhotoViewer r02 = PhotoViewer.r0();
                    Editable text = x22Var.j0().getText();
                    r02.v7 = true;
                    r02.w7 = text;
                    r02.J1(null, text, false, false);
                    r02.E2(null);
                    break;
                }
                break;
            default:
                nq5 nq5Var = (nq5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                nq5Var.getClass();
                int i = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (F = qe4.F(obj)) != null)) {
                    u87 u87Var = obj instanceof u87 ? (u87) obj : null;
                    long j = F.a;
                    if (z4f.d(j >= 0 ? 1 : oe2.V(ah7.s1(i).M0(Long.valueOf(-j))) ? 4 : 2, F, u87Var, i)) {
                        pl.e(file.toString());
                    }
                }
                es7.f(i).k(es7.Y1, str, file);
                dr5 dr5Var = nq5Var.b;
                dr5Var.s.b(new yw2(dr5Var, str, this.c, file, (byte) 1));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, cw1 cw1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = cw1Var;
    }
}
