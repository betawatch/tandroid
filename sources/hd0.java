// default package

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class hd0 {
    public final gu5 a;
    public final gu5 b;
    public final gu5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final nd0[] i;
    public final jd0 j;

    public hd0(gu5 gu5Var, gu5 gu5Var2, gu5 gu5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, nd0[] nd0VarArr, jd0 jd0Var) {
        this.a = gu5Var;
        this.b = gu5Var2;
        this.c = gu5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = nd0VarArr;
        this.j = jd0Var;
    }

    public static hd0 a(TLRPC.Chat chat, TLRPC.ChatFull chatFull, nd0... nd0VarArr) {
        gu5 gu5Var;
        String str;
        TLRPC.ChatPhoto chatPhoto;
        gu5 m = gu5.m(znc.t0, 0, chat);
        gu5 m2 = gu5.m(znc.t0, 1, chat);
        String str2 = null;
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (chat == null || (chatPhoto = chat.photo) == null) ? null : chatPhoto.strippedBitmap;
        TLRPC.Photo photo = chatFull.chat_photo;
        if (photo == null || photo.video_sizes.isEmpty()) {
            gu5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize z = uf4.z(1000, chatFull.chat_photo.video_sizes);
            gu5Var = gu5.j(z, chatFull.chat_photo);
            str = uf4.t(null, z);
        }
        if (gu5Var != null && gu5Var.p == 2) {
            str2 = "g";
        }
        return new hd0(m, m2, gu5Var, str3, str2, str, bitmapDrawable, chat, nd0VarArr, null);
    }

    public static hd0 b(TLRPC.User user, int i, nd0... nd0VarArr) {
        TLRPC.UserProfilePhoto userProfilePhoto;
        gu5 m = gu5.m(znc.t0, 0, user);
        gu5 m2 = gu5.m(znc.t0, 1, user);
        BitmapDrawable bitmapDrawable = null;
        String str = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new hd0(m, m2, null, str, null, null, bitmapDrawable, user, nd0VarArr, new od0(i, xw7.G0, user));
    }

    public static hd0 c(TLRPC.User user, TLRPC.UserFull userFull, nd0... nd0VarArr) {
        gu5 gu5Var;
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        gu5 m = gu5.m(znc.t0, 0, userFull.user);
        String str2 = null;
        if (m == null && (photo = userFull.profile_photo) != null) {
            m = gu5.i(uf4.y(photo.sizes, 500, false, null, false), userFull.profile_photo);
        }
        gu5 gu5Var2 = m;
        gu5 m2 = gu5.m(znc.t0, 1, userFull.user);
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (user == null || (userProfilePhoto = user.photo) == null) ? null : userProfilePhoto.strippedBitmap;
        TLRPC.Photo photo2 = userFull.profile_photo;
        if (photo2 == null || photo2.video_sizes.isEmpty()) {
            gu5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize z = uf4.z(1000, userFull.profile_photo.video_sizes);
            gu5 j = gu5.j(z, userFull.profile_photo);
            str = uf4.t(null, z);
            gu5Var = j;
        }
        if (gu5Var != null && gu5Var.p == 2) {
            str2 = "g";
        }
        return new hd0(gu5Var2, m2, gu5Var, str3, str2, str, bitmapDrawable, userFull.user, nd0VarArr, null);
    }
}
