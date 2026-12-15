// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class gq2 extends sl8 {
    public final /* synthetic */ iq2 a;

    public gq2(iq2 iq2Var) {
        this.a = iq2Var;
    }

    @Override // sl8, yl8
    public final void F() {
        this.a.x.getImageReceiver().v0(true, true);
    }

    @Override // sl8, yl8
    public final zl8 M(bb7 bb7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        TLRPC.ChatPhoto chatPhoto;
        if (fileLocation != null) {
            iq2 iq2Var = this.a;
            TLRPC.Chat M0 = iq2Var.getMessagesController().M0(Long.valueOf(iq2Var.c));
            if (M0 == null || (chatPhoto = M0.photo) == null || (fileLocation2 = chatPhoto.photo_big) == null) {
                fileLocation2 = null;
            }
            if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                int[] iArr = new int[2];
                iq2Var.x.getLocationInWindow(iArr);
                zl8 zl8Var = new zl8();
                zl8Var.b = iArr[0];
                zl8Var.c = iArr[1];
                mf0 mf0Var = iq2Var.x;
                zl8Var.d = mf0Var;
                ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                zl8Var.a = imageReceiver;
                zl8Var.f = -iq2Var.c;
                zl8Var.e = imageReceiver.p();
                zl8Var.g = -1L;
                zl8Var.h = iq2Var.x.getImageReceiver().z();
                zl8Var.k = 1.0f;
                zl8Var.p = true;
                return zl8Var;
            }
        }
        return null;
    }

    @Override // sl8, yl8
    public final void g(String str, String str2, boolean z) {
        this.a.G.p(str, str2, z);
    }

    @Override // sl8, yl8
    public final boolean s() {
        return false;
    }

    @Override // sl8, yl8
    public final int x() {
        return 1;
    }
}
