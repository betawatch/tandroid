// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class i8c implements skc {
    public final /* synthetic */ s8c a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ i8c(s8c s8cVar, String str, long j, Boolean bool) {
        this.a = s8cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // skc
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        y6c y6cVar = (y6c) obj2;
        Integer num = (Integer) obj3;
        s8c s8cVar = this.a;
        ArrayList arrayList2 = s8cVar.N;
        s8cVar.O = 0;
        if (this.b.equals(s8cVar.M)) {
            if (this.c == s8cVar.V) {
                if (Objects.equals(this.d, s8cVar.W)) {
                    arrayList2.addAll(arrayList);
                    s8cVar.Q = y6cVar;
                    s8cVar.R = y6cVar == null || arrayList2.size() >= num.intValue();
                    s8cVar.n();
                }
            }
        }
    }
}
