// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ft3 {
    public final String a;
    public final String[] b;
    public volatile String[] c;
    public volatile String[] d;
    public volatile long e;
    public volatile long f;
    public long g;
    public boolean h;
    public int j;
    public boolean l;
    public boolean m;
    public volatile float n;
    public final Object i = new Object();
    public final ArrayList k = new ArrayList();
    public final ArrayList o = new ArrayList();
    public final HashSet p = new HashSet();

    public ft3(String str, String[] strArr, String[] strArr2, long j) {
        this.a = str;
        this.b = strArr;
        this.c = strArr2;
        this.e = j;
    }

    public final String a(String str) {
        StringBuilder sb = new StringBuilder();
        for (String str2 : str.split(",")) {
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(DictationAsr.M0(this, str2));
        }
        return sb.toString();
    }

    public final String b() {
        return y50.k(new StringBuilder(), this.a, ".tzf");
    }

    public final boolean c(String str) {
        String u = DictationAsr.u(str);
        for (String str2 : this.b) {
            if (str2.equals(u)) {
                return true;
            }
        }
        return false;
    }

    public final String[] d(String str) {
        String[] strArr = this.c;
        String[] strArr2 = this.d;
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArr2 != null ? strArr2 : strArr) {
            if (DictationAsr.u(str2).equals(str)) {
                arrayList.add(str2);
            }
        }
        if (strArr2 != null) {
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            for (String str3 : strArr) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    String str4 = (String) obj;
                    if (str4.equalsIgnoreCase(str3) && !arrayList2.contains(str4)) {
                        arrayList2.add(str4);
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                String L0 = DictationAsr.L0(arrayList);
                if (L0 != null) {
                    arrayList.remove(L0);
                    arrayList.add(0, L0);
                }
            } else {
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    String str5 = (String) obj2;
                    if (!arrayList2.contains(str5)) {
                        arrayList2.add(str5);
                    }
                }
                arrayList = arrayList2;
            }
        }
        String[] strArr3 = DictationAsr.d[0];
        if (DictationAsr.u(strArr3[0]).equals(str)) {
            Collections.sort(arrayList, new i21(strArr3, (byte) 3));
        }
        return (String[]) arrayList.toArray(new String[0]);
    }
}
