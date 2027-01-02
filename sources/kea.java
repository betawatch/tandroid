// default package

import java.util.Collections;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yga b;
    public final /* synthetic */ bvb c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ kea(yga ygaVar, bvb bvbVar, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = ygaVar;
        this.c = bvbVar;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yga ygaVar = this.b;
                jq7.f(ygaVar.k1.getCurrentAccount()).d(new kea(ygaVar, this.c, this.d, this.e, this.f, (byte) 1));
                break;
            default:
                yga ygaVar2 = this.b;
                pga[] pgaVarArr = ygaVar2.i1;
                if (this.c == null) {
                    int i = this.e;
                    pga pgaVar = pgaVarArr[i];
                    if (this.d == pgaVar.p) {
                        bpd bpdVar = (bpd) this.f;
                        pgaVar.e.clear();
                        int size = bpdVar.positions.size();
                        int i2 = 0;
                        for (int i3 = 0; i3 < size; i3++) {
                            gtc gtcVar = bpdVar.positions.get(i3);
                            int i4 = gtcVar.date;
                            if (i4 != 0) {
                                iga igaVar = new iga();
                                igaVar.c = i4;
                                igaVar.d = gtcVar.msg_id;
                                igaVar.b = gtcVar.offset;
                                igaVar.a = md6.e0(i4, true);
                                pgaVarArr[i].e.add(igaVar);
                            }
                        }
                        Collections.sort(pgaVarArr[i].e, new et9((byte) 11));
                        pga pgaVar2 = pgaVarArr[i];
                        pgaVar2.f[0] = bpdVar.count;
                        pgaVar2.h = true;
                        if (!pgaVar2.e.isEmpty()) {
                            while (true) {
                                ega[] egaVarArr = ygaVar2.b0;
                                if (i2 < egaVarArr.length) {
                                    ega egaVar = egaVarArr[i2];
                                    if (egaVar.y == i) {
                                        egaVar.b = true;
                                        ygaVar2.I1(egaVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        ygaVar2.n.f();
                        break;
                    }
                }
                break;
        }
    }
}
