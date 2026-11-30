// default package

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g52 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ g52(vo5 vo5Var, File file, String str, int i, Object obj, int i2) {
        this.d = vo5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        jd4 F;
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
                cv1 cv1Var = (cv1) obj;
                boolean z = ChatAttachAlertPhotoLayout.x1;
                s12 s12Var = chatAttachAlertPhotoLayout.b;
                if (!s12Var.z1 || s12Var.A1) {
                    b = this.c;
                } else {
                    PhotoViewer.r0().T1(null, eVar, null);
                    PhotoViewer r0 = PhotoViewer.r0();
                    r0.h = 0;
                    r0.n = false;
                    b = 3;
                }
                if (s12Var.B1) {
                    b = 13;
                }
                PhotoViewer.r0().o1(list, this.b, b, false, chatAttachAlertPhotoLayout.m1, s12Var.B1 ? null : cv1Var);
                PhotoViewer.r0().G1(s12Var.K1);
                if (s12Var.z1 && !s12Var.A1) {
                    PhotoViewer.r0().P = false;
                } else if (s12Var.N2 != 0) {
                    PhotoViewer.r0().P = true;
                    PhotoViewer.r0().Q = s12Var.O2 != null;
                }
                if (s12Var.A1) {
                    PhotoViewer.r0().U(null, null, false, s12Var.D1);
                }
                if (ChatAttachAlertPhotoLayout.U()) {
                    PhotoViewer r02 = PhotoViewer.r0();
                    Editable text = s12Var.V0().getText();
                    r02.v7 = true;
                    r02.w7 = text;
                    r02.J1(null, text, false, false);
                    r02.E2(null);
                    break;
                }
                break;
            default:
                vo5 vo5Var = (vo5) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                vo5Var.getClass();
                int i = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (F = zc4.F(obj)) != null)) {
                    a77 a77Var = obj instanceof a77 ? (a77) obj : null;
                    long j = F.a;
                    if (y2f.d(j >= 0 ? 1 : gd2.V(ef7.s1(i).M0(Long.valueOf(-j))) ? 4 : 2, F, a77Var, i)) {
                        hl.e(file.toString());
                    }
                }
                lq7.f(i).k(lq7.Y1, str, file);
                lp5 lp5Var = vo5Var.b;
                lp5Var.s.c(new lv2((byte) 1, this.c, file, lp5Var, str));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ g52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, cv1 cv1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = cv1Var;
    }
}
