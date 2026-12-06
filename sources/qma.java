// default package

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class qma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oqa b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ qma(oqa oqaVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = oqaVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                oqa oqaVar = this.b;
                yt7.f(oqaVar.y1.getCurrentAccount()).d(new qma(oqaVar, this.c, this.d, this.e, this.f, (byte) 1));
                break;
            default:
                oqa oqaVar2 = this.b;
                dqa[] dqaVarArr = oqaVar2.w1;
                if (this.c == null) {
                    int i = this.e;
                    dqa dqaVar = dqaVarArr[i];
                    if (this.d == dqaVar.p) {
                        TLRPC.TL_messages_searchResultsPositions tL_messages_searchResultsPositions = (TLRPC.TL_messages_searchResultsPositions) this.f;
                        dqaVar.e.clear();
                        int size = tL_messages_searchResultsPositions.positions.size();
                        int i2 = 0;
                        for (int i3 = 0; i3 < size; i3++) {
                            TLRPC.TL_searchResultPosition tL_searchResultPosition = tL_messages_searchResultsPositions.positions.get(i3);
                            int i4 = tL_searchResultPosition.date;
                            if (i4 != 0) {
                                opa opaVar = new opa();
                                opaVar.c = i4;
                                opaVar.d = tL_searchResultPosition.msg_id;
                                opaVar.b = tL_searchResultPosition.offset;
                                opaVar.a = fg6.e0(i4, true);
                                dqaVarArr[i].e.add(opaVar);
                            }
                        }
                        Collections.sort(dqaVarArr[i].e, new ena((byte) 0));
                        dqa dqaVar2 = dqaVarArr[i];
                        dqaVar2.f[0] = tL_messages_searchResultsPositions.count;
                        dqaVar2.h = true;
                        if (!dqaVar2.e.isEmpty()) {
                            while (true) {
                                jpa[] jpaVarArr = oqaVar2.n0;
                                if (i2 < jpaVarArr.length) {
                                    jpa jpaVar = jpaVarArr[i2];
                                    if (jpaVar.F == i) {
                                        jpaVar.b = true;
                                        oqaVar2.I1(jpaVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        oqaVar2.K.f();
                        break;
                    }
                }
                break;
        }
    }
}
