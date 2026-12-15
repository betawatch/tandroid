// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ru7 {
    public final ArrayList a;
    public final String[] b;
    public final HashSet c = new HashSet();
    public int d;
    public boolean e;

    public ru7(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            HashSet hashSet = this.c;
            String[] strArr = this.b;
            String a = vu7.a((TLRPC.Message) arrayList.get(i), str);
            strArr[i] = a;
            hashSet.add(a);
        }
    }
}
