// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ml7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ wp7 b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ long d;

    public /* synthetic */ ml7(wp7 wp7Var, long j, TLObject tLObject) {
        this.b = wp7Var;
        this.d = j;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLObject tLObject = this.c;
        wp7 wp7Var = this.b;
        switch (b) {
            case 0:
                wp7Var.p0.l(j);
                if (tLObject != null) {
                    glc glcVar = (glc) tLObject;
                    TLRPC.PeerSettings peerSettings = glcVar.settings;
                    wp7Var.q4(glcVar.users, false);
                    wp7Var.j4(glcVar.chats, false);
                    wp7Var.M4(j, peerSettings);
                    break;
                }
                break;
            default:
                doc docVar = (doc) tLObject;
                TLRPC.User b2 = wp7Var.b2(Long.valueOf(wp7Var.getUserConfig().e()));
                if (b2 == null) {
                    b2 = wp7Var.getUserConfig().f();
                    wp7Var.p4(b2, false, false);
                } else {
                    wp7Var.getUserConfig().v(b2);
                }
                if (b2 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(b2);
                    wp7Var.getMessagesStorage().r1(arrayList, null, false, true);
                    if (docVar.photo instanceof TLRPC.TL_photo) {
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        b2.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.has_video = !docVar.photo.video_sizes.isEmpty();
                        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
                        TLRPC.Photo photo = docVar.photo;
                        userProfilePhoto.photo_id = photo.id;
                        userProfilePhoto.photo_small = gk4.y(photo.sizes, q28.f2, false, null, false).location;
                        b2.photo.photo_big = gk4.y(docVar.photo.sizes, 800, false, null, false).location;
                        b2.photo.dc_id = docVar.photo.dc_id;
                    } else {
                        b2.photo = new TLRPC.TL_userProfilePhotoEmpty();
                    }
                    TLRPC.UserFull c2 = wp7Var.c2(j);
                    if (c2 != null) {
                        c2.profile_photo = docVar.photo;
                        wp7Var.getMessagesStorage().q2(c2, false);
                    }
                    wp7Var.getUserConfig().f().photo = b2.photo;
                    wp7Var.p4(b2, false, false);
                    wp7Var.getNotificationCenter().k(49, new Object[0]);
                    q28 notificationCenter = wp7Var.getNotificationCenter();
                    int i = wp7.A5;
                    notificationCenter.k(2, Integer.valueOf(wp7.A5));
                    wp7Var.getNotificationCenter().k(2, 2);
                    wp7Var.getUserConfig().u(true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ml7(wp7 wp7Var, TLObject tLObject, long j) {
        this.b = wp7Var;
        this.c = tLObject;
        this.d = j;
    }
}
