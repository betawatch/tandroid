// default package

import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fp7 {
    public final ArrayList a;
    public final String[] b;
    public final HashSet c = new HashSet();
    public int d;
    public boolean e;

    public fp7(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            HashSet hashSet = this.c;
            String[] strArr = this.b;
            String a = jp7.a((a9c) arrayList.get(i), str);
            strArr[i] = a;
            hashSet.add(a);
        }
    }
}
