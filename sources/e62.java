// default package

import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e62 implements rfc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ s62 e;

    public /* synthetic */ e62(k62 k62Var, boolean z, boolean z2, int i) {
        this.e = k62Var;
        this.b = z;
        this.c = z2;
        this.d = i;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        s62 s62Var = this.e;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                o22 o22Var = ((m62) s62Var).b.b;
                if (o22Var != null) {
                    o22Var.F3 = true;
                }
                o22Var.W3.H0(7, true, this.b, this.d, 0, 0L, o22Var.b1(), this.c, l.longValue());
                HashMap hashMap = ChatAttachAlertPhotoLayout.z1;
                hashMap.clear();
                ChatAttachAlertPhotoLayout.y1.clear();
                ChatAttachAlertPhotoLayout.A1.clear();
                hashMap.clear();
                PhotoViewer.r0();
                PhotoViewer.r0().z(PhotoViewer.r0().Q, false);
                PhotoViewer.r0().v2 = true;
                break;
            default:
                Long l2 = (Long) obj;
                PhotoViewer.r0();
                PhotoViewer.r0().P = false;
                PhotoViewer.r0().v2 = false;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((k62) s62Var).c;
                o22 o22Var2 = chatAttachAlertPhotoLayout.b;
                o22Var2.s4 = true;
                o22Var2.F3 = true;
                chatAttachAlertPhotoLayout.c0(false);
                m22 m22Var = o22Var2.W3;
                boolean z = this.b;
                m22Var.H0(z ? 4 : 8, true, this.c, this.d, 0, 0L, o22Var2.b1(), z, l2.longValue());
                ChatAttachAlertPhotoLayout.y1.clear();
                ChatAttachAlertPhotoLayout.A1.clear();
                ChatAttachAlertPhotoLayout.z1.clear();
                chatAttachAlertPhotoLayout.H.f();
                chatAttachAlertPhotoLayout.w.f();
                o22Var2.a(true);
                PhotoViewer.r0();
                PhotoViewer.r0().z(PhotoViewer.r0().Q, false);
                PhotoViewer.r0().v2 = true;
                break;
        }
    }

    public /* synthetic */ e62(m62 m62Var, boolean z, int i, boolean z2) {
        this.e = m62Var;
        this.b = z;
        this.d = i;
        this.c = z2;
    }
}
