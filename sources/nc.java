// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oc b;

    public /* synthetic */ nc(oc ocVar, byte b) {
        this.a = b;
        this.b = ocVar;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        oc ocVar = this.b;
        switch (b) {
            case 0:
                dgd dgdVar = (dgd) obj;
                ocVar.c = -1;
                if (dgdVar != null) {
                    ocVar.e = true;
                    ocVar.a(dgdVar);
                    break;
                }
                break;
            case 1:
                agd agdVar = (agd) obj;
                ArrayList arrayList = (ArrayList) ocVar.g;
                ocVar.b = -1;
                if (!(agdVar instanceof bgd)) {
                    if (agdVar instanceof cgd) {
                        ocVar.f = System.currentTimeMillis();
                        break;
                    }
                } else {
                    ocVar.f = System.currentTimeMillis();
                    bgd bgdVar = (bgd) agdVar;
                    ocVar.d = bgdVar.hash;
                    arrayList.clear();
                    arrayList.addAll(bgdVar.providers);
                    ocVar.i();
                    break;
                }
                break;
            case 2:
                dgd dgdVar2 = (dgd) obj;
                if (dgdVar2 == null) {
                    ocVar.h();
                    break;
                } else {
                    ocVar.a(dgdVar2);
                    break;
                }
            case 3:
                dgd dgdVar3 = (dgd) obj;
                if (dgdVar3 == null) {
                    ocVar.h();
                    break;
                } else {
                    ocVar.a(dgdVar3);
                    break;
                }
            case 4:
                dgd dgdVar4 = (dgd) obj;
                if (dgdVar4 != null) {
                    ocVar.a(dgdVar4);
                    break;
                }
                break;
            default:
                dgd dgdVar5 = (dgd) obj;
                if (dgdVar5 == null) {
                    ocVar.h();
                    break;
                } else {
                    ocVar.a(dgdVar5);
                    break;
                }
        }
    }
}
