// default package

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hd0 {
    public final tt5 a;
    public final tt5 b;
    public final tt5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final nd0[] i;
    public final jd0 j;

    public hd0(tt5 tt5Var, tt5 tt5Var2, tt5 tt5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, nd0[] nd0VarArr, jd0 jd0Var) {
        this.a = tt5Var;
        this.b = tt5Var2;
        this.c = tt5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = nd0VarArr;
        this.j = jd0Var;
    }

    public static hd0 a(TLRPC.Chat chat, TLRPC.ChatFull chatFull, nd0... nd0VarArr) {
        tt5 tt5Var;
        String str;
        TLRPC.ChatPhoto chatPhoto;
        tt5 m = tt5.m(glc.t0, 0, chat);
        tt5 m2 = tt5.m(glc.t0, 1, chat);
        String str2 = null;
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (chat == null || (chatPhoto = chat.photo) == null) ? null : chatPhoto.strippedBitmap;
        TLRPC.Photo photo = chatFull.chat_photo;
        if (photo == null || photo.video_sizes.isEmpty()) {
            tt5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize y = xf4.y(1000, chatFull.chat_photo.video_sizes);
            tt5Var = tt5.j(y, chatFull.chat_photo);
            str = xf4.s(null, y);
        }
        if (tt5Var != null && tt5Var.p == 2) {
            str2 = "g";
        }
        return new hd0(m, m2, tt5Var, str3, str2, str, bitmapDrawable, chat, nd0VarArr, null);
    }

    public static hd0 b(TLRPC.User user, int i, nd0... nd0VarArr) {
        TLRPC.UserProfilePhoto userProfilePhoto;
        tt5 m = tt5.m(glc.t0, 0, user);
        tt5 m2 = tt5.m(glc.t0, 1, user);
        BitmapDrawable bitmapDrawable = null;
        String str = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new hd0(m, m2, null, str, null, null, bitmapDrawable, user, nd0VarArr, new od0(i, sv7.G0, user));
    }

    public static hd0 c(TLRPC.User user, TLRPC.UserFull userFull, nd0... nd0VarArr) {
        tt5 tt5Var;
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        tt5 m = tt5.m(glc.t0, 0, userFull.user);
        String str2 = null;
        if (m == null && (photo = userFull.profile_photo) != null) {
            m = tt5.i(xf4.x(photo.sizes, 500, false, null, false), userFull.profile_photo);
        }
        tt5 tt5Var2 = m;
        tt5 m2 = tt5.m(glc.t0, 1, userFull.user);
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (user == null || (userProfilePhoto = user.photo) == null) ? null : userProfilePhoto.strippedBitmap;
        TLRPC.Photo photo2 = userFull.profile_photo;
        if (photo2 == null || photo2.video_sizes.isEmpty()) {
            tt5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize y = xf4.y(1000, userFull.profile_photo.video_sizes);
            tt5 j = tt5.j(y, userFull.profile_photo);
            str = xf4.s(null, y);
            tt5Var = j;
        }
        if (tt5Var != null && tt5Var.p == 2) {
            str2 = "g";
        }
        return new hd0(tt5Var2, m2, tt5Var, str3, str2, str, bitmapDrawable, userFull.user, nd0VarArr, null);
    }
}
