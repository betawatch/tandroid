// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gs2 extends st8 {
    public final /* synthetic */ is2 a;

    public gs2(is2 is2Var) {
        this.a = is2Var;
    }

    @Override // st8, yt8
    public final void F() {
        this.a.x.getImageReceiver().u0(true, true);
    }

    @Override // st8, yt8
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        TLRPC.ChatPhoto chatPhoto;
        if (fileLocation != null) {
            is2 is2Var = this.a;
            TLRPC.Chat O0 = is2Var.getMessagesController().O0(Long.valueOf(is2Var.c));
            if (O0 == null || (chatPhoto = O0.photo) == null || (fileLocation2 = chatPhoto.photo_big) == null) {
                fileLocation2 = null;
            }
            if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                int[] iArr = new int[2];
                is2Var.x.getLocationInWindow(iArr);
                zt8 zt8Var = new zt8();
                zt8Var.b = iArr[0];
                zt8Var.c = iArr[1];
                vg0 vg0Var = is2Var.x;
                zt8Var.d = vg0Var;
                ImageReceiver imageReceiver = vg0Var.getImageReceiver();
                zt8Var.a = imageReceiver;
                zt8Var.f = -is2Var.c;
                zt8Var.e = imageReceiver.o();
                zt8Var.g = -1L;
                zt8Var.h = is2Var.x.getImageReceiver().y();
                zt8Var.k = 1.0f;
                zt8Var.p = true;
                return zt8Var;
            }
        }
        return null;
    }

    @Override // st8, yt8
    public final void g(String str, String str2, boolean z) {
        this.a.J.p(str, str2, z);
    }

    @Override // st8, yt8
    public final boolean s() {
        return false;
    }

    @Override // st8, yt8
    public final int x() {
        return 1;
    }
}
