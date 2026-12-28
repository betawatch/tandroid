// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mc implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nc b;

    public /* synthetic */ mc(nc ncVar, byte b) {
        this.a = b;
        this.b = ncVar;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        nc ncVar = this.b;
        switch (b) {
            case 0:
                e5d e5dVar = (e5d) obj;
                ncVar.h = -1;
                if (e5dVar != null) {
                    ncVar.e = true;
                    ncVar.a(e5dVar);
                    break;
                }
                break;
            case 1:
                b5d b5dVar = (b5d) obj;
                ArrayList arrayList = ncVar.b;
                ncVar.f = -1;
                if (!(b5dVar instanceof c5d)) {
                    if (b5dVar instanceof d5d) {
                        ncVar.g = System.currentTimeMillis();
                        break;
                    }
                } else {
                    ncVar.g = System.currentTimeMillis();
                    c5d c5dVar = (c5d) b5dVar;
                    ncVar.c = c5dVar.hash;
                    arrayList.clear();
                    arrayList.addAll(c5dVar.providers);
                    ncVar.i();
                    break;
                }
                break;
            case 2:
                e5d e5dVar2 = (e5d) obj;
                if (e5dVar2 == null) {
                    ncVar.h();
                    break;
                } else {
                    ncVar.a(e5dVar2);
                    break;
                }
            case 3:
                e5d e5dVar3 = (e5d) obj;
                if (e5dVar3 == null) {
                    ncVar.h();
                    break;
                } else {
                    ncVar.a(e5dVar3);
                    break;
                }
            case 4:
                e5d e5dVar4 = (e5d) obj;
                if (e5dVar4 != null) {
                    ncVar.a(e5dVar4);
                    break;
                }
                break;
            default:
                e5d e5dVar5 = (e5d) obj;
                if (e5dVar5 == null) {
                    ncVar.h();
                    break;
                } else {
                    ncVar.a(e5dVar5);
                    break;
                }
        }
    }
}
