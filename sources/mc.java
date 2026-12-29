// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class mc implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nc b;

    public /* synthetic */ mc(nc ncVar, byte b) {
        this.a = b;
        this.b = ncVar;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        nc ncVar = this.b;
        switch (b) {
            case 0:
                y7d y7dVar = (y7d) obj;
                ncVar.h = -1;
                if (y7dVar != null) {
                    ncVar.e = true;
                    ncVar.a(y7dVar);
                    break;
                }
                break;
            case 1:
                v7d v7dVar = (v7d) obj;
                ArrayList arrayList = ncVar.b;
                ncVar.f = -1;
                if (!(v7dVar instanceof w7d)) {
                    if (v7dVar instanceof x7d) {
                        ncVar.g = System.currentTimeMillis();
                        break;
                    }
                } else {
                    ncVar.g = System.currentTimeMillis();
                    w7d w7dVar = (w7d) v7dVar;
                    ncVar.c = w7dVar.hash;
                    arrayList.clear();
                    arrayList.addAll(w7dVar.providers);
                    ncVar.i();
                    break;
                }
                break;
            case 2:
                y7d y7dVar2 = (y7d) obj;
                if (y7dVar2 == null) {
                    ncVar.h();
                    break;
                } else {
                    ncVar.a(y7dVar2);
                    break;
                }
            case 3:
                y7d y7dVar3 = (y7d) obj;
                if (y7dVar3 == null) {
                    ncVar.h();
                    break;
                } else {
                    ncVar.a(y7dVar3);
                    break;
                }
            case 4:
                y7d y7dVar4 = (y7d) obj;
                if (y7dVar4 != null) {
                    ncVar.a(y7dVar4);
                    break;
                }
                break;
            default:
                y7d y7dVar5 = (y7d) obj;
                if (y7dVar5 == null) {
                    ncVar.h();
                    break;
                } else {
                    ncVar.a(y7dVar5);
                    break;
                }
        }
    }
}
