// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bw7 {
    public final ArrayList a;
    public final String[] b;
    public final HashSet c = new HashSet();
    public int d;
    public boolean e;

    public bw7(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            HashSet hashSet = this.c;
            String[] strArr = this.b;
            String a = fw7.a((TLRPC.Message) arrayList.get(i), str);
            strArr[i] = a;
            hashSet.add(a);
        }
    }
}
