// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class jd7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ kh7 b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ long d;

    public /* synthetic */ jd7(kh7 kh7Var, long j, TLObject tLObject) {
        this.b = kh7Var;
        this.d = j;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLObject tLObject = this.c;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                kh7Var.m0.l(j);
                if (tLObject != null) {
                    TLRPC.TL_messages_peerSettings tL_messages_peerSettings = (TLRPC.TL_messages_peerSettings) tLObject;
                    TLRPC.PeerSettings peerSettings = tL_messages_peerSettings.settings;
                    kh7Var.k4(tL_messages_peerSettings.users, false);
                    kh7Var.d4(tL_messages_peerSettings.chats, false);
                    kh7Var.G4(j, peerSettings);
                    break;
                }
                break;
            default:
                TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                TLRPC.User X1 = kh7Var.X1(Long.valueOf(kh7Var.getUserConfig().e()));
                if (X1 == null) {
                    X1 = kh7Var.getUserConfig().f();
                    kh7Var.j4(X1, false, false);
                } else {
                    kh7Var.getUserConfig().v(X1);
                }
                if (X1 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(X1);
                    kh7Var.getMessagesStorage().o1(arrayList, null, false, true);
                    if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        X1.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.has_video = !tL_photos_photo.photo.video_sizes.isEmpty();
                        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
                        TLRPC.Photo photo = tL_photos_photo.photo;
                        userProfilePhoto.photo_id = photo.id;
                        userProfilePhoto.photo_small = ze4.x(photo.sizes, rt7.f2, false, null, false).location;
                        X1.photo.photo_big = ze4.x(tL_photos_photo.photo.sizes, 800, false, null, false).location;
                        X1.photo.dc_id = tL_photos_photo.photo.dc_id;
                    } else {
                        X1.photo = new TLRPC.TL_userProfilePhotoEmpty();
                    }
                    TLRPC.UserFull Y1 = kh7Var.Y1(j);
                    if (Y1 != null) {
                        Y1.profile_photo = tL_photos_photo.photo;
                        kh7Var.getMessagesStorage().m2(Y1, false);
                    }
                    kh7Var.getUserConfig().f().photo = X1.photo;
                    kh7Var.j4(X1, false, false);
                    kh7Var.getNotificationCenter().k(49, new Object[0]);
                    rt7 notificationCenter = kh7Var.getNotificationCenter();
                    int i = kh7.u5;
                    notificationCenter.k(2, Integer.valueOf(kh7.u5));
                    kh7Var.getNotificationCenter().k(2, 2);
                    kh7Var.getUserConfig().u(true);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ jd7(kh7 kh7Var, TLObject tLObject, long j) {
        this.b = kh7Var;
        this.c = tLObject;
        this.d = j;
    }
}
