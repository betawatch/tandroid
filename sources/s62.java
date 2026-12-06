// default package

import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class s62 implements mkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ g72 e;

    public /* synthetic */ s62(y62 y62Var, boolean z, boolean z2, int i) {
        this.e = y62Var;
        this.b = z;
        this.c = z2;
        this.d = i;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        g72 g72Var = this.e;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                b32 b32Var = ((a72) g72Var).b.d;
                if (b32Var != null) {
                    b32Var.M2 = true;
                }
                b32Var.d3.C0(7, true, this.b, this.d, 0, 0L, b32Var.w0(), this.c, l.longValue());
                HashMap hashMap = ChatAttachAlertPhotoLayout.L1;
                hashMap.clear();
                ChatAttachAlertPhotoLayout.K1.clear();
                ChatAttachAlertPhotoLayout.M1.clear();
                hashMap.clear();
                PhotoViewer.r0();
                PhotoViewer.r0().B(PhotoViewer.r0().Q, false);
                PhotoViewer.r0().v2 = true;
                break;
            default:
                Long l2 = (Long) obj;
                PhotoViewer.r0();
                PhotoViewer.r0().P = false;
                PhotoViewer.r0().v2 = false;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((y62) g72Var).c;
                b32 b32Var2 = chatAttachAlertPhotoLayout.d;
                b32Var2.u4 = true;
                b32Var2.M2 = true;
                chatAttachAlertPhotoLayout.p0(false);
                v22 v22Var = b32Var2.d3;
                boolean z = this.b;
                v22Var.C0(z ? 4 : 8, true, this.c, this.d, 0, 0L, b32Var2.w0(), z, l2.longValue());
                ChatAttachAlertPhotoLayout.K1.clear();
                ChatAttachAlertPhotoLayout.M1.clear();
                ChatAttachAlertPhotoLayout.L1.clear();
                chatAttachAlertPhotoLayout.S.f();
                chatAttachAlertPhotoLayout.M.f();
                b32Var2.W(true);
                PhotoViewer.r0();
                PhotoViewer.r0().B(PhotoViewer.r0().Q, false);
                PhotoViewer.r0().v2 = true;
                break;
        }
    }

    public /* synthetic */ s62(a72 a72Var, boolean z, int i, boolean z2) {
        this.e = a72Var;
        this.b = z;
        this.d = i;
        this.c = z2;
    }
}
