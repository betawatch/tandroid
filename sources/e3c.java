// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e3c implements mfc {
    public final /* synthetic */ o3c a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ e3c(o3c o3cVar, String str, long j, Boolean bool) {
        this.a = o3cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // mfc
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        r1c r1cVar = (r1c) obj2;
        Integer num = (Integer) obj3;
        o3c o3cVar = this.a;
        ArrayList arrayList2 = o3cVar.N;
        o3cVar.O = 0;
        if (this.b.equals(o3cVar.M)) {
            if (this.c == o3cVar.V) {
                if (Objects.equals(this.d, o3cVar.W)) {
                    arrayList2.addAll(arrayList);
                    o3cVar.Q = r1cVar;
                    o3cVar.R = r1cVar == null || arrayList2.size() >= num.intValue();
                    o3cVar.n();
                }
            }
        }
    }
}
