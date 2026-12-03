// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ra2 extends ai8 {
    public final /* synthetic */ ua2 a;

    public ra2(ua2 ua2Var) {
        this.a = ua2Var;
    }

    @Override // ai8, gi8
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
    @Override // ai8, gi8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        ua2 ua2Var = this.a;
        long j = ua2Var.C0;
        if (fileLocation != null) {
            if (ua2Var.D0 != null) {
                TLRPC.User X1 = j == 0 ? null : ua2Var.getMessagesController().X1(Long.valueOf(j));
                if (X1 != null) {
                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                    if (userProfilePhoto != null) {
                        fileLocation2 = userProfilePhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                    int[] iArr = new int[2];
                    ua2Var.e.getLocationInWindow(iArr);
                    hi8 hi8Var = new hi8();
                    hi8Var.b = iArr[0];
                    hi8Var.c = iArr[1];
                    jc0 jc0Var = ua2Var.e;
                    hi8Var.d = jc0Var;
                    ImageReceiver imageReceiver = jc0Var.getImageReceiver();
                    hi8Var.a = imageReceiver;
                    if (j == 0) {
                        j = -ua2Var.w0;
                    }
                    hi8Var.f = j;
                    hi8Var.e = imageReceiver.p();
                    hi8Var.g = -1L;
                    hi8Var.h = ua2Var.e.getImageReceiver().z();
                    hi8Var.k = ua2Var.d.getScaleX();
                    hi8Var.p = true;
                    return hi8Var;
                }
            } else {
                TLRPC.Chat M0 = ua2Var.getMessagesController().M0(Long.valueOf(ua2Var.w0));
                if (M0 != null) {
                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                    if (chatPhoto != null) {
                        fileLocation2 = chatPhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null) {
                    int[] iArr2 = new int[2];
                    ua2Var.e.getLocationInWindow(iArr2);
                    hi8 hi8Var2 = new hi8();
                    hi8Var2.b = iArr2[0];
                    hi8Var2.c = iArr2[1];
                    jc0 jc0Var2 = ua2Var.e;
                    hi8Var2.d = jc0Var2;
                    ImageReceiver imageReceiver2 = jc0Var2.getImageReceiver();
                    hi8Var2.a = imageReceiver2;
                    if (j == 0) {
                    }
                    hi8Var2.f = j;
                    hi8Var2.e = imageReceiver2.p();
                    hi8Var2.g = -1L;
                    hi8Var2.h = ua2Var.e.getImageReceiver().z();
                    hi8Var2.k = ua2Var.d.getScaleX();
                    hi8Var2.p = true;
                    return hi8Var2;
                }
            }
        }
        return null;
    }

    @Override // ai8, gi8
    public final boolean N() {
        ua2 ua2Var = this.a;
        long j = ua2Var.C0;
        if (j == 0) {
            return true;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        tL_photos_updateProfilePhoto.bot = ua2Var.getMessagesController().o1(j);
        tL_photos_updateProfilePhoto.flags |= 2;
        tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        ua2Var.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new ff(this, (byte) 12));
        return false;
    }

    @Override // ai8, gi8
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override // ai8, gi8
    public final int x() {
        return 1;
    }
}
