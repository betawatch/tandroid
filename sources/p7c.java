// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p7c implements akc {
    public final /* synthetic */ z7c a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ p7c(z7c z7cVar, String str, long j, Boolean bool) {
        this.a = z7cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // akc
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        d6c d6cVar = (d6c) obj2;
        Integer num = (Integer) obj3;
        z7c z7cVar = this.a;
        ArrayList arrayList2 = z7cVar.N;
        z7cVar.O = 0;
        if (this.b.equals(z7cVar.M)) {
            if (this.c == z7cVar.V) {
                if (Objects.equals(this.d, z7cVar.W)) {
                    arrayList2.addAll(arrayList);
                    z7cVar.Q = d6cVar;
                    z7cVar.R = d6cVar == null || arrayList2.size() >= num.intValue();
                    z7cVar.n();
                }
            }
        }
    }
}
