// default package

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class soa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rsa b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ soa(rsa rsaVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = rsaVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                rsa rsaVar = this.b;
                sv7.f(rsaVar.y1.getCurrentAccount()).d(new soa(rsaVar, this.c, this.d, this.e, this.f, (byte) 1));
                break;
            default:
                rsa rsaVar2 = this.b;
                gsa[] gsaVarArr = rsaVar2.w1;
                if (this.c == null) {
                    int i = this.e;
                    gsa gsaVar = gsaVarArr[i];
                    if (this.d == gsaVar.p) {
                        TLRPC.TL_messages_searchResultsPositions tL_messages_searchResultsPositions = (TLRPC.TL_messages_searchResultsPositions) this.f;
                        gsaVar.e.clear();
                        int size = tL_messages_searchResultsPositions.positions.size();
                        int i2 = 0;
                        for (int i3 = 0; i3 < size; i3++) {
                            TLRPC.TL_searchResultPosition tL_searchResultPosition = tL_messages_searchResultsPositions.positions.get(i3);
                            int i4 = tL_searchResultPosition.date;
                            if (i4 != 0) {
                                rra rraVar = new rra();
                                rraVar.c = i4;
                                rraVar.d = tL_searchResultPosition.msg_id;
                                rraVar.b = tL_searchResultPosition.offset;
                                rraVar.a = ii6.e0(i4, true);
                                gsaVarArr[i].e.add(rraVar);
                            }
                        }
                        Collections.sort(gsaVarArr[i].e, new ona((byte) 2));
                        gsa gsaVar2 = gsaVarArr[i];
                        gsaVar2.f[0] = tL_messages_searchResultsPositions.count;
                        gsaVar2.h = true;
                        if (!gsaVar2.e.isEmpty()) {
                            while (true) {
                                lra[] lraVarArr = rsaVar2.n0;
                                if (i2 < lraVarArr.length) {
                                    lra lraVar = lraVarArr[i2];
                                    if (lraVar.F == i) {
                                        lraVar.b = true;
                                        rsaVar2.I1(lraVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        rsaVar2.K.f();
                        break;
                    }
                }
                break;
        }
    }
}
