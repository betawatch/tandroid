// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oc b;

    public /* synthetic */ nc(oc ocVar, byte b) {
        this.a = b;
        this.b = ocVar;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        oc ocVar = this.b;
        switch (b) {
            case 0:
                agd agdVar = (agd) obj;
                ocVar.c = -1;
                if (agdVar != null) {
                    ocVar.e = true;
                    ocVar.a(agdVar);
                    break;
                }
                break;
            case 1:
                xfd xfdVar = (xfd) obj;
                ArrayList arrayList = (ArrayList) ocVar.g;
                ocVar.b = -1;
                if (!(xfdVar instanceof yfd)) {
                    if (xfdVar instanceof zfd) {
                        ocVar.f = System.currentTimeMillis();
                        break;
                    }
                } else {
                    ocVar.f = System.currentTimeMillis();
                    yfd yfdVar = (yfd) xfdVar;
                    ocVar.d = yfdVar.hash;
                    arrayList.clear();
                    arrayList.addAll(yfdVar.providers);
                    ocVar.i();
                    break;
                }
                break;
            case 2:
                agd agdVar2 = (agd) obj;
                if (agdVar2 == null) {
                    ocVar.h();
                    break;
                } else {
                    ocVar.a(agdVar2);
                    break;
                }
            case 3:
                agd agdVar3 = (agd) obj;
                if (agdVar3 == null) {
                    ocVar.h();
                    break;
                } else {
                    ocVar.a(agdVar3);
                    break;
                }
            case 4:
                agd agdVar4 = (agd) obj;
                if (agdVar4 != null) {
                    ocVar.a(agdVar4);
                    break;
                }
                break;
            default:
                agd agdVar5 = (agd) obj;
                if (agdVar5 == null) {
                    ocVar.h();
                    break;
                } else {
                    ocVar.a(agdVar5);
                    break;
                }
        }
    }
}
