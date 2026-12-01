// default package

import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a62 implements vhc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ o62 e;

    public /* synthetic */ a62(g62 g62Var, boolean z, boolean z2, int i) {
        this.e = g62Var;
        this.b = z;
        this.c = z2;
        this.d = i;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        o62 o62Var = this.e;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                j22 j22Var = ((i62) o62Var).b.d;
                if (j22Var != null) {
                    j22Var.M2 = true;
                }
                j22Var.d3.z0(7, true, this.b, this.d, 0, 0L, j22Var.w0(), this.c, l.longValue());
                HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                hashMap.clear();
                ChatAttachAlertPhotoLayout.K1.clear();
                ChatAttachAlertPhotoLayout.M1.clear();
                hashMap.clear();
                PhotoViewer.r0();
                PhotoViewer.r0().A(PhotoViewer.r0().Q, false);
                PhotoViewer.r0().v2 = true;
                break;
            default:
                Long l2 = (Long) obj;
                PhotoViewer.r0();
                PhotoViewer.r0().P = false;
                PhotoViewer.r0().v2 = false;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((g62) o62Var).c;
                j22 j22Var2 = chatAttachAlertPhotoLayout.d;
                j22Var2.u4 = true;
                j22Var2.M2 = true;
                chatAttachAlertPhotoLayout.p0(false);
                d22 d22Var = j22Var2.d3;
                boolean z = this.b;
                d22Var.z0(z ? 4 : 8, true, this.c, this.d, 0, 0L, j22Var2.w0(), z, l2.longValue());
                ChatAttachAlertPhotoLayout.K1.clear();
                ChatAttachAlertPhotoLayout.M1.clear();
                ChatAttachAlertPhotoLayout.L1.clear();
                chatAttachAlertPhotoLayout.S.f();
                chatAttachAlertPhotoLayout.M.f();
                j22Var2.W(true);
                PhotoViewer.r0();
                PhotoViewer.r0().A(PhotoViewer.r0().Q, false);
                PhotoViewer.r0().v2 = true;
                break;
        }
    }

    public /* synthetic */ a62(i62 i62Var, boolean z, int i, boolean z2) {
        this.e = i62Var;
        this.b = z;
        this.d = i;
        this.c = z2;
    }
}
