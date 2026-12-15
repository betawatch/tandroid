// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bb2 extends rl8 {
    public final /* synthetic */ fb2 a;

    public bb2(fb2 fb2Var) {
        this.a = fb2Var;
    }

    @Override // rl8, xl8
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
    @Override // rl8, xl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final yl8 M(ab7 ab7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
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
                    yl8 yl8Var = new yl8();
                    yl8Var.b = iArr[0];
                    yl8Var.c = iArr[1];
                    vc0 vc0Var = fb2Var.e;
                    yl8Var.d = vc0Var;
                    ImageReceiver imageReceiver = vc0Var.getImageReceiver();
                    yl8Var.a = imageReceiver;
                    if (j == 0) {
                        j = -fb2Var.w0;
                    }
                    yl8Var.f = j;
                    yl8Var.e = imageReceiver.p();
                    yl8Var.g = -1L;
                    yl8Var.h = fb2Var.e.getImageReceiver().z();
                    yl8Var.k = fb2Var.d.getScaleX();
                    yl8Var.p = true;
                    return yl8Var;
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
                    yl8 yl8Var2 = new yl8();
                    yl8Var2.b = iArr2[0];
                    yl8Var2.c = iArr2[1];
                    vc0 vc0Var2 = fb2Var.e;
                    yl8Var2.d = vc0Var2;
                    ImageReceiver imageReceiver2 = vc0Var2.getImageReceiver();
                    yl8Var2.a = imageReceiver2;
                    if (j == 0) {
                    }
                    yl8Var2.f = j;
                    yl8Var2.e = imageReceiver2.p();
                    yl8Var2.g = -1L;
                    yl8Var2.h = fb2Var.e.getImageReceiver().z();
                    yl8Var2.k = fb2Var.d.getScaleX();
                    yl8Var2.p = true;
                    return yl8Var2;
                }
            }
        }
        return null;
    }

    @Override // rl8, xl8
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

    @Override // rl8, xl8
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override // rl8, xl8
    public final int x() {
        return 1;
    }
}
