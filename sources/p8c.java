// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p8c implements blc {
    public final /* synthetic */ z8c a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ p8c(z8c z8cVar, String str, long j, Boolean bool) {
        this.a = z8cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // blc
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        e7c e7cVar = (e7c) obj2;
        Integer num = (Integer) obj3;
        z8c z8cVar = this.a;
        ArrayList arrayList2 = z8cVar.N;
        z8cVar.O = 0;
        if (this.b.equals(z8cVar.M)) {
            if (this.c == z8cVar.V) {
                if (Objects.equals(this.d, z8cVar.W)) {
                    arrayList2.addAll(arrayList);
                    z8cVar.Q = e7cVar;
                    z8cVar.R = e7cVar == null || arrayList2.size() >= num.intValue();
                    z8cVar.n();
                }
            }
        }
    }
}
