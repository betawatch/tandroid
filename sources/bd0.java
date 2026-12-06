// default package

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bd0 {
    public final sr5 a;
    public final sr5 b;
    public final sr5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final hd0[] i;
    public final dd0 j;

    public bd0(sr5 sr5Var, sr5 sr5Var2, sr5 sr5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, hd0[] hd0VarArr, dd0 dd0Var) {
        this.a = sr5Var;
        this.b = sr5Var2;
        this.c = sr5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = hd0VarArr;
        this.j = dd0Var;
    }

    public static bd0 a(TLRPC.Chat chat, TLRPC.ChatFull chatFull, hd0... hd0VarArr) {
        sr5 sr5Var;
        String str;
        TLRPC.ChatPhoto chatPhoto;
        sr5 m = sr5.m(uic.t0, 0, chat);
        sr5 m2 = sr5.m(uic.t0, 1, chat);
        String str2 = null;
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (chat == null || (chatPhoto = chat.photo) == null) ? null : chatPhoto.strippedBitmap;
        TLRPC.Photo photo = chatFull.chat_photo;
        if (photo == null || photo.video_sizes.isEmpty()) {
            sr5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize y = df4.y(1000, chatFull.chat_photo.video_sizes);
            sr5Var = sr5.j(y, chatFull.chat_photo);
            str = df4.s(null, y);
        }
        if (sr5Var != null && sr5Var.p == 2) {
            str2 = "g";
        }
        return new bd0(m, m2, sr5Var, str3, str2, str, bitmapDrawable, chat, hd0VarArr, null);
    }

    public static bd0 b(TLRPC.User user, int i, hd0... hd0VarArr) {
        TLRPC.UserProfilePhoto userProfilePhoto;
        sr5 m = sr5.m(uic.t0, 0, user);
        sr5 m2 = sr5.m(uic.t0, 1, user);
        BitmapDrawable bitmapDrawable = null;
        String str = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new bd0(m, m2, null, str, null, null, bitmapDrawable, user, hd0VarArr, new id0(i, yt7.G0, user));
    }

    public static bd0 c(TLRPC.User user, TLRPC.UserFull userFull, hd0... hd0VarArr) {
        sr5 sr5Var;
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        sr5 m = sr5.m(uic.t0, 0, userFull.user);
        String str2 = null;
        if (m == null && (photo = userFull.profile_photo) != null) {
            m = sr5.i(df4.x(photo.sizes, 500, false, null, false), userFull.profile_photo);
        }
        sr5 sr5Var2 = m;
        sr5 m2 = sr5.m(uic.t0, 1, userFull.user);
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (user == null || (userProfilePhoto = user.photo) == null) ? null : userProfilePhoto.strippedBitmap;
        TLRPC.Photo photo2 = userFull.profile_photo;
        if (photo2 == null || photo2.video_sizes.isEmpty()) {
            sr5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize y = df4.y(1000, userFull.profile_photo.video_sizes);
            sr5 j = sr5.j(y, userFull.profile_photo);
            str = df4.s(null, y);
            sr5Var = j;
        }
        if (sr5Var != null && sr5Var.p == 2) {
            str2 = "g";
        }
        return new bd0(sr5Var2, m2, sr5Var, str3, str2, str, bitmapDrawable, userFull.user, hd0VarArr, null);
    }
}
