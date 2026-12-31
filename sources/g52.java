// default package

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
    public /* synthetic */ g52(pe peVar, File file, String str, int i, Object obj, int i2) {
        this.d = peVar;
        this.e = file;
        this.f = str;
        this.b = i;
        this.h = obj;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        xe4 G;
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
                wu1 wu1Var = (wu1) obj;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                s12 s12Var = chatAttachAlertPhotoLayout.d;
                if (!s12Var.J0 || s12Var.K0) {
                    b = this.c;
                } else {
                    PhotoViewer.q0().U1(null, eVar, null);
                    PhotoViewer q0 = PhotoViewer.q0();
                    q0.h = 0;
                    q0.n = false;
                    b = 3;
                }
                if (s12Var.L0) {
                    b = 13;
                }
                PhotoViewer.q0().p1(list, this.b, b, false, chatAttachAlertPhotoLayout.F1, s12Var.L0 ? null : wu1Var);
                PhotoViewer.q0().H1(s12Var.U0);
                if (s12Var.J0 && !s12Var.K0) {
                    PhotoViewer.q0().S = false;
                } else if (s12Var.c2 != 0) {
                    PhotoViewer.q0().S = true;
                    PhotoViewer.q0().T = s12Var.d2 != null;
                }
                if (s12Var.K0) {
                    PhotoViewer.q0().U(null, null, false, s12Var.N0);
                }
                if (ChatAttachAlertPhotoLayout.j0()) {
                    PhotoViewer q02 = PhotoViewer.q0();
                    Editable text = s12Var.i0().getText();
                    q02.D7 = true;
                    q02.E7 = text;
                    q02.K1(null, text, false, false);
                    q02.F2(null);
                    break;
                }
                break;
            default:
                pe peVar = (pe) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                peVar.getClass();
                int i = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (G = le4.G(obj)) != null)) {
                    z77 z77Var = obj instanceof z77 ? (z77) obj : null;
                    long j = G.a;
                    if (r8i.d(j >= 0 ? 1 : gd2.V(gg7.w1(i).O0(Long.valueOf(-j))) ? 4 : 2, G, z77Var, i)) {
                        pm.e(file.toString());
                    }
                }
                ws7.f(i).k(ws7.a2, str, file);
                sq5 sq5Var = (sq5) peVar.c;
                sq5Var.s.b(new jv2(sq5Var, str, this.c, file, (byte) 1));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ g52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, wu1 wu1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = wu1Var;
    }
}
