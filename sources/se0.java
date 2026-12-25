// default package

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class se0 {
    public final tz5 a;
    public final tz5 b;
    public final tz5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final ye0[] i;
    public final ue0 j;

    public se0(tz5 tz5Var, tz5 tz5Var2, tz5 tz5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, ye0[] ye0VarArr, ue0 ue0Var) {
        this.a = tz5Var;
        this.b = tz5Var2;
        this.c = tz5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = ye0VarArr;
        this.j = ue0Var;
    }

    public static se0 a(TLRPC.Chat chat, TLRPC.ChatFull chatFull, ye0... ye0VarArr) {
        tz5 tz5Var;
        String str;
        TLRPC.ChatPhoto chatPhoto;
        tz5 m = tz5.m(yuc.w0, 0, chat);
        tz5 m2 = tz5.m(yuc.w0, 1, chat);
        String str2 = null;
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (chat == null || (chatPhoto = chat.photo) == null) ? null : chatPhoto.strippedBitmap;
        TLRPC.Photo photo = chatFull.chat_photo;
        if (photo == null || photo.video_sizes.isEmpty()) {
            tz5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize z = mk4.z(1000, chatFull.chat_photo.video_sizes);
            tz5Var = tz5.j(z, chatFull.chat_photo);
            str = mk4.t(null, z);
        }
        if (tz5Var != null && tz5Var.p == 2) {
            str2 = "g";
        }
        return new se0(m, m2, tz5Var, str3, str2, str, bitmapDrawable, chat, ye0VarArr, null);
    }

    public static se0 b(TLRPC.User user, int i, ye0... ye0VarArr) {
        TLRPC.UserProfilePhoto userProfilePhoto;
        tz5 m = tz5.m(yuc.w0, 0, user);
        tz5 m2 = tz5.m(yuc.w0, 1, user);
        BitmapDrawable bitmapDrawable = null;
        String str = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new se0(m, m2, null, str, null, null, bitmapDrawable, user, ye0VarArr, new ze0(i, v28.G0, user));
    }

    public static se0 c(TLRPC.User user, TLRPC.UserFull userFull, ye0... ye0VarArr) {
        tz5 tz5Var;
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        tz5 m = tz5.m(yuc.w0, 0, userFull.user);
        String str2 = null;
        if (m == null && (photo = userFull.profile_photo) != null) {
            m = tz5.i(mk4.y(photo.sizes, 500, false, null, false), userFull.profile_photo);
        }
        tz5 tz5Var2 = m;
        tz5 m2 = tz5.m(yuc.w0, 1, userFull.user);
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (user == null || (userProfilePhoto = user.photo) == null) ? null : userProfilePhoto.strippedBitmap;
        TLRPC.Photo photo2 = userFull.profile_photo;
        if (photo2 == null || photo2.video_sizes.isEmpty()) {
            tz5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize z = mk4.z(1000, userFull.profile_photo.video_sizes);
            tz5 j = tz5.j(z, userFull.profile_photo);
            str = mk4.t(null, z);
            tz5Var = j;
        }
        if (tz5Var != null && tz5Var.p == 2) {
            str2 = "g";
        }
        return new se0(tz5Var2, m2, tz5Var, str3, str2, str, bitmapDrawable, userFull.user, ye0VarArr, null);
    }
}
