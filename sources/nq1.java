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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class nq1 {
    public static int A(int i, int i2, Drawable drawable) {
        return i2 - (drawable.getIntrinsicWidth() / i);
    }

    public static boolean a(pa7 pa7Var) {
        return pa7Var != null && pa7.B0(pa7Var.k) == 1271266957;
    }

    public static yt2 b() {
        return new yt2();
    }

    public static bu2 c() {
        bu2 bu2Var = new bu2();
        bu2Var.e = -1.7976931348623157E308d;
        bu2Var.f = Double.MAX_VALUE;
        return bu2Var;
    }

    public static eu2 d() {
        return new eu2();
    }

    public static gu2 e() {
        gu2 gu2Var = new gu2();
        gu2Var.f = TLObject.FLAG_31;
        gu2Var.g = ConnectionsManager.DEFAULT_DATACENTER_ID;
        return gu2Var;
    }

    public static ju2 f() {
        ju2 ju2Var = new ju2();
        ju2Var.e = Long.MIN_VALUE;
        ju2Var.f = Long.MAX_VALUE;
        return ju2Var;
    }

    public static float g(float f, float f2, float f3) {
        return (bm.O(f) * f2) + f3;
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

    public static gya l(float f, float f2, float f3) {
        gya gyaVar = new gya(f);
        gyaVar.b(f2);
        gyaVar.a(f3);
        return gyaVar;
    }

    public static SharedPreferences m(StringBuilder sb, int i, Context context, int i2) {
        sb.append(i);
        return context.getSharedPreferences(sb.toString(), i2);
    }

    public static Integer n(int i, ArrayList arrayList, int i2, ArrayList arrayList2, int i3) {
        arrayList.add(kh6.M0(i, null));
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
        arrayList.add(kh6.M0(i, null));
        arrayList2.add(num);
    }

    public static void r(int i, HashMap hashMap, String str, int i2, String str2) {
        hashMap.put(str, Integer.valueOf(i));
        hashMap.put(str2, Integer.valueOf(i2));
    }

    public static void s(uga ugaVar) {
        gk9.a().getClass();
        gk9.b(ugaVar);
    }

    public static void t(String str, String str2, String str3) {
        ood.f(str3, str + str2);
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
