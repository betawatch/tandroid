// default package

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class swa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m0b b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ swa(m0b m0bVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = m0bVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                m0b m0bVar = this.b;
                v18.f(m0bVar.i1.getCurrentAccount()).d(new swa(m0bVar, this.c, this.d, this.e, this.f, (byte) 1));
                break;
            default:
                m0b m0bVar2 = this.b;
                b0b[] b0bVarArr = m0bVar2.g1;
                if (this.c == null) {
                    int i = this.e;
                    b0b b0bVar = b0bVarArr[i];
                    if (this.d == b0bVar.p) {
                        TLRPC.TL_messages_searchResultsPositions tL_messages_searchResultsPositions = (TLRPC.TL_messages_searchResultsPositions) this.f;
                        b0bVar.e.clear();
                        int size = tL_messages_searchResultsPositions.positions.size();
                        int i2 = 0;
                        for (int i3 = 0; i3 < size; i3++) {
                            TLRPC.TL_searchResultPosition tL_searchResultPosition = tL_messages_searchResultsPositions.positions.get(i3);
                            int i4 = tL_searchResultPosition.date;
                            if (i4 != 0) {
                                mza mzaVar = new mza();
                                mzaVar.c = i4;
                                mzaVar.d = tL_searchResultPosition.msg_id;
                                mzaVar.b = tL_searchResultPosition.offset;
                                mzaVar.a = on6.e0(i4, true);
                                b0bVarArr[i].e.add(mzaVar);
                            }
                        }
                        Collections.sort(b0bVarArr[i].e, new lfa((byte) 5));
                        b0b b0bVar2 = b0bVarArr[i];
                        b0bVar2.f[0] = tL_messages_searchResultsPositions.count;
                        b0bVar2.h = true;
                        if (!b0bVar2.e.isEmpty()) {
                            while (true) {
                                hza[] hzaVarArr = m0bVar2.b0;
                                if (i2 < hzaVarArr.length) {
                                    hza hzaVar = hzaVarArr[i2];
                                    if (hzaVar.y == i) {
                                        hzaVar.b = true;
                                        m0bVar2.G1(hzaVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        m0bVar2.n.f();
                        break;
                    }
                }
                break;
        }
    }
}
