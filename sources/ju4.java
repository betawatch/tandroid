// default package

import android.content.SharedPreferences;
import android.graphics.Point;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ju4 {
    public static ju4 b;
    public static ju4 c;
    public final SharedPreferences a;

    public ju4(String str, int i, int i2) {
        this.a = a.b.getSharedPreferences(w50.h(i, i2, str, "_"), 0);
    }

    public static ju4 c(boolean z) {
        if (z) {
            ju4 ju4Var = c;
            if (ju4Var != null) {
                return ju4Var;
            }
            Point point = an.q;
            ju4 ju4Var2 = new ju4("pip_round_", point.x, point.y);
            c = ju4Var2;
            return ju4Var2;
        }
        ju4 ju4Var3 = b;
        if (ju4Var3 != null) {
            return ju4Var3;
        }
        Point point2 = an.q;
        ju4 ju4Var4 = new ju4("pip_floating_", point2.x, point2.y);
        b = ju4Var4;
        return ju4Var4;
    }

    public final void a(long j) {
        HashMap b2 = b();
        Integer num = (Integer) b2.get(Long.valueOf(j));
        b2.put(Long.valueOf(j), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
        f(b2);
    }

    public final HashMap b() {
        HashMap hashMap = new HashMap();
        String string = this.a.getString("market_search_collections", "");
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split(",")) {
                int indexOf = str.indexOf(58);
                if (indexOf > 0) {
                    try {
                        hashMap.put(Long.valueOf(Long.parseLong(str.substring(0, indexOf))), Integer.valueOf(Integer.parseInt(str.substring(indexOf + 1))));
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        return hashMap;
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        String string = this.a.getString("market_search_recent", "");
        if (!TextUtils.isEmpty(string)) {
            for (String str : string.split("\n")) {
                if (!TextUtils.isEmpty(str)) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public final void e(String str) {
        ArrayList d = d();
        boolean z = false;
        for (int size = d.size() - 1; size >= 0; size--) {
            if (((String) d.get(size)).equalsIgnoreCase(str)) {
                d.remove(size);
                z = true;
            }
        }
        if (z) {
            this.a.edit().putString("market_search_recent", TextUtils.join("\n", d)).apply();
        }
    }

    public final void f(HashMap hashMap) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(entry.getKey());
            sb.append(':');
            sb.append(entry.getValue());
        }
        this.a.edit().putString("market_search_collections", sb.toString()).apply();
    }

    public ju4(int i) {
        this.a = kq7.w1(i).d4;
    }
}
