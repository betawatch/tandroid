// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class r6f implements tjf {
    public final /* synthetic */ b7f a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ r6f(b7f b7fVar, String str, long j, Boolean bool) {
        this.a = b7fVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // tjf
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        q5f q5fVar = (q5f) obj2;
        b7f b7fVar = this.a;
        ArrayList arrayList2 = b7fVar.Q;
        b7fVar.R = 0;
        if (this.b.equals(b7fVar.P)) {
            if (this.c == b7fVar.b0) {
                if (Objects.equals(this.d, b7fVar.c0)) {
                    int size = arrayList.size();
                    boolean z = false;
                    int i = 0;
                    while (i < size) {
                        Object obj4 = arrayList.get(i);
                        i++;
                        fyb fybVar = (fyb) obj4;
                        int size2 = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= size2) {
                                arrayList2.add(fybVar);
                                z = true;
                                break;
                            } else {
                                Object obj5 = arrayList2.get(i2);
                                i2++;
                                if (((fyb) obj5).id == fybVar.id) {
                                    break;
                                }
                            }
                        }
                    }
                    b7fVar.T = q5fVar;
                    b7fVar.U = q5fVar == null || !z;
                    b7fVar.n();
                }
            }
        }
    }
}
