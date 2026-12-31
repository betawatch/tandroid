// default package

import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class i52 implements yjf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ w52 e;

    public /* synthetic */ i52(o52 o52Var, boolean z, boolean z2, int i) {
        this.e = o52Var;
        this.b = z;
        this.c = z2;
        this.d = i;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        w52 w52Var = this.e;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                s12 s12Var = ((q52) w52Var).b.d;
                if (s12Var != null) {
                    s12Var.P2 = true;
                }
                s12Var.g3.l1(7, true, this.b, this.d, 0, 0L, s12Var.v0(), this.c, l.longValue());
                HashMap hashMap = ChatAttachAlertPhotoLayout.V1;
                hashMap.clear();
                ChatAttachAlertPhotoLayout.U1.clear();
                ChatAttachAlertPhotoLayout.W1.clear();
                hashMap.clear();
                PhotoViewer.q0();
                PhotoViewer.q0().A(PhotoViewer.q0().T, false);
                PhotoViewer.q0().y2 = true;
                break;
            default:
                Long l2 = (Long) obj;
                PhotoViewer.q0();
                PhotoViewer.q0().S = false;
                PhotoViewer.q0().y2 = false;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((o52) w52Var).c;
                s12 s12Var2 = chatAttachAlertPhotoLayout.d;
                s12Var2.x4 = true;
                s12Var2.P2 = true;
                chatAttachAlertPhotoLayout.q0(false);
                m12 m12Var = s12Var2.g3;
                boolean z = this.b;
                m12Var.l1(z ? 4 : 8, true, this.c, this.d, 0, 0L, s12Var2.v0(), z, l2.longValue());
                ChatAttachAlertPhotoLayout.U1.clear();
                ChatAttachAlertPhotoLayout.W1.clear();
                ChatAttachAlertPhotoLayout.V1.clear();
                chatAttachAlertPhotoLayout.V.f();
                chatAttachAlertPhotoLayout.P.f();
                s12Var2.V(true);
                PhotoViewer.q0();
                PhotoViewer.q0().A(PhotoViewer.q0().T, false);
                PhotoViewer.q0().y2 = true;
                break;
        }
    }

    public /* synthetic */ i52(q52 q52Var, boolean z, int i, boolean z2) {
        this.e = q52Var;
        this.b = z;
        this.d = i;
        this.c = z2;
    }
}
