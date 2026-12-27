// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class lp8 {
    public static void a(TLRPC.Photo photo, TLRPC.User user, boolean z) {
        ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
        boolean z2 = false;
        TLRPC.PhotoSize y = gk4.y(arrayList, 100, false, null, false);
        TLRPC.PhotoSize y2 = gk4.y(arrayList, 1000, false, null, false);
        user.flags |= 32;
        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
        user.photo = tL_userProfilePhoto;
        tL_userProfilePhoto.personal = z;
        tL_userProfilePhoto.photo_id = photo.id;
        ArrayList<TLRPC.VideoSize> arrayList2 = photo.video_sizes;
        if (arrayList2 != null && arrayList2.size() > 0) {
            z2 = true;
        }
        tL_userProfilePhoto.has_video = z2;
        if (y != null) {
            user.photo.photo_small = y.location;
        }
        if (y2 != null) {
            user.photo.photo_big = y2.location;
        }
    }

    public static void b(int i, TLRPC.Photo photo, TLRPC.Photo photo2) {
        TLRPC.PhotoSize y = gk4.y(photo.sizes, 100, false, null, false);
        TLRPC.PhotoSize y2 = gk4.y(photo.sizes, 1000, false, null, false);
        TLRPC.PhotoSize y3 = gk4.y(photo2.sizes, 100, false, null, false);
        TLRPC.PhotoSize y4 = gk4.y(photo2.sizes, 1000, false, null, false);
        if (y3 != null && y != null) {
            gk4.I(i);
            File M = gk4.M(y3, null, true, true);
            gk4.I(i);
            gk4.M(y, null, true, true).renameTo(M);
            StringBuilder sb = new StringBuilder();
            sb.append(y.location.volume_id);
            sb.append("_");
            String j = uwb.j(sb, y.location.local_id, "@50_50");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(y3.location.volume_id);
            sb2.append("_");
            lz5.z().P(j, uwb.j(sb2, y3.location.local_id, "@50_50"), mz5.i(y, photo));
        }
        if (y4 == null || y2 == null) {
            return;
        }
        gk4.I(i);
        File M2 = gk4.M(y4, null, true, true);
        gk4.I(i);
        gk4.M(y2, null, true, true).renameTo(M2);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(y2.location.volume_id);
        sb3.append("_");
        String j2 = uwb.j(sb3, y2.location.local_id, "@150_150");
        StringBuilder sb4 = new StringBuilder();
        sb4.append(y4.location.volume_id);
        sb4.append("_");
        lz5.z().P(j2, uwb.j(sb4, y4.location.local_id, "@150_150"), mz5.i(y2, photo));
    }
}
