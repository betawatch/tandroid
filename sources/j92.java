// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j92 extends ye8 {
    public final /* synthetic */ m92 a;

    public j92(m92 m92Var) {
        this.a = m92Var;
    }

    @Override // ye8, ef8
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
    @Override // ye8, ef8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        m92 m92Var = this.a;
        long j = m92Var.C0;
        if (fileLocation != null) {
            if (m92Var.D0 != null) {
                TLRPC.User X1 = j == 0 ? null : m92Var.getMessagesController().X1(Long.valueOf(j));
                if (X1 != null) {
                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                    if (userProfilePhoto != null) {
                        fileLocation2 = userProfilePhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                    int[] iArr = new int[2];
                    m92Var.e.getLocationInWindow(iArr);
                    ff8 ff8Var = new ff8();
                    ff8Var.b = iArr[0];
                    ff8Var.c = iArr[1];
                    mb0 mb0Var = m92Var.e;
                    ff8Var.d = mb0Var;
                    ImageReceiver imageReceiver = mb0Var.getImageReceiver();
                    ff8Var.a = imageReceiver;
                    if (j == 0) {
                        j = -m92Var.w0;
                    }
                    ff8Var.f = j;
                    ff8Var.e = imageReceiver.p();
                    ff8Var.g = -1L;
                    ff8Var.h = m92Var.e.getImageReceiver().z();
                    ff8Var.k = m92Var.d.getScaleX();
                    ff8Var.p = true;
                    return ff8Var;
                }
            } else {
                TLRPC.Chat M0 = m92Var.getMessagesController().M0(Long.valueOf(m92Var.w0));
                if (M0 != null) {
                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                    if (chatPhoto != null) {
                        fileLocation2 = chatPhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null) {
                    int[] iArr2 = new int[2];
                    m92Var.e.getLocationInWindow(iArr2);
                    ff8 ff8Var2 = new ff8();
                    ff8Var2.b = iArr2[0];
                    ff8Var2.c = iArr2[1];
                    mb0 mb0Var2 = m92Var.e;
                    ff8Var2.d = mb0Var2;
                    ImageReceiver imageReceiver2 = mb0Var2.getImageReceiver();
                    ff8Var2.a = imageReceiver2;
                    if (j == 0) {
                    }
                    ff8Var2.f = j;
                    ff8Var2.e = imageReceiver2.p();
                    ff8Var2.g = -1L;
                    ff8Var2.h = m92Var.e.getImageReceiver().z();
                    ff8Var2.k = m92Var.d.getScaleX();
                    ff8Var2.p = true;
                    return ff8Var2;
                }
            }
        }
        return null;
    }

    @Override // ye8, ef8
    public final boolean N() {
        m92 m92Var = this.a;
        long j = m92Var.C0;
        if (j == 0) {
            return true;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        tL_photos_updateProfilePhoto.bot = m92Var.getMessagesController().o1(j);
        tL_photos_updateProfilePhoto.flags |= 2;
        tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        m92Var.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new xe(this, (byte) 12));
        return false;
    }

    @Override // ye8, ef8
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override // ye8, ef8
    public final int x() {
        return 1;
    }
}
