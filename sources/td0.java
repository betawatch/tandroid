// default package

import android.graphics.drawable.BitmapDrawable;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class td0 {
    public final vo5 a;
    public final vo5 b;
    public final vo5 c;
    public final String d;
    public final String e;
    public final String f;
    public final BitmapDrawable g;
    public final Object h;
    public final yd0[] i;
    public final sd0 j;

    public td0(vo5 vo5Var, vo5 vo5Var2, vo5 vo5Var3, String str, String str2, String str3, BitmapDrawable bitmapDrawable, Object obj, yd0[] yd0VarArr, sd0 sd0Var) {
        this.a = vo5Var;
        this.b = vo5Var2;
        this.c = vo5Var3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = bitmapDrawable;
        this.h = obj;
        this.i = yd0VarArr;
        this.j = sd0Var;
    }

    public static td0 a(jlb jlbVar, nlb nlbVar, yd0... yd0VarArr) {
        vo5 vo5Var;
        String str;
        cob cobVar;
        vo5 m = vo5.m(yhf.w0, 0, jlbVar);
        vo5 m2 = vo5.m(yhf.w0, 1, jlbVar);
        String str2 = null;
        String str3 = (m2 == null || !(m2.k instanceof znc)) ? null : "b";
        BitmapDrawable bitmapDrawable = (jlbVar == null || (cobVar = jlbVar.photo) == null) ? null : cobVar.strippedBitmap;
        TLRPC.Photo photo = nlbVar.chat_photo;
        if (photo == null || photo.video_sizes.isEmpty()) {
            vo5Var = null;
            str = null;
        } else {
            hbd z = sc4.z(1000, nlbVar.chat_photo.video_sizes);
            vo5Var = vo5.i(z, nlbVar.chat_photo);
            str = sc4.t(null, z);
        }
        if (vo5Var != null && vo5Var.p == 2) {
            str2 = "g";
        }
        return new td0(m, m2, vo5Var, str3, str2, str, bitmapDrawable, jlbVar, yd0VarArr, null);
    }

    public static td0 b(w8d w8dVar, int i, yd0... yd0VarArr) {
        u9d u9dVar;
        vo5 m = vo5.m(yhf.w0, 0, w8dVar);
        vo5 m2 = vo5.m(yhf.w0, 1, w8dVar);
        BitmapDrawable bitmapDrawable = null;
        String str = (m2 == null || !(m2.k instanceof znc)) ? null : "b";
        if (w8dVar != null && (u9dVar = w8dVar.photo) != null) {
            bitmapDrawable = u9dVar.strippedBitmap;
        }
        return new td0(m, m2, null, str, null, null, bitmapDrawable, w8dVar, yd0VarArr, new sd0(w8dVar, i, jq7.G0, (byte) 1));
    }

    public static td0 c(w8d w8dVar, x8d x8dVar, yd0... yd0VarArr) {
        vo5 vo5Var;
        String str;
        u9d u9dVar;
        TLRPC.Photo photo;
        vo5 m = vo5.m(yhf.w0, 0, x8dVar.user);
        String str2 = null;
        if (m == null && (photo = x8dVar.profile_photo) != null) {
            m = vo5.h(sc4.y(photo.sizes, 500, false, null, false), x8dVar.profile_photo);
        }
        vo5 vo5Var2 = m;
        vo5 m2 = vo5.m(yhf.w0, 1, x8dVar.user);
        String str3 = (m2 == null || !(m2.k instanceof znc)) ? null : "b";
        BitmapDrawable bitmapDrawable = (w8dVar == null || (u9dVar = w8dVar.photo) == null) ? null : u9dVar.strippedBitmap;
        TLRPC.Photo photo2 = x8dVar.profile_photo;
        if (photo2 == null || photo2.video_sizes.isEmpty()) {
            vo5Var = null;
            str = null;
        } else {
            hbd z = sc4.z(1000, x8dVar.profile_photo.video_sizes);
            vo5 i = vo5.i(z, x8dVar.profile_photo);
            str = sc4.t(null, z);
            vo5Var = i;
        }
        if (vo5Var != null && vo5Var.p == 2) {
            str2 = "g";
        }
        return new td0(vo5Var2, m2, vo5Var, str3, str2, str, bitmapDrawable, x8dVar.user, yd0VarArr, null);
    }
}
