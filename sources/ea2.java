// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ea2 extends kh8 {
    public final /* synthetic */ ha2 a;

    public ea2(ha2 ha2Var) {
        this.a = ha2Var;
    }

    @Override // kh8, qh8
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
    @Override // kh8, qh8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        ha2 ha2Var = this.a;
        long j = ha2Var.C0;
        if (fileLocation != null) {
            if (ha2Var.D0 != null) {
                TLRPC.User X1 = j == 0 ? null : ha2Var.getMessagesController().X1(Long.valueOf(j));
                if (X1 != null) {
                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                    if (userProfilePhoto != null) {
                        fileLocation2 = userProfilePhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                    int[] iArr = new int[2];
                    ha2Var.e.getLocationInWindow(iArr);
                    rh8 rh8Var = new rh8();
                    rh8Var.b = iArr[0];
                    rh8Var.c = iArr[1];
                    wb0 wb0Var = ha2Var.e;
                    rh8Var.d = wb0Var;
                    ImageReceiver imageReceiver = wb0Var.getImageReceiver();
                    rh8Var.a = imageReceiver;
                    if (j == 0) {
                        j = -ha2Var.w0;
                    }
                    rh8Var.f = j;
                    rh8Var.e = imageReceiver.p();
                    rh8Var.g = -1L;
                    rh8Var.h = ha2Var.e.getImageReceiver().z();
                    rh8Var.k = ha2Var.d.getScaleX();
                    rh8Var.p = true;
                    return rh8Var;
                }
            } else {
                TLRPC.Chat M0 = ha2Var.getMessagesController().M0(Long.valueOf(ha2Var.w0));
                if (M0 != null) {
                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                    if (chatPhoto != null) {
                        fileLocation2 = chatPhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null) {
                    int[] iArr2 = new int[2];
                    ha2Var.e.getLocationInWindow(iArr2);
                    rh8 rh8Var2 = new rh8();
                    rh8Var2.b = iArr2[0];
                    rh8Var2.c = iArr2[1];
                    wb0 wb0Var2 = ha2Var.e;
                    rh8Var2.d = wb0Var2;
                    ImageReceiver imageReceiver2 = wb0Var2.getImageReceiver();
                    rh8Var2.a = imageReceiver2;
                    if (j == 0) {
                    }
                    rh8Var2.f = j;
                    rh8Var2.e = imageReceiver2.p();
                    rh8Var2.g = -1L;
                    rh8Var2.h = ha2Var.e.getImageReceiver().z();
                    rh8Var2.k = ha2Var.d.getScaleX();
                    rh8Var2.p = true;
                    return rh8Var2;
                }
            }
        }
        return null;
    }

    @Override // kh8, qh8
    public final boolean N() {
        ha2 ha2Var = this.a;
        long j = ha2Var.C0;
        if (j == 0) {
            return true;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        tL_photos_updateProfilePhoto.bot = ha2Var.getMessagesController().o1(j);
        tL_photos_updateProfilePhoto.flags |= 2;
        tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        ha2Var.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new xe(this, (byte) 12));
        return false;
    }

    @Override // kh8, qh8
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override // kh8, qh8
    public final int x() {
        return 1;
    }
}
