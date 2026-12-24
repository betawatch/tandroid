// default package

import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s82 implements kyc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ h92 e;

    public /* synthetic */ s82(y82 y82Var, boolean z, boolean z2, int i) {
        this.e = y82Var;
        this.b = z;
        this.c = z2;
        this.d = i;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        h92 h92Var = this.e;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                a52 a52Var = ((a92) h92Var).b.d;
                if (a52Var != null) {
                    a52Var.P2 = true;
                }
                a52Var.g3.J0(7, true, this.b, this.d, 0, 0L, a52Var.w0(), this.c, l.longValue());
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                ChatAttachAlertPhotoLayout.U1.clear();
                ChatAttachAlertPhotoLayout.W1.clear();
                hashMap.clear();
                PhotoViewer.r0();
                PhotoViewer.r0().C(PhotoViewer.r0().T, false);
                PhotoViewer.r0().y2 = true;
                break;
            default:
                Long l2 = (Long) obj;
                PhotoViewer.r0();
                PhotoViewer.r0().S = false;
                PhotoViewer.r0().y2 = false;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((y82) h92Var).c;
                a52 a52Var2 = chatAttachAlertPhotoLayout.d;
                a52Var2.x4 = true;
                a52Var2.P2 = true;
                chatAttachAlertPhotoLayout.q0(false);
                u42 u42Var = a52Var2.g3;
                boolean z = this.b;
                u42Var.J0(z ? 4 : 8, true, this.c, this.d, 0, 0L, a52Var2.w0(), z, l2.longValue());
                ChatAttachAlertPhotoLayout.U1.clear();
                ChatAttachAlertPhotoLayout.W1.clear();
                ChatAttachAlertPhotoLayout.V1.clear();
                chatAttachAlertPhotoLayout.V.f();
                chatAttachAlertPhotoLayout.P.f();
                a52Var2.V(true);
                PhotoViewer.r0();
                PhotoViewer.r0().C(PhotoViewer.r0().T, false);
                PhotoViewer.r0().y2 = true;
                break;
        }
    }

    public /* synthetic */ s82(a92 a92Var, boolean z, int i, boolean z2) {
        this.e = a92Var;
        this.b = z;
        this.d = i;
        this.c = z2;
    }
}
