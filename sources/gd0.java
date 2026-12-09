// default package

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gd0 {
    public final ws5 a;
    public final ws5 b;
    public final ws5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final md0[] i;
    public final id0 j;

    public gd0(ws5 ws5Var, ws5 ws5Var2, ws5 ws5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, md0[] md0VarArr, id0 id0Var) {
        this.a = ws5Var;
        this.b = ws5Var2;
        this.c = ws5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = md0VarArr;
        this.j = id0Var;
    }

    public static gd0 a(TLRPC.Chat chat, TLRPC.ChatFull chatFull, md0... md0VarArr) {
        ws5 ws5Var;
        String str;
        TLRPC.ChatPhoto chatPhoto;
        ws5 m = ws5.m(njc.t0, 0, chat);
        ws5 m2 = ws5.m(njc.t0, 1, chat);
        String str2 = null;
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (chat == null || (chatPhoto = chat.photo) == null) ? null : chatPhoto.strippedBitmap;
        TLRPC.Photo photo = chatFull.chat_photo;
        if (photo == null || photo.video_sizes.isEmpty()) {
            ws5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize y = hf4.y(1000, chatFull.chat_photo.video_sizes);
            ws5Var = ws5.j(y, chatFull.chat_photo);
            str = hf4.s(null, y);
        }
        if (ws5Var != null && ws5Var.p == 2) {
            str2 = "g";
        }
        return new gd0(m, m2, ws5Var, str3, str2, str, bitmapDrawable, chat, md0VarArr, null);
    }

    public static gd0 b(TLRPC.User user, int i, md0... md0VarArr) {
        TLRPC.UserProfilePhoto userProfilePhoto;
        ws5 m = ws5.m(njc.t0, 0, user);
        ws5 m2 = ws5.m(njc.t0, 1, user);
        BitmapDrawable bitmapDrawable = null;
        String str = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new gd0(m, m2, null, str, null, null, bitmapDrawable, user, md0VarArr, new nd0(i, dv7.G0, user));
    }

    public static gd0 c(TLRPC.User user, TLRPC.UserFull userFull, md0... md0VarArr) {
        ws5 ws5Var;
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        ws5 m = ws5.m(njc.t0, 0, userFull.user);
        String str2 = null;
        if (m == null && (photo = userFull.profile_photo) != null) {
            m = ws5.i(hf4.x(photo.sizes, 500, false, null, false), userFull.profile_photo);
        }
        ws5 ws5Var2 = m;
        ws5 m2 = ws5.m(njc.t0, 1, userFull.user);
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (user == null || (userProfilePhoto = user.photo) == null) ? null : userProfilePhoto.strippedBitmap;
        TLRPC.Photo photo2 = userFull.profile_photo;
        if (photo2 == null || photo2.video_sizes.isEmpty()) {
            ws5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize y = hf4.y(1000, userFull.profile_photo.video_sizes);
            ws5 j = ws5.j(y, userFull.profile_photo);
            str = hf4.s(null, y);
            ws5Var = j;
        }
        if (ws5Var != null && ws5Var.p == 2) {
            str2 = "g";
        }
        return new gd0(ws5Var2, m2, ws5Var, str3, str2, str, bitmapDrawable, userFull.user, md0VarArr, null);
    }
}
