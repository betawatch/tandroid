// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_photos_updateProfilePhoto;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fd2 extends wt8 {
    public final /* synthetic */ jd2 a;

    public fd2(jd2 jd2Var) {
        this.a = jd2Var;
    }

    @Override // wt8, cu8
    public final void F() {
        this.a.e.getImageReceiver().u0(true, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if (r11 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0040, code lost:
    
        if (r11 != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007e  */
    @Override // wt8, cu8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        jd2 jd2Var = this.a;
        long j = jd2Var.G0;
        if (fileLocation != null) {
            if (jd2Var.H0 != null) {
                TLRPC.User a2 = j == 0 ? null : jd2Var.getMessagesController().a2(Long.valueOf(j));
                if (a2 != null) {
                    TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
                    if (userProfilePhoto != null) {
                        fileLocation2 = userProfilePhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                    int[] iArr = new int[2];
                    jd2Var.e.getLocationInWindow(iArr);
                    du8 du8Var = new du8();
                    du8Var.b = iArr[0];
                    du8Var.c = iArr[1];
                    ge0 ge0Var = jd2Var.e;
                    du8Var.d = ge0Var;
                    ImageReceiver imageReceiver = ge0Var.getImageReceiver();
                    du8Var.a = imageReceiver;
                    if (j == 0) {
                        j = -jd2Var.A0;
                    }
                    du8Var.f = j;
                    du8Var.e = imageReceiver.o();
                    du8Var.g = -1L;
                    du8Var.h = jd2Var.e.getImageReceiver().y();
                    du8Var.k = jd2Var.d.getScaleX();
                    du8Var.p = true;
                    return du8Var;
                }
            } else {
                TLRPC.Chat N0 = jd2Var.getMessagesController().N0(Long.valueOf(jd2Var.A0));
                if (N0 != null) {
                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                    if (chatPhoto != null) {
                        fileLocation2 = chatPhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null) {
                    int[] iArr2 = new int[2];
                    jd2Var.e.getLocationInWindow(iArr2);
                    du8 du8Var2 = new du8();
                    du8Var2.b = iArr2[0];
                    du8Var2.c = iArr2[1];
                    ge0 ge0Var2 = jd2Var.e;
                    du8Var2.d = ge0Var2;
                    ImageReceiver imageReceiver2 = ge0Var2.getImageReceiver();
                    du8Var2.a = imageReceiver2;
                    if (j == 0) {
                    }
                    du8Var2.f = j;
                    du8Var2.e = imageReceiver2.o();
                    du8Var2.g = -1L;
                    du8Var2.h = jd2Var.e.getImageReceiver().y();
                    du8Var2.k = jd2Var.d.getScaleX();
                    du8Var2.p = true;
                    return du8Var2;
                }
            }
        }
        return null;
    }

    @Override // wt8, cu8
    public final boolean N() {
        jd2 jd2Var = this.a;
        long j = jd2Var.G0;
        if (j == 0) {
            return true;
        }
        TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
        tLMethod_photos_updateProfilePhoto.bot = jd2Var.getMessagesController().r1(j);
        tLMethod_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        jd2Var.getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new ug(this, (byte) 12));
        return false;
    }

    @Override // wt8, cu8
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override // wt8, cu8
    public final int x() {
        return 1;
    }
}
