// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class uv7 {
    public final ArrayList a;
    public final String[] b;
    public final HashSet c = new HashSet();
    public int d;
    public boolean e;

    public uv7(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            HashSet hashSet = this.c;
            String[] strArr = this.b;
            String a = yv7.a((TLRPC.Message) arrayList.get(i), str);
            strArr[i] = a;
            hashSet.add(a);
        }
    }
}
