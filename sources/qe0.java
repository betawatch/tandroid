// default package

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qe0 {
    public final oz5 a;
    public final oz5 b;
    public final oz5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final we0[] i;
    public final se0 j;

    public qe0(oz5 oz5Var, oz5 oz5Var2, oz5 oz5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, we0[] we0VarArr, se0 se0Var) {
        this.a = oz5Var;
        this.b = oz5Var2;
        this.c = oz5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = we0VarArr;
        this.j = se0Var;
    }

    public static qe0 a(TLRPC.Chat chat, TLRPC.ChatFull chatFull, we0... we0VarArr) {
        oz5 oz5Var;
        String str;
        TLRPC.ChatPhoto chatPhoto;
        oz5 m = oz5.m(mfe.w0, 0, chat);
        oz5 m2 = oz5.m(mfe.w0, 1, chat);
        String str2 = null;
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (chat == null || (chatPhoto = chat.photo) == null) ? null : chatPhoto.strippedBitmap;
        TLRPC.Photo photo = chatFull.chat_photo;
        if (photo == null || photo.video_sizes.isEmpty()) {
            oz5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize z = hk4.z(1000, chatFull.chat_photo.video_sizes);
            oz5Var = oz5.j(z, chatFull.chat_photo);
            str = hk4.t(null, z);
        }
        if (oz5Var != null && oz5Var.p == 2) {
            str2 = "g";
        }
        return new qe0(m, m2, oz5Var, str3, str2, str, bitmapDrawable, chat, we0VarArr, null);
    }

    public static qe0 b(TLRPC.User user, int i, we0... we0VarArr) {
        TLRPC.UserProfilePhoto userProfilePhoto;
        oz5 m = oz5.m(mfe.w0, 0, user);
        oz5 m2 = oz5.m(mfe.w0, 1, user);
        BitmapDrawable bitmapDrawable = null;
        String str = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new qe0(m, m2, null, str, null, null, bitmapDrawable, user, we0VarArr, new xe0(i, e38.G0, user));
    }

    public static qe0 c(TLRPC.User user, TLRPC.UserFull userFull, we0... we0VarArr) {
        oz5 oz5Var;
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        oz5 m = oz5.m(mfe.w0, 0, userFull.user);
        String str2 = null;
        if (m == null && (photo = userFull.profile_photo) != null) {
            m = oz5.i(hk4.y(photo.sizes, 500, false, null, false), userFull.profile_photo);
        }
        oz5 oz5Var2 = m;
        oz5 m2 = oz5.m(mfe.w0, 1, userFull.user);
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (user == null || (userProfilePhoto = user.photo) == null) ? null : userProfilePhoto.strippedBitmap;
        TLRPC.Photo photo2 = userFull.profile_photo;
        if (photo2 == null || photo2.video_sizes.isEmpty()) {
            oz5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize z = hk4.z(1000, userFull.profile_photo.video_sizes);
            oz5 j = oz5.j(z, userFull.profile_photo);
            str = hk4.t(null, z);
            oz5Var = j;
        }
        if (oz5Var != null && oz5Var.p == 2) {
            str2 = "g";
        }
        return new qe0(oz5Var2, m2, oz5Var, str3, str2, str, bitmapDrawable, userFull.user, we0VarArr, null);
    }
}
