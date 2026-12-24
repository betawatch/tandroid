// default package

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class se0 {
    public final xz5 a;
    public final xz5 b;
    public final xz5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final ye0[] i;
    public final ue0 j;

    public se0(xz5 xz5Var, xz5 xz5Var2, xz5 xz5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, ye0[] ye0VarArr, ue0 ue0Var) {
        this.a = xz5Var;
        this.b = xz5Var2;
        this.c = xz5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = ye0VarArr;
        this.j = ue0Var;
    }

    public static se0 a(TLRPC.Chat chat, TLRPC.ChatFull chatFull, ye0... ye0VarArr) {
        xz5 xz5Var;
        String str;
        TLRPC.ChatPhoto chatPhoto;
        xz5 m = xz5.m(hwc.w0, 0, chat);
        xz5 m2 = xz5.m(hwc.w0, 1, chat);
        String str2 = null;
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (chat == null || (chatPhoto = chat.photo) == null) ? null : chatPhoto.strippedBitmap;
        TLRPC.Photo photo = chatFull.chat_photo;
        if (photo == null || photo.video_sizes.isEmpty()) {
            xz5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize z = ok4.z(1000, chatFull.chat_photo.video_sizes);
            xz5Var = xz5.j(z, chatFull.chat_photo);
            str = ok4.t(null, z);
        }
        if (xz5Var != null && xz5Var.p == 2) {
            str2 = "g";
        }
        return new se0(m, m2, xz5Var, str3, str2, str, bitmapDrawable, chat, ye0VarArr, null);
    }

    public static se0 b(TLRPC.User user, int i, ye0... ye0VarArr) {
        TLRPC.UserProfilePhoto userProfilePhoto;
        xz5 m = xz5.m(hwc.w0, 0, user);
        xz5 m2 = xz5.m(hwc.w0, 1, user);
        BitmapDrawable bitmapDrawable = null;
        String str = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new se0(m, m2, null, str, null, null, bitmapDrawable, user, ye0VarArr, new ze0(i, j38.G0, user));
    }

    public static se0 c(TLRPC.User user, TLRPC.UserFull userFull, ye0... ye0VarArr) {
        xz5 xz5Var;
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        xz5 m = xz5.m(hwc.w0, 0, userFull.user);
        String str2 = null;
        if (m == null && (photo = userFull.profile_photo) != null) {
            m = xz5.i(ok4.y(photo.sizes, 500, false, null, false), userFull.profile_photo);
        }
        xz5 xz5Var2 = m;
        xz5 m2 = xz5.m(hwc.w0, 1, userFull.user);
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (user == null || (userProfilePhoto = user.photo) == null) ? null : userProfilePhoto.strippedBitmap;
        TLRPC.Photo photo2 = userFull.profile_photo;
        if (photo2 == null || photo2.video_sizes.isEmpty()) {
            xz5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize z = ok4.z(1000, userFull.profile_photo.video_sizes);
            xz5 j = xz5.j(z, userFull.profile_photo);
            str = ok4.t(null, z);
            xz5Var = j;
        }
        if (xz5Var != null && xz5Var.p == 2) {
            str2 = "g";
        }
        return new se0(xz5Var2, m2, xz5Var, str3, str2, str, bitmapDrawable, userFull.user, ye0VarArr, null);
    }
}
