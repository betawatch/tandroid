// default package

import android.text.Editable;
import java.io.File;
import java.util.List;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t42 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ t42(pe peVar, File file, String str, int i, Object obj, int i2) {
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
        ed4 G;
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
                ku1 ku1Var = (ku1) obj;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                f12 f12Var = chatAttachAlertPhotoLayout.d;
                if (!f12Var.J0 || f12Var.K0) {
                    b = this.c;
                } else {
                    PhotoViewer.s0().U1(null, eVar, null);
                    PhotoViewer s0 = PhotoViewer.s0();
                    s0.h = 0;
                    s0.n = false;
                    b = 3;
                }
                if (f12Var.L0) {
                    b = 13;
                }
                PhotoViewer.s0().p1(list, this.b, b, false, chatAttachAlertPhotoLayout.F1, f12Var.L0 ? null : ku1Var);
                PhotoViewer.s0().H1(f12Var.U0);
                if (f12Var.J0 && !f12Var.K0) {
                    PhotoViewer.s0().S = false;
                } else if (f12Var.c2 != 0) {
                    PhotoViewer.s0().S = true;
                    PhotoViewer.s0().T = f12Var.d2 != null;
                }
                if (f12Var.K0) {
                    PhotoViewer.s0().V(null, null, false, f12Var.N0);
                }
                if (ChatAttachAlertPhotoLayout.k0()) {
                    PhotoViewer s02 = PhotoViewer.s0();
                    Editable text = f12Var.j0().getText();
                    s02.D7 = true;
                    s02.E7 = text;
                    s02.K1(null, text, false, false);
                    s02.F2(null);
                    break;
                }
                break;
            default:
                pe peVar = (pe) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                peVar.getClass();
                int i = this.b;
                if (file != null && ((str.endsWith(".mp4") || str.endsWith(".jpg")) && (G = sc4.G(obj)) != null)) {
                    n57 n57Var = obj instanceof n57 ? (n57) obj : null;
                    long j = G.a;
                    if (e9i.d(j >= 0 ? 1 : lc2.V(rd7.w1(i).O0(Long.valueOf(-j))) ? 4 : 2, G, n57Var, i)) {
                        pm.e(file.toString());
                    }
                }
                jq7.f(i).k(jq7.a2, str, file);
                uo5 uo5Var = (uo5) peVar.c;
                uo5Var.s.b(new lu2(uo5Var, str, this.c, file, (byte) 1));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ t42(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, int i, e eVar, List list, int i2, ku1 ku1Var) {
        this.d = chatAttachAlertPhotoLayout;
        this.c = i;
        this.e = eVar;
        this.f = list;
        this.b = i2;
        this.h = ku1Var;
    }
}
