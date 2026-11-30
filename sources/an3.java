// default package

import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class an3 {
    public final String a;
    public final String[] b;
    public volatile String[] c;
    public volatile String[] d;
    public volatile long e;
    public volatile long f;
    public int g;
    public boolean i;
    public boolean j;
    public volatile float k;
    public final ArrayList h = new ArrayList();
    public final ArrayList l = new ArrayList();

    public an3(String str, String[] strArr, String[] strArr2, long j) {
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
            sb.append(DictationAsr.j0(this, str2));
        }
        return sb.toString();
    }

    public final String b() {
        return b00.k(new StringBuilder(), this.a, ".tzf");
    }

    public final boolean c(String str) {
        for (String str2 : this.b) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public final String[] d(String str) {
        String[] strArr = this.d != null ? this.d : this.c;
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArr) {
            if (DictationAsr.n(str2).equals(str)) {
                arrayList.add(str2);
            }
        }
        String i0 = DictationAsr.i0(arrayList);
        if (i0 != null) {
            arrayList.remove(i0);
            arrayList.add(0, i0);
        }
        return (String[]) arrayList.toArray(new String[0]);
    }
}
