// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ga2 extends if8 {
    public final /* synthetic */ ja2 a;

    public ga2(ja2 ja2Var) {
        this.a = ja2Var;
    }

    @Override // if8, of8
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
    @Override // if8, of8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        ja2 ja2Var = this.a;
        long j = ja2Var.C0;
        if (fileLocation != null) {
            if (ja2Var.D0 != null) {
                TLRPC.User Y1 = j == 0 ? null : ja2Var.getMessagesController().Y1(Long.valueOf(j));
                if (Y1 != null) {
                    TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                    if (userProfilePhoto != null) {
                        fileLocation2 = userProfilePhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                    int[] iArr = new int[2];
                    ja2Var.e.getLocationInWindow(iArr);
                    pf8 pf8Var = new pf8();
                    pf8Var.b = iArr[0];
                    pf8Var.c = iArr[1];
                    mc0 mc0Var = ja2Var.e;
                    pf8Var.d = mc0Var;
                    ImageReceiver imageReceiver = mc0Var.getImageReceiver();
                    pf8Var.a = imageReceiver;
                    if (j == 0) {
                        j = -ja2Var.w0;
                    }
                    pf8Var.f = j;
                    pf8Var.e = imageReceiver.p();
                    pf8Var.g = -1L;
                    pf8Var.h = ja2Var.e.getImageReceiver().z();
                    pf8Var.k = ja2Var.d.getScaleX();
                    pf8Var.p = true;
                    return pf8Var;
                }
            } else {
                TLRPC.Chat N0 = ja2Var.getMessagesController().N0(Long.valueOf(ja2Var.w0));
                if (N0 != null) {
                    TLRPC.ChatPhoto chatPhoto = N0.photo;
                    if (chatPhoto != null) {
                        fileLocation2 = chatPhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null) {
                    int[] iArr2 = new int[2];
                    ja2Var.e.getLocationInWindow(iArr2);
                    pf8 pf8Var2 = new pf8();
                    pf8Var2.b = iArr2[0];
                    pf8Var2.c = iArr2[1];
                    mc0 mc0Var2 = ja2Var.e;
                    pf8Var2.d = mc0Var2;
                    ImageReceiver imageReceiver2 = mc0Var2.getImageReceiver();
                    pf8Var2.a = imageReceiver2;
                    if (j == 0) {
                    }
                    pf8Var2.f = j;
                    pf8Var2.e = imageReceiver2.p();
                    pf8Var2.g = -1L;
                    pf8Var2.h = ja2Var.e.getImageReceiver().z();
                    pf8Var2.k = ja2Var.d.getScaleX();
                    pf8Var2.p = true;
                    return pf8Var2;
                }
            }
        }
        return null;
    }

    @Override // if8, of8
    public final boolean N() {
        ja2 ja2Var = this.a;
        long j = ja2Var.C0;
        if (j == 0) {
            return true;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        tL_photos_updateProfilePhoto.bot = ja2Var.getMessagesController().p1(j);
        tL_photos_updateProfilePhoto.flags |= 2;
        tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        ja2Var.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new zf(this, (byte) 12));
        return false;
    }

    @Override // if8, of8
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override // if8, of8
    public final int x() {
        return 1;
    }
}
