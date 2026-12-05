// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ra2 extends ij8 {
    public final /* synthetic */ ua2 a;

    public ra2(ua2 ua2Var) {
        this.a = ua2Var;
    }

    @Override // ij8, oj8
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
    @Override // ij8, oj8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pj8 M(e97 e97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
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
                    pj8 pj8Var = new pj8();
                    pj8Var.b = iArr[0];
                    pj8Var.c = iArr[1];
                    kc0 kc0Var = ua2Var.e;
                    pj8Var.d = kc0Var;
                    ImageReceiver imageReceiver = kc0Var.getImageReceiver();
                    pj8Var.a = imageReceiver;
                    if (j == 0) {
                        j = -ua2Var.w0;
                    }
                    pj8Var.f = j;
                    pj8Var.e = imageReceiver.p();
                    pj8Var.g = -1L;
                    pj8Var.h = ua2Var.e.getImageReceiver().z();
                    pj8Var.k = ua2Var.d.getScaleX();
                    pj8Var.p = true;
                    return pj8Var;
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
                    pj8 pj8Var2 = new pj8();
                    pj8Var2.b = iArr2[0];
                    pj8Var2.c = iArr2[1];
                    kc0 kc0Var2 = ua2Var.e;
                    pj8Var2.d = kc0Var2;
                    ImageReceiver imageReceiver2 = kc0Var2.getImageReceiver();
                    pj8Var2.a = imageReceiver2;
                    if (j == 0) {
                    }
                    pj8Var2.f = j;
                    pj8Var2.e = imageReceiver2.p();
                    pj8Var2.g = -1L;
                    pj8Var2.h = ua2Var.e.getImageReceiver().z();
                    pj8Var2.k = ua2Var.d.getScaleX();
                    pj8Var2.p = true;
                    return pj8Var2;
                }
            }
        }
        return null;
    }

    @Override // ij8, oj8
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
        ua2Var.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new gf(this, (byte) 12));
        return false;
    }

    @Override // ij8, oj8
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override // ij8, oj8
    public final int x() {
        return 1;
    }
}
