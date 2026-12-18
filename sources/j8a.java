// default package

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class j8a {
    public static final Pattern c = Pattern.compile("[0-9]+");
    public int a;
    public ArrayList b;

    public final String a(String str, String str2, String str3, boolean z) {
        int length = str.length();
        int i = this.a;
        if (length < i) {
            return null;
        }
        int i2 = 0;
        Matcher matcher = c.matcher(str.substring(0, i));
        int parseInt = matcher.find() ? Integer.parseInt(matcher.group(0)) : 0;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            pm8 pm8Var = (pm8) obj;
            if (parseInt >= pm8Var.a && parseInt <= pm8Var.b && str.length() <= pm8Var.c) {
                if (z) {
                    int i4 = pm8Var.d;
                    if (((i4 & 3) == 0 && str3 == null && str2 == null) || ((str3 != null && (i4 & 1) != 0) || (str2 != null && (i4 & 2) != 0))) {
                        return pm8Var.a(str, str2, str3);
                    }
                } else if (str3 == null) {
                    if (str2 == null) {
                        return pm8Var.a(str, str2, str3);
                    }
                    if (str2 != null && (pm8Var.d & 2) != 0) {
                        return pm8Var.a(str, str2, str3);
                    }
                } else {
                    if ((pm8Var.d & 1) != 0) {
                        return pm8Var.a(str, str2, str3);
                    }
                    if (str2 != null) {
                        return pm8Var.a(str, str2, str3);
                    }
                    continue;
                }
            }
        }
        if (z) {
            return null;
        }
        if (str2 != null) {
            ArrayList arrayList2 = this.b;
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                pm8 pm8Var2 = (pm8) obj2;
                if (parseInt >= pm8Var2.a && parseInt <= pm8Var2.b && str.length() <= pm8Var2.c && (str3 == null || (pm8Var2.d & 1) != 0)) {
                    return pm8Var2.a(str, str2, str3);
                }
            }
            return null;
        }
        if (str3 == null) {
            return null;
        }
        ArrayList arrayList3 = this.b;
        int size3 = arrayList3.size();
        while (i2 < size3) {
            Object obj3 = arrayList3.get(i2);
            i2++;
            pm8 pm8Var3 = (pm8) obj3;
            if (parseInt >= pm8Var3.a && parseInt <= pm8Var3.b && str.length() <= pm8Var3.c && (str2 == null || (pm8Var3.d & 2) != 0)) {
                return pm8Var3.a(str, str2, str3);
            }
        }
        return null;
    }
}
