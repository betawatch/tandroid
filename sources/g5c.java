// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g5c implements nhc {
    public final /* synthetic */ q5c a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ g5c(q5c q5cVar, String str, long j, Boolean bool) {
        this.a = q5cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // nhc
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        u3c u3cVar = (u3c) obj2;
        Integer num = (Integer) obj3;
        q5c q5cVar = this.a;
        ArrayList arrayList2 = q5cVar.N;
        q5cVar.O = 0;
        if (this.b.equals(q5cVar.M)) {
            if (this.c == q5cVar.V) {
                if (Objects.equals(this.d, q5cVar.W)) {
                    arrayList2.addAll(arrayList);
                    q5cVar.Q = u3cVar;
                    q5cVar.R = u3cVar == null || arrayList2.size() >= num.intValue();
                    q5cVar.n();
                }
            }
        }
    }
}
