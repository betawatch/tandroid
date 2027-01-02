// default package

import java.util.HashMap;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v42 implements xjf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ j52 e;

    public /* synthetic */ v42(b52 b52Var, boolean z, boolean z2, int i) {
        this.e = b52Var;
        this.b = z;
        this.c = z2;
        this.d = i;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        j52 j52Var = this.e;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                f12 f12Var = ((d52) j52Var).b.d;
                if (f12Var != null) {
                    f12Var.P2 = true;
                }
                f12Var.g3.T1(7, true, this.b, this.d, 0, 0L, f12Var.w0(), this.c, l.longValue());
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
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((b52) j52Var).c;
                f12 f12Var2 = chatAttachAlertPhotoLayout.d;
                f12Var2.x4 = true;
                f12Var2.P2 = true;
                chatAttachAlertPhotoLayout.r0(false);
                z02 z02Var = f12Var2.g3;
                boolean z = this.b;
                z02Var.T1(z ? 4 : 8, true, this.c, this.d, 0, 0L, f12Var2.w0(), z, l2.longValue());
                ChatAttachAlertPhotoLayout.U1.clear();
                ChatAttachAlertPhotoLayout.W1.clear();
                ChatAttachAlertPhotoLayout.V1.clear();
                chatAttachAlertPhotoLayout.V.f();
                chatAttachAlertPhotoLayout.P.f();
                f12Var2.V(true);
                PhotoViewer.s0();
                PhotoViewer.s0().A(PhotoViewer.s0().T, false);
                PhotoViewer.s0().y2 = true;
                break;
        }
    }

    public /* synthetic */ v42(d52 d52Var, boolean z, int i, boolean z2) {
        this.e = d52Var;
        this.b = z;
        this.d = i;
        this.c = z2;
    }
}
