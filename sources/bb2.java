// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bb2 extends xk8 {
    public final /* synthetic */ eb2 a;

    public bb2(eb2 eb2Var) {
        this.a = eb2Var;
    }

    @Override // xk8, dl8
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
    @Override // xk8, dl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        eb2 eb2Var = this.a;
        long j = eb2Var.C0;
        if (fileLocation != null) {
            if (eb2Var.D0 != null) {
                TLRPC.User X1 = j == 0 ? null : eb2Var.getMessagesController().X1(Long.valueOf(j));
                if (X1 != null) {
                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                    if (userProfilePhoto != null) {
                        fileLocation2 = userProfilePhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                    int[] iArr = new int[2];
                    eb2Var.e.getLocationInWindow(iArr);
                    el8 el8Var = new el8();
                    el8Var.b = iArr[0];
                    el8Var.c = iArr[1];
                    uc0 uc0Var = eb2Var.e;
                    el8Var.d = uc0Var;
                    ImageReceiver imageReceiver = uc0Var.getImageReceiver();
                    el8Var.a = imageReceiver;
                    if (j == 0) {
                        j = -eb2Var.w0;
                    }
                    el8Var.f = j;
                    el8Var.e = imageReceiver.p();
                    el8Var.g = -1L;
                    el8Var.h = eb2Var.e.getImageReceiver().z();
                    el8Var.k = eb2Var.d.getScaleX();
                    el8Var.p = true;
                    return el8Var;
                }
            } else {
                TLRPC.Chat M0 = eb2Var.getMessagesController().M0(Long.valueOf(eb2Var.w0));
                if (M0 != null) {
                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                    if (chatPhoto != null) {
                        fileLocation2 = chatPhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null) {
                    int[] iArr2 = new int[2];
                    eb2Var.e.getLocationInWindow(iArr2);
                    el8 el8Var2 = new el8();
                    el8Var2.b = iArr2[0];
                    el8Var2.c = iArr2[1];
                    uc0 uc0Var2 = eb2Var.e;
                    el8Var2.d = uc0Var2;
                    ImageReceiver imageReceiver2 = uc0Var2.getImageReceiver();
                    el8Var2.a = imageReceiver2;
                    if (j == 0) {
                    }
                    el8Var2.f = j;
                    el8Var2.e = imageReceiver2.p();
                    el8Var2.g = -1L;
                    el8Var2.h = eb2Var.e.getImageReceiver().z();
                    el8Var2.k = eb2Var.d.getScaleX();
                    el8Var2.p = true;
                    return el8Var2;
                }
            }
        }
        return null;
    }

    @Override // xk8, dl8
    public final boolean N() {
        eb2 eb2Var = this.a;
        long j = eb2Var.C0;
        if (j == 0) {
            return true;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        tL_photos_updateProfilePhoto.bot = eb2Var.getMessagesController().o1(j);
        tL_photos_updateProfilePhoto.flags |= 2;
        tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        eb2Var.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new tf(this, (byte) 12));
        return false;
    }

    @Override // xk8, dl8
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override // xk8, dl8
    public final int x() {
        return 1;
    }
}
