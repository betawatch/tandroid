// default package

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class axa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t0b b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ axa(t0b t0bVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = t0bVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                t0b t0bVar = this.b;
                q28.f(t0bVar.k1.getCurrentAccount()).d(new axa(t0bVar, this.c, this.d, this.e, this.f, (byte) 1));
                break;
            default:
                t0b t0bVar2 = this.b;
                i0b[] i0bVarArr = t0bVar2.i1;
                if (this.c == null) {
                    int i = this.e;
                    i0b i0bVar = i0bVarArr[i];
                    if (this.d == i0bVar.p) {
                        amc amcVar = (amc) this.f;
                        i0bVar.e.clear();
                        int size = amcVar.positions.size();
                        int i2 = 0;
                        for (int i3 = 0; i3 < size; i3++) {
                            l6c l6cVar = amcVar.positions.get(i3);
                            int i4 = l6cVar.date;
                            if (i4 != 0) {
                                tza tzaVar = new tza();
                                tzaVar.c = i4;
                                tzaVar.d = l6cVar.msg_id;
                                tzaVar.b = l6cVar.offset;
                                tzaVar.a = oo6.e0(i4, true);
                                i0bVarArr[i].e.add(tzaVar);
                            }
                        }
                        Collections.sort(i0bVarArr[i].e, new sea((byte) 7));
                        i0b i0bVar2 = i0bVarArr[i];
                        i0bVar2.f[0] = amcVar.count;
                        i0bVar2.h = true;
                        if (!i0bVar2.e.isEmpty()) {
                            while (true) {
                                pza[] pzaVarArr = t0bVar2.b0;
                                if (i2 < pzaVarArr.length) {
                                    pza pzaVar = pzaVarArr[i2];
                                    if (pzaVar.y == i) {
                                        pzaVar.b = true;
                                        t0bVar2.H1(pzaVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        t0bVar2.n.f();
                        break;
                    }
                }
                break;
        }
    }
}
