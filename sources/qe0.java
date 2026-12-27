// default package

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qe0 {
    public final mz5 a;
    public final mz5 b;
    public final mz5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final we0[] i;
    public final se0 j;

    public qe0(mz5 mz5Var, mz5 mz5Var2, mz5 mz5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, we0[] we0VarArr, se0 se0Var) {
        this.a = mz5Var;
        this.b = mz5Var2;
        this.c = mz5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = we0VarArr;
        this.j = se0Var;
    }

    public static qe0 a(TLRPC.Chat chat, TLRPC.ChatFull chatFull, we0... we0VarArr) {
        mz5 mz5Var;
        String str;
        TLRPC.ChatPhoto chatPhoto;
        mz5 m = mz5.m(aee.w0, 0, chat);
        mz5 m2 = mz5.m(aee.w0, 1, chat);
        String str2 = null;
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (chat == null || (chatPhoto = chat.photo) == null) ? null : chatPhoto.strippedBitmap;
        TLRPC.Photo photo = chatFull.chat_photo;
        if (photo == null || photo.video_sizes.isEmpty()) {
            mz5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize z = gk4.z(1000, chatFull.chat_photo.video_sizes);
            mz5Var = mz5.j(z, chatFull.chat_photo);
            str = gk4.t(null, z);
        }
        if (mz5Var != null && mz5Var.p == 2) {
            str2 = "g";
        }
        return new qe0(m, m2, mz5Var, str3, str2, str, bitmapDrawable, chat, we0VarArr, null);
    }

    public static qe0 b(TLRPC.User user, int i, we0... we0VarArr) {
        TLRPC.UserProfilePhoto userProfilePhoto;
        mz5 m = mz5.m(aee.w0, 0, user);
        mz5 m2 = mz5.m(aee.w0, 1, user);
        BitmapDrawable bitmapDrawable = null;
        String str = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        if (user != null && (userProfilePhoto = user.photo) != null) {
            bitmapDrawable = userProfilePhoto.strippedBitmap;
        }
        return new qe0(m, m2, null, str, null, null, bitmapDrawable, user, we0VarArr, new xe0(i, q28.G0, user));
    }

    public static qe0 c(TLRPC.User user, TLRPC.UserFull userFull, we0... we0VarArr) {
        mz5 mz5Var;
        String str;
        TLRPC.UserProfilePhoto userProfilePhoto;
        TLRPC.Photo photo;
        mz5 m = mz5.m(aee.w0, 0, userFull.user);
        String str2 = null;
        if (m == null && (photo = userFull.profile_photo) != null) {
            m = mz5.i(gk4.y(photo.sizes, 500, false, null, false), userFull.profile_photo);
        }
        mz5 mz5Var2 = m;
        mz5 m2 = mz5.m(aee.w0, 1, userFull.user);
        String str3 = (m2 == null || !(m2.k instanceof TLRPC.TL_photoStrippedSize)) ? null : "b";
        BitmapDrawable bitmapDrawable = (user == null || (userProfilePhoto = user.photo) == null) ? null : userProfilePhoto.strippedBitmap;
        TLRPC.Photo photo2 = userFull.profile_photo;
        if (photo2 == null || photo2.video_sizes.isEmpty()) {
            mz5Var = null;
            str = null;
        } else {
            TLRPC.VideoSize z = gk4.z(1000, userFull.profile_photo.video_sizes);
            mz5 j = mz5.j(z, userFull.profile_photo);
            str = gk4.t(null, z);
            mz5Var = j;
        }
        if (mz5Var != null && mz5Var.p == 2) {
            str2 = "g";
        }
        return new qe0(mz5Var2, m2, mz5Var, str3, str2, str, bitmapDrawable, userFull.user, we0VarArr, null);
    }
}
