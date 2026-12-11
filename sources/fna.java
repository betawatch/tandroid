// default package

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ era b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ fna(era eraVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = eraVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                era eraVar = this.b;
                ru7.f(eraVar.y1.getCurrentAccount()).d(new fna(eraVar, this.c, this.d, this.e, this.f, (byte) 1));
                break;
            default:
                era eraVar2 = this.b;
                tqa[] tqaVarArr = eraVar2.w1;
                if (this.c == null) {
                    int i = this.e;
                    tqa tqaVar = tqaVarArr[i];
                    if (this.d == tqaVar.p) {
                        TLRPC.TL_messages_searchResultsPositions tL_messages_searchResultsPositions = (TLRPC.TL_messages_searchResultsPositions) this.f;
                        tqaVar.e.clear();
                        int size = tL_messages_searchResultsPositions.positions.size();
                        int i2 = 0;
                        for (int i3 = 0; i3 < size; i3++) {
                            TLRPC.TL_searchResultPosition tL_searchResultPosition = tL_messages_searchResultsPositions.positions.get(i3);
                            int i4 = tL_searchResultPosition.date;
                            if (i4 != 0) {
                                eqa eqaVar = new eqa();
                                eqaVar.c = i4;
                                eqaVar.d = tL_searchResultPosition.msg_id;
                                eqaVar.b = tL_searchResultPosition.offset;
                                eqaVar.a = jh6.e0(i4, true);
                                tqaVarArr[i].e.add(eqaVar);
                            }
                        }
                        Collections.sort(tqaVarArr[i].e, new ama((byte) 2));
                        tqa tqaVar2 = tqaVarArr[i];
                        tqaVar2.f[0] = tL_messages_searchResultsPositions.count;
                        tqaVar2.h = true;
                        if (!tqaVar2.e.isEmpty()) {
                            while (true) {
                                ypa[] ypaVarArr = eraVar2.n0;
                                if (i2 < ypaVarArr.length) {
                                    ypa ypaVar = ypaVarArr[i2];
                                    if (ypaVar.F == i) {
                                        ypaVar.b = true;
                                        eraVar2.I1(ypaVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        eraVar2.K.f();
                        break;
                    }
                }
                break;
        }
    }
}
