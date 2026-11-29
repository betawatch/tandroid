// default package

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zla b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ cia(zla zlaVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = zlaVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zla zlaVar = this.b;
                op7.f(zlaVar.y1.getCurrentAccount()).d(new cia(zlaVar, this.c, this.d, this.e, this.f, (byte) 1));
                break;
            default:
                zla zlaVar2 = this.b;
                ola[] olaVarArr = zlaVar2.w1;
                if (this.c == null) {
                    int i = this.e;
                    ola olaVar = olaVarArr[i];
                    if (this.d == olaVar.p) {
                        TLRPC.TL_messages_searchResultsPositions tL_messages_searchResultsPositions = (TLRPC.TL_messages_searchResultsPositions) this.f;
                        olaVar.e.clear();
                        int size = tL_messages_searchResultsPositions.positions.size();
                        int i2 = 0;
                        for (int i3 = 0; i3 < size; i3++) {
                            TLRPC.TL_searchResultPosition tL_searchResultPosition = tL_messages_searchResultsPositions.positions.get(i3);
                            int i4 = tL_searchResultPosition.date;
                            if (i4 != 0) {
                                zka zkaVar = new zka();
                                zkaVar.c = i4;
                                zkaVar.d = tL_searchResultPosition.msg_id;
                                zkaVar.b = tL_searchResultPosition.offset;
                                zkaVar.a = nd6.e0(i4, true);
                                olaVarArr[i].e.add(zkaVar);
                            }
                        }
                        Collections.sort(olaVarArr[i].e, new jo7((byte) 29));
                        ola olaVar2 = olaVarArr[i];
                        olaVar2.f[0] = tL_messages_searchResultsPositions.count;
                        olaVar2.h = true;
                        if (!olaVar2.e.isEmpty()) {
                            while (true) {
                                uka[] ukaVarArr = zlaVar2.n0;
                                if (i2 < ukaVarArr.length) {
                                    uka ukaVar = ukaVarArr[i2];
                                    if (ukaVar.F == i) {
                                        ukaVar.b = true;
                                        zlaVar2.D1(ukaVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        zlaVar2.K.f();
                        break;
                    }
                }
                break;
        }
    }
}
