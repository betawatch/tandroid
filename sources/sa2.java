// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class sa2 extends bi8 {
    public final /* synthetic */ va2 a;

    public sa2(va2 va2Var) {
        this.a = va2Var;
    }

    @Override // bi8, hi8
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
    @Override // bi8, hi8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        va2 va2Var = this.a;
        long j = va2Var.C0;
        if (fileLocation != null) {
            if (va2Var.D0 != null) {
                TLRPC.User X1 = j == 0 ? null : va2Var.getMessagesController().X1(Long.valueOf(j));
                if (X1 != null) {
                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                    if (userProfilePhoto != null) {
                        fileLocation2 = userProfilePhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                    int[] iArr = new int[2];
                    va2Var.e.getLocationInWindow(iArr);
                    ii8 ii8Var = new ii8();
                    ii8Var.b = iArr[0];
                    ii8Var.c = iArr[1];
                    kc0 kc0Var = va2Var.e;
                    ii8Var.d = kc0Var;
                    ImageReceiver imageReceiver = kc0Var.getImageReceiver();
                    ii8Var.a = imageReceiver;
                    if (j == 0) {
                        j = -va2Var.w0;
                    }
                    ii8Var.f = j;
                    ii8Var.e = imageReceiver.p();
                    ii8Var.g = -1L;
                    ii8Var.h = va2Var.e.getImageReceiver().z();
                    ii8Var.k = va2Var.d.getScaleX();
                    ii8Var.p = true;
                    return ii8Var;
                }
            } else {
                TLRPC.Chat M0 = va2Var.getMessagesController().M0(Long.valueOf(va2Var.w0));
                if (M0 != null) {
                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                    if (chatPhoto != null) {
                        fileLocation2 = chatPhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null) {
                    int[] iArr2 = new int[2];
                    va2Var.e.getLocationInWindow(iArr2);
                    ii8 ii8Var2 = new ii8();
                    ii8Var2.b = iArr2[0];
                    ii8Var2.c = iArr2[1];
                    kc0 kc0Var2 = va2Var.e;
                    ii8Var2.d = kc0Var2;
                    ImageReceiver imageReceiver2 = kc0Var2.getImageReceiver();
                    ii8Var2.a = imageReceiver2;
                    if (j == 0) {
                    }
                    ii8Var2.f = j;
                    ii8Var2.e = imageReceiver2.p();
                    ii8Var2.g = -1L;
                    ii8Var2.h = va2Var.e.getImageReceiver().z();
                    ii8Var2.k = va2Var.d.getScaleX();
                    ii8Var2.p = true;
                    return ii8Var2;
                }
            }
        }
        return null;
    }

    @Override // bi8, hi8
    public final boolean N() {
        va2 va2Var = this.a;
        long j = va2Var.C0;
        if (j == 0) {
            return true;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        tL_photos_updateProfilePhoto.bot = va2Var.getMessagesController().o1(j);
        tL_photos_updateProfilePhoto.flags |= 2;
        tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        va2Var.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new gf(this, (byte) 12));
        return false;
    }

    @Override // bi8, hi8
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override // bi8, hi8
    public final int x() {
        return 1;
    }
}
