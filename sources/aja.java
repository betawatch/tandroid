// default package

import java.util.Collections;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class aja implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tla b;
    public final /* synthetic */ jxb c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ aja(tla tlaVar, jxb jxbVar, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = tlaVar;
        this.c = jxbVar;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                tla tlaVar = this.b;
                ws7.f(tlaVar.k1.getCurrentAccount()).d(new aja(tlaVar, this.c, this.d, this.e, this.f, (byte) 1));
                break;
            default:
                tla tlaVar2 = this.b;
                kla[] klaVarArr = tlaVar2.i1;
                if (this.c == null) {
                    int i = this.e;
                    kla klaVar = klaVarArr[i];
                    if (this.d == klaVar.p) {
                        wod wodVar = (wod) this.f;
                        klaVar.e.clear();
                        int size = wodVar.positions.size();
                        int i2 = 0;
                        for (int i3 = 0; i3 < size; i3++) {
                            otc otcVar = wodVar.positions.get(i3);
                            int i4 = otcVar.date;
                            if (i4 != 0) {
                                ala alaVar = new ala();
                                alaVar.c = i4;
                                alaVar.d = otcVar.msg_id;
                                alaVar.b = otcVar.offset;
                                alaVar.a = rf6.e0(i4, true);
                                klaVarArr[i].e.add(alaVar);
                            }
                        }
                        Collections.sort(klaVarArr[i].e, new mx9((byte) 11));
                        kla klaVar2 = klaVarArr[i];
                        klaVar2.f[0] = wodVar.count;
                        klaVar2.h = true;
                        if (!klaVar2.e.isEmpty()) {
                            while (true) {
                                wka[] wkaVarArr = tlaVar2.b0;
                                if (i2 < wkaVarArr.length) {
                                    wka wkaVar = wkaVarArr[i2];
                                    if (wkaVar.y == i) {
                                        wkaVar.b = true;
                                        tlaVar2.I1(wkaVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        tlaVar2.n.f();
                        break;
                    }
                }
                break;
        }
    }
}
