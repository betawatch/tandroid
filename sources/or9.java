// default package

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class or9 {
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
            y98 y98Var = (y98) obj;
            if (parseInt >= y98Var.a && parseInt <= y98Var.b && str.length() <= y98Var.c) {
                if (z) {
                    int i4 = y98Var.d;
                    if (((i4 & 3) == 0 && str3 == null && str2 == null) || ((str3 != null && (i4 & 1) != 0) || (str2 != null && (i4 & 2) != 0))) {
                        return y98Var.a(str, str2, str3);
                    }
                } else if (str3 == null) {
                    if (str2 == null) {
                        return y98Var.a(str, str2, str3);
                    }
                    if (str2 != null && (y98Var.d & 2) != 0) {
                        return y98Var.a(str, str2, str3);
                    }
                } else {
                    if ((y98Var.d & 1) != 0) {
                        return y98Var.a(str, str2, str3);
                    }
                    if (str2 != null) {
                        return y98Var.a(str, str2, str3);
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
                y98 y98Var2 = (y98) obj2;
                if (parseInt >= y98Var2.a && parseInt <= y98Var2.b && str.length() <= y98Var2.c && (str3 == null || (y98Var2.d & 1) != 0)) {
                    return y98Var2.a(str, str2, str3);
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
            y98 y98Var3 = (y98) obj3;
            if (parseInt >= y98Var3.a && parseInt <= y98Var3.b && str.length() <= y98Var3.c && (str2 == null || (y98Var3.d & 2) != 0)) {
                return y98Var3.a(str, str2, str3);
            }
        }
        return null;
    }
}
