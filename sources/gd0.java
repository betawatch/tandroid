// default package

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gd0 {
    public final vs5 a;
    public final vs5 b;
    public final vs5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final md0[] i;
    public final id0 j;

    public gd0(vs5 vs5Var, vs5 vs5Var2, vs5 vs5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, md0[] md0VarArr, id0 id0Var) {
        this.a = vs5Var;
        this.b = vs5Var2;
        this.c = vs5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = md0VarArr;
        this.j = id0Var;
    }

    public static gd0 a(TLRPC.Chat chat, TLRPC.ChatFull chatFull, md0... md0VarArr) {
        vs5 vs5Var;
        String str;
        TLRPC.ChatPhoto chatPhoto;
        vs5 m = vs5.m(djc.t0, 0, chat);
        vs5 m2 = vs5.m(djc.t0, 1, chat);
        String str2 = null;
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (chat == null || (chatPhoto = chat.photo) == null) ? null : chatPhoto.strippedBitmap;
        TLRPC.Photo photo = chatFull.chat_photo;
        if (photo == null || photo.video_sizes.isEmpty()) {
            vs5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize y = gf4.y(1000, chatFull.chat_photo.video_sizes);
            vs5Var = vs5.j(y, chatFull.chat_photo);
            str = gf4.s(null, y);
        }
        if (vs5Var != null && vs5Var.p == 2) {
            str2 = "g";
        }
        return new gd0(m, m2, vs5Var, str3, str2, str, bitmapDrawable, chat, md0VarArr, null);
    }

    public static gd0 b(TLRPC.User user, int i, md0... md0VarArr) {
        TLRPC.UserProfilePhoto userProfilePhoto;
        vs5 m = vs5.m(djc.t0, 0, user);
        vs5 m2 = vs5.m(djc.t0, 1, user);
        BitmapDrawable bitmapDrawable = null;
        String str = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new gd0(m, m2, null, str, null, null, bitmapDrawable, user, md0VarArr, new nd0(i, ru7.G0, user));
    }

    public static gd0 c(TLRPC.User user, TLRPC.UserFull userFull, md0... md0VarArr) {
        vs5 vs5Var;
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        vs5 m = vs5.m(djc.t0, 0, userFull.user);
        String str2 = null;
        if (m == null && (photo = userFull.profile_photo) != null) {
            m = vs5.i(gf4.x(photo.sizes, 500, false, null, false), userFull.profile_photo);
        }
        vs5 vs5Var2 = m;
        vs5 m2 = vs5.m(djc.t0, 1, userFull.user);
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (user == null || (userProfilePhoto = user.photo) == null) ? null : userProfilePhoto.strippedBitmap;
        TLRPC.Photo photo2 = userFull.profile_photo;
        if (photo2 == null || photo2.video_sizes.isEmpty()) {
            vs5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize y = gf4.y(1000, userFull.profile_photo.video_sizes);
            vs5 j = vs5.j(y, userFull.profile_photo);
            str = gf4.s(null, y);
            vs5Var = j;
        }
        if (vs5Var != null && vs5Var.p == 2) {
            str2 = "g";
        }
        return new gd0(vs5Var2, m2, vs5Var, str3, str2, str, bitmapDrawable, userFull.user, md0VarArr, null);
    }
}
