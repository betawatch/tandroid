// default package

import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t62 implements qmc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ h72 e;

    public /* synthetic */ t62(y62 y62Var, boolean z, boolean z2, int i) {
        this.e = y62Var;
        this.b = z;
        this.c = z2;
        this.d = i;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        h72 h72Var = this.e;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                b32 b32Var = ((a72) h72Var).b.d;
                if (b32Var != null) {
                    b32Var.M2 = true;
                }
                b32Var.d3.C1(7, true, this.b, this.d, 0, 0L, b32Var.w0(), this.c, l.longValue());
                HashMap hashMap = ChatAttachAlertPhotoLayout.Y1;
                hashMap.clear();
                ChatAttachAlertPhotoLayout.X1.clear();
                ChatAttachAlertPhotoLayout.Z1.clear();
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
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((y62) h72Var).c;
                b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                b32Var2.u4 = true;
                b32Var2.M2 = true;
                chatAttachAlertPhotoLayout.r0(false);
                v22 v22Var = b32Var2.d3;
                boolean z = this.b;
                v22Var.C1(z ? 4 : 8, true, this.c, this.d, 0, 0L, b32Var2.w0(), z, l2.longValue());
                ChatAttachAlertPhotoLayout.X1.clear();
                ChatAttachAlertPhotoLayout.Z1.clear();
                ChatAttachAlertPhotoLayout.Y1.clear();
                chatAttachAlertPhotoLayout.S.f();
                chatAttachAlertPhotoLayout.M.f();
                b32Var2.W(true);
                PhotoViewer.r0();
                PhotoViewer.r0().A(PhotoViewer.r0().Q, false);
                PhotoViewer.r0().v2 = true;
                break;
        }
    }

    public /* synthetic */ t62(a72 a72Var, boolean z, int i, boolean z2) {
        this.e = a72Var;
        this.b = z;
        this.d = i;
        this.c = z2;
    }
}
