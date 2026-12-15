// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bb2 extends ol8 {
    public final /* synthetic */ fb2 a;

    public bb2(fb2 fb2Var) {
        this.a = fb2Var;
    }

    @Override // ol8, ul8
    public final void F() {
        this.a.e.getImageReceiver().v0(true, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if (r11 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0040, code lost:
    
        if (r11 != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007e  */
    @Override // ol8, ul8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        fb2 fb2Var = this.a;
        long j = fb2Var.C0;
        if (fileLocation != null) {
            if (fb2Var.D0 != null) {
                TLRPC.User X1 = j == 0 ? null : fb2Var.getMessagesController().X1(Long.valueOf(j));
                if (X1 != null) {
                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                    if (userProfilePhoto != null) {
                        fileLocation2 = userProfilePhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                    int[] iArr = new int[2];
                    fb2Var.e.getLocationInWindow(iArr);
                    vl8 vl8Var = new vl8();
                    vl8Var.b = iArr[0];
                    vl8Var.c = iArr[1];
                    vc0 vc0Var = fb2Var.e;
                    vl8Var.d = vc0Var;
                    ImageReceiver imageReceiver = vc0Var.getImageReceiver();
                    vl8Var.a = imageReceiver;
                    if (j == 0) {
                        j = -fb2Var.w0;
                    }
                    vl8Var.f = j;
                    vl8Var.e = imageReceiver.p();
                    vl8Var.g = -1L;
                    vl8Var.h = fb2Var.e.getImageReceiver().z();
                    vl8Var.k = fb2Var.d.getScaleX();
                    vl8Var.p = true;
                    return vl8Var;
                }
            } else {
                TLRPC.Chat M0 = fb2Var.getMessagesController().M0(Long.valueOf(fb2Var.w0));
                if (M0 != null) {
                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                    if (chatPhoto != null) {
                        fileLocation2 = chatPhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null) {
                    int[] iArr2 = new int[2];
                    fb2Var.e.getLocationInWindow(iArr2);
                    vl8 vl8Var2 = new vl8();
                    vl8Var2.b = iArr2[0];
                    vl8Var2.c = iArr2[1];
                    vc0 vc0Var2 = fb2Var.e;
                    vl8Var2.d = vc0Var2;
                    ImageReceiver imageReceiver2 = vc0Var2.getImageReceiver();
                    vl8Var2.a = imageReceiver2;
                    if (j == 0) {
                    }
                    vl8Var2.f = j;
                    vl8Var2.e = imageReceiver2.p();
                    vl8Var2.g = -1L;
                    vl8Var2.h = fb2Var.e.getImageReceiver().z();
                    vl8Var2.k = fb2Var.d.getScaleX();
                    vl8Var2.p = true;
                    return vl8Var2;
                }
            }
        }
        return null;
    }

    @Override // ol8, ul8
    public final boolean N() {
        fb2 fb2Var = this.a;
        long j = fb2Var.C0;
        if (j == 0) {
            return true;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        tL_photos_updateProfilePhoto.bot = fb2Var.getMessagesController().o1(j);
        tL_photos_updateProfilePhoto.flags |= 2;
        tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        fb2Var.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new tf(this, (byte) 12));
        return false;
    }

    @Override // ol8, ul8
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override // ol8, ul8
    public final int x() {
        return 1;
    }
}
