// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class dq1 {
    public static int A(int i, int i2, Drawable drawable) {
        return i2 - (drawable.getIntrinsicWidth() / i);
    }

    public static boolean a(u87 u87Var) {
        return u87Var != null && u87.B0(u87Var.k) == 1271266957;
    }

    public static pt2 b() {
        return new pt2();
    }

    public static st2 c() {
        st2 st2Var = new st2();
        st2Var.e = -1.7976931348623157E308d;
        st2Var.f = Double.MAX_VALUE;
        return st2Var;
    }

    public static vt2 d() {
        return new vt2();
    }

    public static xt2 e() {
        xt2 xt2Var = new xt2();
        xt2Var.f = TLObject.FLAG_31;
        xt2Var.g = ConnectionsManager.DEFAULT_DATACENTER_ID;
        return xt2Var;
    }

    public static float f(float f, float f2, float f3) {
        return (pl.O(f) * f2) + f3;
    }

    public static float g(float f, float f2, float f3, float f4) {
        return Math.max(f4, (f - f2) / f3);
    }

    public static float h(float f, float f2, float f3, float f4, float f5) {
        return (((f * f2) + f3) * f4) + f5;
    }

    public static int i(int i, int i2, int i3, int i4) {
        return ((i - i2) * i3) + i4;
    }

    public static int j(int i, int i2, Drawable drawable) {
        return (drawable.getIntrinsicHeight() / i) + i2;
    }

    public static ova k(float f, float f2, float f3) {
        ova ovaVar = new ova(f);
        ovaVar.b(f2);
        ovaVar.a(f3);
        return ovaVar;
    }

    public static SharedPreferences l(StringBuilder sb, int i, Context context, int i2) {
        sb.append(i);
        return context.getSharedPreferences(sb.toString(), i2);
    }

    public static Integer m(int i, ArrayList arrayList, int i2, ArrayList arrayList2, int i3) {
        arrayList.add(qf6.M0(i, null));
        arrayList2.add(Integer.valueOf(i2));
        return Integer.valueOf(i3);
    }

    public static Object n(int i, List list) {
        return list.get(list.size() - i);
    }

    public static String o(int i, String str) {
        return i + str;
    }

    public static void p(int i, ArrayList arrayList, ArrayList arrayList2, Integer num) {
        arrayList.add(qf6.M0(i, null));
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
        amd.f(str3, str + str2);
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
