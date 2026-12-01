// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i5c implements qhc {
    public final /* synthetic */ s5c a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ i5c(s5c s5cVar, String str, long j, Boolean bool) {
        this.a = s5cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // qhc
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        w3c w3cVar = (w3c) obj2;
        Integer num = (Integer) obj3;
        s5c s5cVar = this.a;
        ArrayList arrayList2 = s5cVar.N;
        s5cVar.O = 0;
        if (this.b.equals(s5cVar.M)) {
            if (this.c == s5cVar.V) {
                if (Objects.equals(this.d, s5cVar.W)) {
                    arrayList2.addAll(arrayList);
                    s5cVar.Q = w3cVar;
                    s5cVar.R = w3cVar == null || arrayList2.size() >= num.intValue();
                    s5cVar.n();
                }
            }
        }
    }
}
