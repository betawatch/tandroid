// default package

import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class m62 implements ubf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ b72 e;

    public /* synthetic */ m62(s62 s62Var, boolean z, boolean z2, int i) {
        this.e = s62Var;
        this.b = z;
        this.c = z2;
        this.d = i;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        b72 b72Var = this.e;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                w22 w22Var = ((u62) b72Var).b.d;
                if (w22Var != null) {
                    w22Var.P2 = true;
                }
                w22Var.g3.r1(7, true, this.b, this.d, 0, 0L, w22Var.w0(), this.c, l.longValue());
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                ChatAttachAlertPhotoLayout.U1.clear();
                ChatAttachAlertPhotoLayout.W1.clear();
                hashMap.clear();
                PhotoViewer.s0();
                PhotoViewer.s0().A(PhotoViewer.s0().T, false);
                PhotoViewer.s0().y2 = true;
                break;
            default:
                Long l2 = (Long) obj;
                PhotoViewer.s0();
                PhotoViewer.s0().S = false;
                PhotoViewer.s0().y2 = false;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((s62) b72Var).c;
                w22 w22Var2 = chatAttachAlertPhotoLayout.d;
                w22Var2.x4 = true;
                w22Var2.P2 = true;
                chatAttachAlertPhotoLayout.r0(false);
                q22 q22Var = w22Var2.g3;
                boolean z = this.b;
                q22Var.r1(z ? 4 : 8, true, this.c, this.d, 0, 0L, w22Var2.w0(), z, l2.longValue());
                ChatAttachAlertPhotoLayout.U1.clear();
                ChatAttachAlertPhotoLayout.W1.clear();
                ChatAttachAlertPhotoLayout.V1.clear();
                chatAttachAlertPhotoLayout.V.f();
                chatAttachAlertPhotoLayout.P.f();
                w22Var2.W(true);
                PhotoViewer.s0();
                PhotoViewer.s0().A(PhotoViewer.s0().T, false);
                PhotoViewer.s0().y2 = true;
                break;
        }
    }

    public /* synthetic */ m62(u62 u62Var, boolean z, int i, boolean z2) {
        this.e = u62Var;
        this.b = z;
        this.d = i;
        this.c = z2;
    }
}
