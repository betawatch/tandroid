// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ca7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ce7 b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ long d;

    public /* synthetic */ ca7(ce7 ce7Var, long j, TLObject tLObject) {
        this.b = ce7Var;
        this.d = j;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLObject tLObject = this.c;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                ce7Var.k0.l(j);
                if (tLObject != null) {
                    TLRPC.TL_messages_peerSettings tL_messages_peerSettings = (TLRPC.TL_messages_peerSettings) tLObject;
                    TLRPC.PeerSettings peerSettings = tL_messages_peerSettings.settings;
                    ce7Var.j4(tL_messages_peerSettings.users, false);
                    ce7Var.c4(tL_messages_peerSettings.chats, false);
                    ce7Var.F4(j, peerSettings);
                    break;
                }
                break;
            default:
                TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                TLRPC.User X1 = ce7Var.X1(Long.valueOf(ce7Var.getUserConfig().e()));
                if (X1 == null) {
                    X1 = ce7Var.getUserConfig().f();
                    ce7Var.i4(X1, false, false);
                } else {
                    ce7Var.getUserConfig().v(X1);
                }
                if (X1 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(X1);
                    ce7Var.getMessagesStorage().n1(arrayList, null, false, true);
                    if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        X1.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.has_video = !tL_photos_photo.photo.video_sizes.isEmpty();
                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                        TLRPC.Photo photo = tL_photos_photo.photo;
                        userProfilePhoto.photo_id = photo.id;
                        userProfilePhoto.photo_small = tc4.x(photo.sizes, ep7.f2, false, null, false).location;
                        X1.photo.photo_big = tc4.x(tL_photos_photo.photo.sizes, 800, false, null, false).location;
                        X1.photo.dc_id = tL_photos_photo.photo.dc_id;
                    } else {
                        X1.photo = new TLRPC.TL_userProfilePhotoEmpty();
                    }
                    TLRPC.UserFull Y1 = ce7Var.Y1(j);
                    if (Y1 != null) {
                        Y1.profile_photo = tL_photos_photo.photo;
                        ce7Var.getMessagesStorage().l2(Y1, false);
                    }
                    ce7Var.getUserConfig().f().photo = X1.photo;
                    ce7Var.i4(X1, false, false);
                    ce7Var.getNotificationCenter().k(47, new Object[0]);
                    ep7 notificationCenter = ce7Var.getNotificationCenter();
                    int i = ce7.s5;
                    notificationCenter.k(2, Integer.valueOf(ce7.s5));
                    ce7Var.getNotificationCenter().k(2, 2);
                    ce7Var.getUserConfig().u(true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ca7(ce7 ce7Var, TLObject tLObject, long j) {
        this.b = ce7Var;
        this.c = tLObject;
        this.d = j;
    }
}
