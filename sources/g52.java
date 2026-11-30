// default package

import android.text.Editable;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g52 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ g52(rn5 rn5Var, File file, String str, int i, Object obj, int i2) {
        this.d = rn5Var;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        dd4 F;
        byte b2 = this.a;
        Object obj = this.h;
        Serializable serializable = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b2) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj3;
                e eVar = (e) obj2;
                ArrayList arrayList = (ArrayList) serializable;
                cv1 cv1Var = (cv1) obj;
                boolean z = ChatAttachAlertPhotoLayout.t1;
                s12 s12Var = chatAttachAlertPhotoLayout.b;
                if (!s12Var.z1 || s12Var.A1) {
                    b = this.c;
                } else {
                    PhotoViewer.q0().T1(null, eVar, null);
                    PhotoViewer q0 = PhotoViewer.q0();
                    q0.h = 0;
                    q0.n = false;
                    b = 3;
                }
                if (s12Var.B1) {
                    b = 13;
                }
                PhotoViewer.q0().o1(arrayList, this.b, b, false, chatAttachAlertPhotoLayout.i1, s12Var.B1 ? null : cv1Var);
                PhotoViewer.q0().G1(s12Var.K1);
                if (s12Var.z1 && !s12Var.A1) {
                    PhotoViewer.q0().P = false;
                } else if (s12Var.N2 != 0) {
                    PhotoViewer.q0().P = true;
                    PhotoViewer.q0().Q = s12Var.O2 != null;
                }
                if (s12Var.A1) {
                    PhotoViewer.q0().U(null, null, false, s12Var.D1);
                }
                if (ChatAttachAlertPhotoLayout.T()) {
                    PhotoViewer q02 = PhotoViewer.q0();
                    Editable text = s12Var.V0().getText();
                    q02.u7 = true;
                    q02.v7 = text;
                    q02.J1(null, text, false, false);
                    q02.E2(null);
                    break;
                }
                break;
            default:
                rn5 rn5Var = (rn5) obj3;
                File file = (File) obj2;
                String str = (String) serializable;
                rn5Var.getClass();
                int i = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (F = tc4.F(obj)) != null)) {
                    y57 y57Var = obj instanceof y57 ? (y57) obj : null;
                    long j = F.a;
                    if (c1f.d(j >= 0 ? 1 : fd2.V(ce7.s1(i).M0(Long.valueOf(-j))) ? 4 : 2, F, y57Var, i)) {
                        gl.e(file.toString());
                    }
                }
                ep7.f(i).k(ep7.Y1, str, file);
                ho5 ho5Var = rn5Var.b;
                ho5Var.s.c(new jv2((byte) 1, this.c, file, ho5Var, str));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ g52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, ArrayList arrayList, int i2, cv1 cv1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = arrayList;
        this.b = i2;
        this.h = cv1Var;
    }
}
