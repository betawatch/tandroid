// default package

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class roa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qsa b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ roa(qsa qsaVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = qsaVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qsa qsaVar = this.b;
                rv7.f(qsaVar.y1.getCurrentAccount()).d(new roa(qsaVar, this.c, this.d, this.e, this.f, (byte) 1));
                break;
            default:
                qsa qsaVar2 = this.b;
                fsa[] fsaVarArr = qsaVar2.w1;
                if (this.c == null) {
                    int i = this.e;
                    fsa fsaVar = fsaVarArr[i];
                    if (this.d == fsaVar.p) {
                        TLRPC.TL_messages_searchResultsPositions tL_messages_searchResultsPositions = (TLRPC.TL_messages_searchResultsPositions) this.f;
                        fsaVar.e.clear();
                        int size = tL_messages_searchResultsPositions.positions.size();
                        int i2 = 0;
                        for (int i3 = 0; i3 < size; i3++) {
                            TLRPC.TL_searchResultPosition tL_searchResultPosition = tL_messages_searchResultsPositions.positions.get(i3);
                            int i4 = tL_searchResultPosition.date;
                            if (i4 != 0) {
                                qra qraVar = new qra();
                                qraVar.c = i4;
                                qraVar.d = tL_searchResultPosition.msg_id;
                                qraVar.b = tL_searchResultPosition.offset;
                                qraVar.a = hi6.e0(i4, true);
                                fsaVarArr[i].e.add(qraVar);
                            }
                        }
                        Collections.sort(fsaVarArr[i].e, new nna((byte) 2));
                        fsa fsaVar2 = fsaVarArr[i];
                        fsaVar2.f[0] = tL_messages_searchResultsPositions.count;
                        fsaVar2.h = true;
                        if (!fsaVar2.e.isEmpty()) {
                            while (true) {
                                kra[] kraVarArr = qsaVar2.n0;
                                if (i2 < kraVarArr.length) {
                                    kra kraVar = kraVarArr[i2];
                                    if (kraVar.F == i) {
                                        kraVar.b = true;
                                        qsaVar2.I1(kraVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        qsaVar2.K.f();
                        break;
                    }
                }
                break;
        }
    }
}
