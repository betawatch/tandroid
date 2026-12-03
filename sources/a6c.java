// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a6c implements kic {
    public final /* synthetic */ k6c a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ a6c(k6c k6cVar, String str, long j, Boolean bool) {
        this.a = k6cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // kic
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        o4c o4cVar = (o4c) obj2;
        Integer num = (Integer) obj3;
        k6c k6cVar = this.a;
        ArrayList arrayList2 = k6cVar.N;
        k6cVar.O = 0;
        if (this.b.equals(k6cVar.M)) {
            if (this.c == k6cVar.V) {
                if (Objects.equals(this.d, k6cVar.W)) {
                    arrayList2.addAll(arrayList);
                    k6cVar.Q = o4cVar;
                    k6cVar.R = o4cVar == null || arrayList2.size() >= num.intValue();
                    k6cVar.n();
                }
            }
        }
    }
}
