// default package

import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j52 implements gfc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ w52 e;

    public /* synthetic */ j52(p52 p52Var, boolean z, boolean z2, int i) {
        this.e = p52Var;
        this.b = z;
        this.c = z2;
        this.d = i;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        w52 w52Var = this.e;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                s12 s12Var = ((r52) w52Var).b.b;
                if (s12Var != null) {
                    s12Var.F3 = true;
                }
                s12Var.W3.z0(7, true, this.b, this.d, 0, 0L, s12Var.b1(), this.c, l.longValue());
                HashMap hashMap = ChatAttachAlertPhotoLayout.v1;
                hashMap.clear();
                ChatAttachAlertPhotoLayout.u1.clear();
                ChatAttachAlertPhotoLayout.w1.clear();
                hashMap.clear();
                PhotoViewer.q0();
                PhotoViewer.q0().A(PhotoViewer.q0().Q, false);
                PhotoViewer.q0().v2 = true;
                break;
            default:
                Long l2 = (Long) obj;
                PhotoViewer.q0();
                PhotoViewer.q0().P = false;
                PhotoViewer.q0().v2 = false;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((p52) w52Var).c;
                s12 s12Var2 = chatAttachAlertPhotoLayout.b;
                s12Var2.s4 = true;
                s12Var2.F3 = true;
                chatAttachAlertPhotoLayout.a0(false);
                q12 q12Var = s12Var2.W3;
                boolean z = this.b;
                q12Var.z0(z ? 4 : 8, true, this.c, this.d, 0, 0L, s12Var2.b1(), z, l2.longValue());
                ChatAttachAlertPhotoLayout.u1.clear();
                ChatAttachAlertPhotoLayout.w1.clear();
                ChatAttachAlertPhotoLayout.v1.clear();
                chatAttachAlertPhotoLayout.H.f();
                chatAttachAlertPhotoLayout.w.f();
                s12Var2.a(true);
                PhotoViewer.q0();
                PhotoViewer.q0().A(PhotoViewer.q0().Q, false);
                PhotoViewer.q0().v2 = true;
                break;
        }
    }

    public /* synthetic */ j52(r52 r52Var, boolean z, int i, boolean z2) {
        this.e = r52Var;
        this.b = z;
        this.d = i;
        this.c = z2;
    }
}
