// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fs2 extends ss8 {
    public final /* synthetic */ hs2 a;

    public fs2(hs2 hs2Var) {
        this.a = hs2Var;
    }

    @Override // ss8, ys8
    public final void F() {
        this.a.x.getImageReceiver().u0(true, true);
    }

    @Override // ss8, ys8
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        TLRPC.ChatPhoto chatPhoto;
        if (fileLocation != null) {
            hs2 hs2Var = this.a;
            TLRPC.Chat O0 = hs2Var.getMessagesController().O0(Long.valueOf(hs2Var.c));
            if (O0 == null || (chatPhoto = O0.photo) == null || (fileLocation2 = chatPhoto.photo_big) == null) {
                fileLocation2 = null;
            }
            if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                int[] iArr = new int[2];
                hs2Var.x.getLocationInWindow(iArr);
                zs8 zs8Var = new zs8();
                zs8Var.b = iArr[0];
                zs8Var.c = iArr[1];
                vg0 vg0Var = hs2Var.x;
                zs8Var.d = vg0Var;
                ImageReceiver imageReceiver = vg0Var.getImageReceiver();
                zs8Var.a = imageReceiver;
                zs8Var.f = -hs2Var.c;
                zs8Var.e = imageReceiver.o();
                zs8Var.g = -1L;
                zs8Var.h = hs2Var.x.getImageReceiver().y();
                zs8Var.k = 1.0f;
                zs8Var.p = true;
                return zs8Var;
            }
        }
        return null;
    }

    @Override // ss8, ys8
    public final void g(String str, String str2, boolean z) {
        this.a.J.p(str, str2, z);
    }

    @Override // ss8, ys8
    public final boolean s() {
        return false;
    }

    @Override // ss8, ys8
    public final int x() {
        return 1;
    }
}
