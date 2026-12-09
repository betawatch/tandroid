// default package

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kra b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ mna(kra kraVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = kraVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                kra kraVar = this.b;
                dv7.f(kraVar.y1.getCurrentAccount()).d(new mna(kraVar, this.c, this.d, this.e, this.f, (byte) 1));
                break;
            default:
                kra kraVar2 = this.b;
                zqa[] zqaVarArr = kraVar2.w1;
                if (this.c == null) {
                    int i = this.e;
                    zqa zqaVar = zqaVarArr[i];
                    if (this.d == zqaVar.p) {
                        TLRPC.TL_messages_searchResultsPositions tL_messages_searchResultsPositions = (TLRPC.TL_messages_searchResultsPositions) this.f;
                        zqaVar.e.clear();
                        int size = tL_messages_searchResultsPositions.positions.size();
                        int i2 = 0;
                        for (int i3 = 0; i3 < size; i3++) {
                            TLRPC.TL_searchResultPosition tL_searchResultPosition = tL_messages_searchResultsPositions.positions.get(i3);
                            int i4 = tL_searchResultPosition.date;
                            if (i4 != 0) {
                                kqa kqaVar = new kqa();
                                kqaVar.c = i4;
                                kqaVar.d = tL_searchResultPosition.msg_id;
                                kqaVar.b = tL_searchResultPosition.offset;
                                kqaVar.a = kh6.e0(i4, true);
                                zqaVarArr[i].e.add(kqaVar);
                            }
                        }
                        Collections.sort(zqaVarArr[i].e, new hma((byte) 2));
                        zqa zqaVar2 = zqaVarArr[i];
                        zqaVar2.f[0] = tL_messages_searchResultsPositions.count;
                        zqaVar2.h = true;
                        if (!zqaVar2.e.isEmpty()) {
                            while (true) {
                                eqa[] eqaVarArr = kraVar2.n0;
                                if (i2 < eqaVarArr.length) {
                                    eqa eqaVar = eqaVarArr[i2];
                                    if (eqaVar.F == i) {
                                        eqaVar.b = true;
                                        kraVar2.I1(eqaVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        kraVar2.K.f();
                        break;
                    }
                }
                break;
        }
    }
}
