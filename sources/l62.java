// default package

import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l62 implements d8f {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ a72 e;

    public /* synthetic */ l62(r62 r62Var, boolean z, boolean z2, int i) {
        this.e = r62Var;
        this.b = z;
        this.c = z2;
        this.d = i;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        a72 a72Var = this.e;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                v22 v22Var = ((t62) a72Var).b.d;
                if (v22Var != null) {
                    v22Var.P2 = true;
                }
                v22Var.g3.r1(7, true, this.b, this.d, 0, 0L, v22Var.w0(), this.c, l.longValue());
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
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((r62) a72Var).c;
                v22 v22Var2 = chatAttachAlertPhotoLayout.d;
                v22Var2.x4 = true;
                v22Var2.P2 = true;
                chatAttachAlertPhotoLayout.r0(false);
                p22 p22Var = v22Var2.g3;
                boolean z = this.b;
                p22Var.r1(z ? 4 : 8, true, this.c, this.d, 0, 0L, v22Var2.w0(), z, l2.longValue());
                ChatAttachAlertPhotoLayout.U1.clear();
                ChatAttachAlertPhotoLayout.W1.clear();
                ChatAttachAlertPhotoLayout.V1.clear();
                chatAttachAlertPhotoLayout.V.f();
                chatAttachAlertPhotoLayout.P.f();
                v22Var2.V(true);
                PhotoViewer.s0();
                PhotoViewer.s0().A(PhotoViewer.s0().T, false);
                PhotoViewer.s0().y2 = true;
                break;
        }
    }

    public /* synthetic */ l62(t62 t62Var, boolean z, int i, boolean z2) {
        this.e = t62Var;
        this.b = z;
        this.d = i;
        this.c = z2;
    }
}
