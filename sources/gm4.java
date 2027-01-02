// default package

import android.content.SharedPreferences;
import android.graphics.Point;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gm4 {
    public static gm4 b;
    public static gm4 c;
    public final SharedPreferences a;

    public gm4(String str, int i, int i2) {
        this.a = a.b.getSharedPreferences(b50.h(i, i2, str, "_"), 0);
    }

    public static gm4 c(boolean z) {
        if (z) {
            gm4 gm4Var = c;
            if (gm4Var != null) {
                return gm4Var;
            }
            Point point = pm.q;
            gm4 gm4Var2 = new gm4("pip_round_", point.x, point.y);
            c = gm4Var2;
            return gm4Var2;
        }
        gm4 gm4Var3 = b;
        if (gm4Var3 != null) {
            return gm4Var3;
        }
        Point point2 = pm.q;
        gm4 gm4Var4 = new gm4("pip_floating_", point2.x, point2.y);
        b = gm4Var4;
        return gm4Var4;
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

    public gm4(int i) {
        this.a = rd7.w1(i).d4;
    }
}
