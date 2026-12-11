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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class kq1 {
    public static int A(int i, int i2, Drawable drawable) {
        return i2 - (drawable.getIntrinsicWidth() / i);
    }

    public static boolean a(ca7 ca7Var) {
        return ca7Var != null && ca7.B0(ca7Var.k) == 1271266957;
    }

    public static xt2 b() {
        return new xt2();
    }

    public static au2 c() {
        au2 au2Var = new au2();
        au2Var.e = -1.7976931348623157E308d;
        au2Var.f = Double.MAX_VALUE;
        return au2Var;
    }

    public static du2 d() {
        return new du2();
    }

    public static fu2 e() {
        fu2 fu2Var = new fu2();
        fu2Var.f = TLObject.FLAG_31;
        fu2Var.g = ConnectionsManager.DEFAULT_DATACENTER_ID;
        return fu2Var;
    }

    public static iu2 f() {
        iu2 iu2Var = new iu2();
        iu2Var.e = Long.MIN_VALUE;
        iu2Var.f = Long.MAX_VALUE;
        return iu2Var;
    }

    public static float g(float f, float f2, float f3) {
        return (am.O(f) * f2) + f3;
    }

    public static float h(float f, float f2, float f3, float f4) {
        return f4 - ((f * f2) * f3);
    }

    public static float i(float f, float f2, float f3, float f4, float f5) {
        return (((f * f2) + f3) * f4) + f5;
    }

    public static int j(int i, int i2, int i3, int i4) {
        return ((i - i2) * i3) + i4;
    }

    public static int k(int i, int i2, Drawable drawable) {
        return (drawable.getIntrinsicHeight() / i) + i2;
    }

    public static aya l(float f, float f2, float f3) {
        aya ayaVar = new aya(f);
        ayaVar.b(f2);
        ayaVar.a(f3);
        return ayaVar;
    }

    public static SharedPreferences m(StringBuilder sb, int i, Context context, int i2) {
        sb.append(i);
        return context.getSharedPreferences(sb.toString(), i2);
    }

    public static Integer n(int i, ArrayList arrayList, int i2, ArrayList arrayList2, int i3) {
        arrayList.add(jh6.M0(i, null));
        arrayList2.add(Integer.valueOf(i2));
        return Integer.valueOf(i3);
    }

    public static Object o(int i, List list) {
        return list.get(list.size() - i);
    }

    public static String p(int i, String str) {
        return i + str;
    }

    public static void q(int i, ArrayList arrayList, ArrayList arrayList2, Integer num) {
        arrayList.add(jh6.M0(i, null));
        arrayList2.add(num);
    }

    public static void r(int i, HashMap hashMap, String str, int i2, String str2) {
        hashMap.put(str, Integer.valueOf(i));
        hashMap.put(str2, Integer.valueOf(i2));
    }

    public static void s(mga mgaVar) {
        xj9.a().getClass();
        xj9.b(mgaVar);
    }

    public static void t(String str, String str2, String str3) {
        hod.f(str3, str + str2);
    }

    public static boolean u(String str) {
        return new File(str).exists();
    }

    public static /* synthetic */ boolean v(TLRPC.TL_game tL_game) {
        return tL_game != null;
    }

    public static float w(float f, float f2, float f3, float f4) {
        return Math.max(f4, f3 - (f / f2));
    }

    public static int x(int i, int i2, Drawable drawable) {
        return (drawable.getIntrinsicWidth() / i) + i2;
    }

    public static float y(float f, float f2, float f3, float f4) {
        return ((f - f2) / f3) + f4;
    }

    public static int z(int i, int i2, Drawable drawable) {
        return i2 - (drawable.getIntrinsicHeight() / i);
    }
}
