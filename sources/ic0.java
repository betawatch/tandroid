// default package

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ic0 {
    public final jq5 a;
    public final jq5 b;
    public final jq5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final oc0[] i;
    public final kc0 j;

    public ic0(jq5 jq5Var, jq5 jq5Var2, jq5 jq5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, oc0[] oc0VarArr, kc0 kc0Var) {
        this.a = jq5Var;
        this.b = jq5Var2;
        this.c = jq5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = oc0VarArr;
        this.j = kc0Var;
    }

    public static ic0 a(TLRPC.Chat chat, TLRPC.ChatFull chatFull, oc0... oc0VarArr) {
        jq5 jq5Var;
        String str;
        TLRPC.ChatPhoto chatPhoto;
        jq5 m = jq5.m(bgc.t0, 0, chat);
        jq5 m2 = jq5.m(bgc.t0, 1, chat);
        String str2 = null;
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (chat == null || (chatPhoto = chat.photo) == null) ? null : chatPhoto.strippedBitmap;
        TLRPC.Photo photo = chatFull.chat_photo;
        if (photo == null || photo.video_sizes.isEmpty()) {
            jq5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize y = vd4.y(1000, chatFull.chat_photo.video_sizes);
            jq5Var = jq5.j(y, chatFull.chat_photo);
            str = vd4.s(null, y);
        }
        if (jq5Var != null && jq5Var.p == 2) {
            str2 = "g";
        }
        return new ic0(m, m2, jq5Var, str3, str2, str, bitmapDrawable, chat, oc0VarArr, null);
    }

    public static ic0 b(TLRPC.User user, int i, oc0... oc0VarArr) {
        TLRPC.UserProfilePhoto userProfilePhoto;
        jq5 m = jq5.m(bgc.t0, 0, user);
        jq5 m2 = jq5.m(bgc.t0, 1, user);
        BitmapDrawable bitmapDrawable = null;
        String str = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new ic0(m, m2, null, str, null, null, bitmapDrawable, user, oc0VarArr, new pc0(i, nr7.E0, user));
    }

    public static ic0 c(TLRPC.User user, TLRPC.UserFull userFull, oc0... oc0VarArr) {
        jq5 jq5Var;
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        jq5 m = jq5.m(bgc.t0, 0, userFull.user);
        String str2 = null;
        if (m == null && (photo = userFull.profile_photo) != null) {
            m = jq5.i(vd4.x(photo.sizes, 500, false, null, false), userFull.profile_photo);
        }
        jq5 jq5Var2 = m;
        jq5 m2 = jq5.m(bgc.t0, 1, userFull.user);
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (user == null || (userProfilePhoto = user.photo) == null) ? null : userProfilePhoto.strippedBitmap;
        TLRPC.Photo photo2 = userFull.profile_photo;
        if (photo2 == null || photo2.video_sizes.isEmpty()) {
            jq5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize y = vd4.y(1000, userFull.profile_photo.video_sizes);
            jq5 j = jq5.j(y, userFull.profile_photo);
            str = vd4.s(null, y);
            jq5Var = j;
        }
        if (jq5Var != null && jq5Var.p == 2) {
            str2 = "g";
        }
        return new ic0(jq5Var2, m2, jq5Var, str3, str2, str, bitmapDrawable, userFull.user, oc0VarArr, null);
    }
}
