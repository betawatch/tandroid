// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b4c implements igc {
    public final /* synthetic */ l4c a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ b4c(l4c l4cVar, String str, long j, Boolean bool) {
        this.a = l4cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // igc
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        o2c o2cVar = (o2c) obj2;
        Integer num = (Integer) obj3;
        l4c l4cVar = this.a;
        ArrayList arrayList2 = l4cVar.N;
        l4cVar.O = 0;
        if (this.b.equals(l4cVar.M)) {
            if (this.c == l4cVar.V) {
                if (Objects.equals(this.d, l4cVar.W)) {
                    arrayList2.addAll(arrayList);
                    l4cVar.Q = o2cVar;
                    l4cVar.R = o2cVar == null || arrayList2.size() >= num.intValue();
                    l4cVar.n();
                }
            }
        }
    }
}
