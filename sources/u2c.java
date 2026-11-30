// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u2c implements bfc {
    public final /* synthetic */ e3c a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ u2c(e3c e3cVar, String str, long j, Boolean bool) {
        this.a = e3cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // bfc
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        g1c g1cVar = (g1c) obj2;
        Integer num = (Integer) obj3;
        e3c e3cVar = this.a;
        ArrayList arrayList2 = e3cVar.N;
        e3cVar.O = 0;
        if (this.b.equals(e3cVar.M)) {
            if (this.c == e3cVar.V) {
                if (Objects.equals(this.d, e3cVar.W)) {
                    arrayList2.addAll(arrayList);
                    e3cVar.Q = g1cVar;
                    e3cVar.R = g1cVar == null || arrayList2.size() >= num.intValue();
                    e3cVar.n();
                }
            }
        }
    }
}
