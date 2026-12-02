// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b6c implements lic {
    public final /* synthetic */ l6c a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ b6c(l6c l6cVar, String str, long j, Boolean bool) {
        this.a = l6cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // lic
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        p4c p4cVar = (p4c) obj2;
        Integer num = (Integer) obj3;
        l6c l6cVar = this.a;
        ArrayList arrayList2 = l6cVar.N;
        l6cVar.O = 0;
        if (this.b.equals(l6cVar.M)) {
            if (this.c == l6cVar.V) {
                if (Objects.equals(this.d, l6cVar.W)) {
                    arrayList2.addAll(arrayList);
                    l6cVar.Q = p4cVar;
                    l6cVar.R = p4cVar == null || arrayList2.size() >= num.intValue();
                    l6cVar.n();
                }
            }
        }
    }
}
