// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f28 {
    public final ArrayList a;
    public final String[] b;
    public final HashSet c = new HashSet();
    public int d;
    public boolean e;

    public f28(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            HashSet hashSet = this.c;
            String[] strArr = this.b;
            String a = j28.a((TLRPC.Message) arrayList.get(i), str);
            strArr[i] = a;
            hashSet.add(a);
        }
    }
}
