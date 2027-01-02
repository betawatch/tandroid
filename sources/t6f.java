// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t6f implements sjf {
    public final /* synthetic */ d7f a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ t6f(d7f d7fVar, String str, long j, Boolean bool) {
        this.a = d7fVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // sjf
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        s5f s5fVar = (s5f) obj2;
        d7f d7fVar = this.a;
        ArrayList arrayList2 = d7fVar.Q;
        d7fVar.R = 0;
        if (this.b.equals(d7fVar.P)) {
            if (this.c == d7fVar.b0) {
                if (Objects.equals(this.d, d7fVar.c0)) {
                    int size = arrayList.size();
                    boolean z = false;
                    int i = 0;
                    while (i < size) {
                        Object obj4 = arrayList.get(i);
                        i++;
                        xvb xvbVar = (xvb) obj4;
                        int size2 = arrayList2.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 >= size2) {
                                arrayList2.add(xvbVar);
                                z = true;
                                break;
                            } else {
                                Object obj5 = arrayList2.get(i2);
                                i2++;
                                if (((xvb) obj5).id == xvbVar.id) {
                                    break;
                                }
                            }
                        }
                    }
                    d7fVar.T = s5fVar;
                    d7fVar.U = s5fVar == null || !z;
                    d7fVar.n();
                }
            }
        }
    }
}
