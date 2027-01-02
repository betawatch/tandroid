// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class in2 extends kf8 {
    public final /* synthetic */ kn2 a;

    public in2(kn2 kn2Var) {
        this.a = kn2Var;
    }

    @Override // kf8, qf8
    public final void F() {
        this.a.x.getImageReceiver().t0(true, true);
    }

    @Override // kf8, qf8
    public final rf8 M(n57 n57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        cob cobVar;
        if (fileLocation != null) {
            kn2 kn2Var = this.a;
            jlb O0 = kn2Var.getMessagesController().O0(Long.valueOf(kn2Var.c));
            if (O0 == null || (cobVar = O0.photo) == null || (fileLocation2 = cobVar.photo_big) == null) {
                fileLocation2 = null;
            }
            if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                int[] iArr = new int[2];
                kn2Var.x.getLocationInWindow(iArr);
                rf8 rf8Var = new rf8();
                rf8Var.b = iArr[0];
                rf8Var.c = iArr[1];
                vf0 vf0Var = kn2Var.x;
                rf8Var.d = vf0Var;
                ImageReceiver imageReceiver = vf0Var.getImageReceiver();
                rf8Var.a = imageReceiver;
                rf8Var.f = -kn2Var.c;
                rf8Var.e = imageReceiver.o();
                rf8Var.g = -1L;
                rf8Var.h = kn2Var.x.getImageReceiver().y();
                rf8Var.k = 1.0f;
                rf8Var.p = true;
                return rf8Var;
            }
        }
        return null;
    }

    @Override // kf8, qf8
    public final void g(String str, String str2, boolean z) {
        this.a.J.p(str, str2, z);
    }

    @Override // kf8, qf8
    public final boolean s() {
        return false;
    }

    @Override // kf8, qf8
    public final int x() {
        return 1;
    }
}
