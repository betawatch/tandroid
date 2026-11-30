// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class k92 extends gg8 {
    public final /* synthetic */ n92 a;

    public k92(n92 n92Var) {
        this.a = n92Var;
    }

    @Override // gg8, mg8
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
    @Override // gg8, mg8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        TLRPC.FileLocation fileLocation2;
        n92 n92Var = this.a;
        long j = n92Var.C0;
        if (fileLocation != null) {
            if (n92Var.D0 != null) {
                TLRPC.User X1 = j == 0 ? null : n92Var.getMessagesController().X1(Long.valueOf(j));
                if (X1 != null) {
                    TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                    if (userProfilePhoto != null) {
                        fileLocation2 = userProfilePhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null && fileLocation2.local_id == fileLocation.local_id && fileLocation2.volume_id == fileLocation.volume_id && fileLocation2.dc_id == fileLocation.dc_id) {
                    int[] iArr = new int[2];
                    n92Var.e.getLocationInWindow(iArr);
                    ng8 ng8Var = new ng8();
                    ng8Var.b = iArr[0];
                    ng8Var.c = iArr[1];
                    mb0 mb0Var = n92Var.e;
                    ng8Var.d = mb0Var;
                    ImageReceiver imageReceiver = mb0Var.getImageReceiver();
                    ng8Var.a = imageReceiver;
                    if (j == 0) {
                        j = -n92Var.w0;
                    }
                    ng8Var.f = j;
                    ng8Var.e = imageReceiver.p();
                    ng8Var.g = -1L;
                    ng8Var.h = n92Var.e.getImageReceiver().z();
                    ng8Var.k = n92Var.d.getScaleX();
                    ng8Var.p = true;
                    return ng8Var;
                }
            } else {
                TLRPC.Chat M0 = n92Var.getMessagesController().M0(Long.valueOf(n92Var.w0));
                if (M0 != null) {
                    TLRPC.ChatPhoto chatPhoto = M0.photo;
                    if (chatPhoto != null) {
                        fileLocation2 = chatPhoto.photo_big;
                    }
                }
                fileLocation2 = null;
                if (fileLocation2 != null) {
                    int[] iArr2 = new int[2];
                    n92Var.e.getLocationInWindow(iArr2);
                    ng8 ng8Var2 = new ng8();
                    ng8Var2.b = iArr2[0];
                    ng8Var2.c = iArr2[1];
                    mb0 mb0Var2 = n92Var.e;
                    ng8Var2.d = mb0Var2;
                    ImageReceiver imageReceiver2 = mb0Var2.getImageReceiver();
                    ng8Var2.a = imageReceiver2;
                    if (j == 0) {
                    }
                    ng8Var2.f = j;
                    ng8Var2.e = imageReceiver2.p();
                    ng8Var2.g = -1L;
                    ng8Var2.h = n92Var.e.getImageReceiver().z();
                    ng8Var2.k = n92Var.d.getScaleX();
                    ng8Var2.p = true;
                    return ng8Var2;
                }
            }
        }
        return null;
    }

    @Override // gg8, mg8
    public final boolean N() {
        n92 n92Var = this.a;
        long j = n92Var.C0;
        if (j == 0) {
            return true;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        tL_photos_updateProfilePhoto.bot = n92Var.getMessagesController().o1(j);
        tL_photos_updateProfilePhoto.flags |= 2;
        tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        n92Var.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new ye(this, (byte) 12));
        return false;
    }

    @Override // gg8, mg8
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override // gg8, mg8
    public final int x() {
        return 1;
    }
}
