// default package

import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k82 implements ege {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ z82 e;

    public /* synthetic */ k82(q82 q82Var, boolean z, boolean z2, int i) {
        this.e = q82Var;
        this.b = z;
        this.c = z2;
        this.d = i;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        z82 z82Var = this.e;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                s42 s42Var = ((s82) z82Var).b.d;
                if (s42Var != null) {
                    s42Var.P2 = true;
                }
                s42Var.g3.I0(7, true, this.b, this.d, 0, 0L, s42Var.w0(), this.c, l.longValue());
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                ChatAttachAlertPhotoLayout.U1.clear();
                ChatAttachAlertPhotoLayout.W1.clear();
                hashMap.clear();
                PhotoViewer.s0();
                PhotoViewer.s0().B(PhotoViewer.s0().T, false);
                PhotoViewer.s0().y2 = true;
                break;
            default:
                Long l2 = (Long) obj;
                PhotoViewer.s0();
                PhotoViewer.s0().S = false;
                PhotoViewer.s0().y2 = false;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((q82) z82Var).c;
                s42 s42Var2 = chatAttachAlertPhotoLayout.d;
                s42Var2.x4 = true;
                s42Var2.P2 = true;
                chatAttachAlertPhotoLayout.r0(false);
                m42 m42Var = s42Var2.g3;
                boolean z = this.b;
                m42Var.I0(z ? 4 : 8, true, this.c, this.d, 0, 0L, s42Var2.w0(), z, l2.longValue());
                ChatAttachAlertPhotoLayout.U1.clear();
                ChatAttachAlertPhotoLayout.W1.clear();
                ChatAttachAlertPhotoLayout.V1.clear();
                chatAttachAlertPhotoLayout.V.f();
                chatAttachAlertPhotoLayout.P.f();
                s42Var2.V(true);
                PhotoViewer.s0();
                PhotoViewer.s0().B(PhotoViewer.s0().T, false);
                PhotoViewer.s0().y2 = true;
                break;
        }
    }

    public /* synthetic */ k82(s82 s82Var, boolean z, int i, boolean z2) {
        this.e = s82Var;
        this.b = z;
        this.d = i;
        this.c = z2;
    }
}
