// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_photos_updateProfilePhoto;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ed2 extends ws8 {
    public final /* synthetic */ id2 a;

    public ed2(id2 id2Var) {
        this.a = id2Var;
    }

    @Override // ws8, ct8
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
    @Override // ws8, ct8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        id2 id2Var = this.a;
        long j = id2Var.G0;
        if (fileLocation != null) {
            if (id2Var.H0 != null) {
                TLRPC.User b2 = j == 0 ? null : id2Var.getMessagesController().b2(Long.valueOf(j));
                if (b2 != null) {
                    TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
                    if (userProfilePhoto != null) {
                        fileLocation2 = userProfilePhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                    int[] iArr = new int[2];
                    id2Var.e.getLocationInWindow(iArr);
                    dt8 dt8Var = new dt8();
                    dt8Var.b = iArr[0];
                    dt8Var.c = iArr[1];
                    ge0 ge0Var = id2Var.e;
                    dt8Var.d = ge0Var;
                    ImageReceiver imageReceiver = ge0Var.getImageReceiver();
                    dt8Var.a = imageReceiver;
                    if (j == 0) {
                        j = -id2Var.A0;
                    }
                    dt8Var.f = j;
                    dt8Var.e = imageReceiver.o();
                    dt8Var.g = -1L;
                    dt8Var.h = id2Var.e.getImageReceiver().y();
                    dt8Var.k = id2Var.d.getScaleX();
                    dt8Var.p = true;
                    return dt8Var;
                }
            } else {
                TLRPC.Chat O0 = id2Var.getMessagesController().O0(Long.valueOf(id2Var.A0));
                if (O0 != null) {
                    TLRPC.ChatPhoto chatPhoto = O0.photo;
                    if (chatPhoto != null) {
                        fileLocation2 = chatPhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null) {
                    int[] iArr2 = new int[2];
                    id2Var.e.getLocationInWindow(iArr2);
                    dt8 dt8Var2 = new dt8();
                    dt8Var2.b = iArr2[0];
                    dt8Var2.c = iArr2[1];
                    ge0 ge0Var2 = id2Var.e;
                    dt8Var2.d = ge0Var2;
                    ImageReceiver imageReceiver2 = ge0Var2.getImageReceiver();
                    dt8Var2.a = imageReceiver2;
                    if (j == 0) {
                    }
                    dt8Var2.f = j;
                    dt8Var2.e = imageReceiver2.o();
                    dt8Var2.g = -1L;
                    dt8Var2.h = id2Var.e.getImageReceiver().y();
                    dt8Var2.k = id2Var.d.getScaleX();
                    dt8Var2.p = true;
                    return dt8Var2;
                }
            }
        }
        return null;
    }

    @Override // ws8, ct8
    public final boolean N() {
        id2 id2Var = this.a;
        long j = id2Var.G0;
        if (j == 0) {
            return true;
        }
        TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
        tLMethod_photos_updateProfilePhoto.bot = id2Var.getMessagesController().s1(j);
        tLMethod_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        id2Var.getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new ug(this, (byte) 12));
        return false;
    }

    @Override // ws8, ct8
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override // ws8, ct8
    public final int x() {
        return 1;
    }
}
