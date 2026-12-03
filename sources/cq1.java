// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class cq1 {
    public static int A(int i, int i2, Drawable drawable) {
        return i2 - (drawable.getIntrinsicWidth() / i);
    }

    public static boolean a(t87 t87Var) {
        return t87Var != null && t87.B0(t87Var.k) == 1271266957;
    }

    public static ot2 b() {
        return new ot2();
    }

    public static rt2 c() {
        rt2 rt2Var = new rt2();
        rt2Var.e = -1.7976931348623157E308d;
        rt2Var.f = Double.MAX_VALUE;
        return rt2Var;
    }

    public static ut2 d() {
        return new ut2();
    }

    public static float e(float f, float f2, float f3) {
        return (ol.O(f) * f2) + f3;
    }

    public static float f(float f, float f2, float f3, float f4) {
        return Math.max(f4, (f - f2) / f3);
    }

    public static float g(float f, float f2, float f3, float f4, float f5) {
        return (((f * f2) + f3) * f4) + f5;
    }

    public static int h(int i, int i2, int i3, int i4) {
        return ((i - i2) * i3) + i4;
    }

    public static int i(int i, int i2, Drawable drawable) {
        return (drawable.getIntrinsicHeight() / i) + i2;
    }

    public static ova j(float f, float f2, float f3) {
        ova ovaVar = new ova(f);
        ovaVar.b(f2);
        ovaVar.a(f3);
        return ovaVar;
    }

    public static SharedPreferences k(StringBuilder sb, int i, Context context, int i2) {
        sb.append(i);
        return context.getSharedPreferences(sb.toString(), i2);
    }

    public static Integer l(int i, ArrayList arrayList, int i2, ArrayList arrayList2, int i3) {
        arrayList.add(pf6.M0(i, null));
        arrayList2.add(Integer.valueOf(i2));
        return Integer.valueOf(i3);
    }

    public static Object m(int i, List list) {
        return list.get(list.size() - i);
    }

    public static String n(int i, String str) {
        return i + str;
    }

    public static void o(int i, String str, ArrayList arrayList) {
        arrayList.add(cec.v(pf6.M0(i, str)));
    }

    public static void p(int i, ArrayList arrayList, ArrayList arrayList2, Integer num) {
        arrayList.add(pf6.M0(i, null));
        arrayList2.add(num);
    }

    public static void q(int i, HashMap hashMap, String str, int i2, String str2) {
        hashMap.put(str, Integer.valueOf(i));
        hashMap.put(str2, Integer.valueOf(i2));
    }

    public static void r(d5d d5dVar) {
        kh9.a().getClass();
        kh9.b(d5dVar);
    }

    public static void s(String str, String str2, String str3) {
        bmd.f(str3, str + str2);
    }

    public static boolean t(String str) {
        return new File(str).exists();
    }

    public static /* synthetic */ boolean u(TLRPC.TL_game tL_game) {
        return tL_game != null;
    }

    public static float v(float f, float f2, float f3, float f4) {
        return f4 - ((f * f2) * f3);
    }

    public static int w(int i, int i2, Drawable drawable) {
        return (drawable.getIntrinsicWidth() / i) + i2;
    }

    public static float x(float f, float f2, float f3, float f4) {
        return Math.max(f4, f3 - (f / f2));
    }

    public static int y(int i, int i2, Drawable drawable) {
        return i2 - (drawable.getIntrinsicHeight() / i);
    }

    public static float z(float f, float f2, float f3, float f4) {
        return ((f - f2) / f3) + f4;
    }
}
