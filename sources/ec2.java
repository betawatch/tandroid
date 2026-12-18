// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ec2 extends js8 {
    public final /* synthetic */ ic2 a;

    public ec2(ic2 ic2Var) {
        this.a = ic2Var;
    }

    @Override // js8, ps8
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
    @Override // js8, ps8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        ic2 ic2Var = this.a;
        long j = ic2Var.F0;
        if (fileLocation != null) {
            if (ic2Var.G0 != null) {
                TLRPC.User X1 = j == 0 ? null : ic2Var.getMessagesController().X1(Long.valueOf(j));
                if (X1 != null) {
                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                    if (userProfilePhoto != null) {
                        fileLocation2 = userProfilePhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                    int[] iArr = new int[2];
                    ic2Var.e.getLocationInWindow(iArr);
                    qs8 qs8Var = new qs8();
                    qs8Var.b = iArr[0];
                    qs8Var.c = iArr[1];
                    gd0 gd0Var = ic2Var.e;
                    qs8Var.d = gd0Var;
                    ImageReceiver imageReceiver = gd0Var.getImageReceiver();
                    qs8Var.a = imageReceiver;
                    if (j == 0) {
                        j = -ic2Var.z0;
                    }
                    qs8Var.f = j;
                    qs8Var.e = imageReceiver.o();
                    qs8Var.g = -1L;
                    qs8Var.h = ic2Var.e.getImageReceiver().y();
                    qs8Var.k = ic2Var.d.getScaleX();
                    qs8Var.p = true;
                    return qs8Var;
                }
            } else {
                TLRPC.Chat M0 = ic2Var.getMessagesController().M0(Long.valueOf(ic2Var.z0));
                if (M0 != null) {
                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                    if (chatPhoto != null) {
                        fileLocation2 = chatPhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null) {
                    int[] iArr2 = new int[2];
                    ic2Var.e.getLocationInWindow(iArr2);
                    qs8 qs8Var2 = new qs8();
                    qs8Var2.b = iArr2[0];
                    qs8Var2.c = iArr2[1];
                    gd0 gd0Var2 = ic2Var.e;
                    qs8Var2.d = gd0Var2;
                    ImageReceiver imageReceiver2 = gd0Var2.getImageReceiver();
                    qs8Var2.a = imageReceiver2;
                    if (j == 0) {
                    }
                    qs8Var2.f = j;
                    qs8Var2.e = imageReceiver2.o();
                    qs8Var2.g = -1L;
                    qs8Var2.h = ic2Var.e.getImageReceiver().y();
                    qs8Var2.k = ic2Var.d.getScaleX();
                    qs8Var2.p = true;
                    return qs8Var2;
                }
            }
        }
        return null;
    }

    @Override // js8, ps8
    public final boolean N() {
        ic2 ic2Var = this.a;
        long j = ic2Var.F0;
        if (j == 0) {
            return true;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        tL_photos_updateProfilePhoto.bot = ic2Var.getMessagesController().o1(j);
        tL_photos_updateProfilePhoto.flags |= 2;
        tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        ic2Var.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new uf(this, (byte) 12));
        return false;
    }

    @Override // js8, ps8
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override // js8, ps8
    public final int x() {
        return 1;
    }
}
