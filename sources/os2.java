// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class os2 extends wt8 {
    public final /* synthetic */ qs2 a;

    public os2(qs2 qs2Var) {
        this.a = qs2Var;
    }

    @Override // wt8, cu8
    public final void F() {
        this.a.x.getImageReceiver().u0(true, true);
    }

    @Override // wt8, cu8
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        TLRPC.ChatPhoto chatPhoto;
        if (fileLocation != null) {
            qs2 qs2Var = this.a;
            TLRPC.Chat N0 = qs2Var.getMessagesController().N0(Long.valueOf(qs2Var.c));
            if (N0 == null || (chatPhoto = N0.photo) == null || (fileLocation2 = chatPhoto.photo_big) == null) {
                fileLocation2 = null;
            }
            if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                int[] iArr = new int[2];
                qs2Var.x.getLocationInWindow(iArr);
                du8 du8Var = new du8();
                du8Var.b = iArr[0];
                du8Var.c = iArr[1];
                yg0 yg0Var = qs2Var.x;
                du8Var.d = yg0Var;
                ImageReceiver imageReceiver = yg0Var.getImageReceiver();
                du8Var.a = imageReceiver;
                du8Var.f = -qs2Var.c;
                du8Var.e = imageReceiver.o();
                du8Var.g = -1L;
                du8Var.h = qs2Var.x.getImageReceiver().y();
                du8Var.k = 1.0f;
                du8Var.p = true;
                return du8Var;
            }
        }
        return null;
    }

    @Override // wt8, cu8
    public final void g(String str, String str2, boolean z) {
        this.a.J.p(str, str2, z);
    }

    @Override // wt8, cu8
    public final boolean s() {
        return false;
    }

    @Override // wt8, cu8
    public final int x() {
        return 1;
    }
}
