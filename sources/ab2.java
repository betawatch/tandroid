// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_photos_updateProfilePhoto;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ab2 extends kn8 {
    public final /* synthetic */ eb2 a;

    public ab2(eb2 eb2Var) {
        this.a = eb2Var;
    }

    @Override // kn8, qn8
    public final void F() {
        this.a.e.getImageReceiver().t0(true, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if (r11 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0040, code lost:
    
        if (r11 != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007e  */
    @Override // kn8, qn8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        eb2 eb2Var = this.a;
        long j = eb2Var.D0;
        if (fileLocation != null) {
            if (eb2Var.E0 != null) {
                TLRPC.User Z1 = j == 0 ? null : eb2Var.getMessagesController().Z1(Long.valueOf(j));
                if (Z1 != null) {
                    TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
                    if (userProfilePhoto != null) {
                        fileLocation2 = userProfilePhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                    int[] iArr = new int[2];
                    eb2Var.e.getLocationInWindow(iArr);
                    rn8 rn8Var = new rn8();
                    rn8Var.b = iArr[0];
                    rn8Var.c = iArr[1];
                    vc0 vc0Var = eb2Var.e;
                    rn8Var.d = vc0Var;
                    ImageReceiver imageReceiver = vc0Var.getImageReceiver();
                    rn8Var.a = imageReceiver;
                    if (j == 0) {
                        j = -eb2Var.x0;
                    }
                    rn8Var.f = j;
                    rn8Var.e = imageReceiver.o();
                    rn8Var.g = -1L;
                    rn8Var.h = eb2Var.e.getImageReceiver().y();
                    rn8Var.k = eb2Var.d.getScaleX();
                    rn8Var.p = true;
                    return rn8Var;
                }
            } else {
                TLRPC.Chat M0 = eb2Var.getMessagesController().M0(Long.valueOf(eb2Var.x0));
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
                    rn8 rn8Var2 = new rn8();
                    rn8Var2.b = iArr2[0];
                    rn8Var2.c = iArr2[1];
                    vc0 vc0Var2 = eb2Var.e;
                    rn8Var2.d = vc0Var2;
                    ImageReceiver imageReceiver2 = vc0Var2.getImageReceiver();
                    rn8Var2.a = imageReceiver2;
                    if (j == 0) {
                    }
                    rn8Var2.f = j;
                    rn8Var2.e = imageReceiver2.o();
                    rn8Var2.g = -1L;
                    rn8Var2.h = eb2Var.e.getImageReceiver().y();
                    rn8Var2.k = eb2Var.d.getScaleX();
                    rn8Var2.p = true;
                    return rn8Var2;
                }
            }
        }
        return null;
    }

    @Override // kn8, qn8
    public final boolean N() {
        eb2 eb2Var = this.a;
        long j = eb2Var.D0;
        if (j == 0) {
            return true;
        }
        TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
        tLMethod_photos_updateProfilePhoto.bot = eb2Var.getMessagesController().q1(j);
        tLMethod_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        eb2Var.getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new tf(this, (byte) 12));
        return false;
    }

    @Override // kn8, qn8
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override // kn8, qn8
    public final int x() {
        return 1;
    }
}
