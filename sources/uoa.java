// default package

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uoa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tsa b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ uoa(tsa tsaVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = tsaVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                tsa tsaVar = this.b;
                uv7.f(tsaVar.y1.getCurrentAccount()).d(new uoa(tsaVar, this.c, this.d, this.e, this.f, (byte) 1));
                break;
            default:
                tsa tsaVar2 = this.b;
                isa[] isaVarArr = tsaVar2.w1;
                if (this.c == null) {
                    int i = this.e;
                    isa isaVar = isaVarArr[i];
                    if (this.d == isaVar.p) {
                        TLRPC.TL_messages_searchResultsPositions tL_messages_searchResultsPositions = (TLRPC.TL_messages_searchResultsPositions) this.f;
                        isaVar.e.clear();
                        int size = tL_messages_searchResultsPositions.positions.size();
                        int i2 = 0;
                        for (int i3 = 0; i3 < size; i3++) {
                            TLRPC.TL_searchResultPosition tL_searchResultPosition = tL_messages_searchResultsPositions.positions.get(i3);
                            int i4 = tL_searchResultPosition.date;
                            if (i4 != 0) {
                                tra traVar = new tra();
                                traVar.c = i4;
                                traVar.d = tL_searchResultPosition.msg_id;
                                traVar.b = tL_searchResultPosition.offset;
                                traVar.a = ki6.e0(i4, true);
                                isaVarArr[i].e.add(traVar);
                            }
                        }
                        Collections.sort(isaVarArr[i].e, new qna((byte) 2));
                        isa isaVar2 = isaVarArr[i];
                        isaVar2.f[0] = tL_messages_searchResultsPositions.count;
                        isaVar2.h = true;
                        if (!isaVar2.e.isEmpty()) {
                            while (true) {
                                nra[] nraVarArr = tsaVar2.n0;
                                if (i2 < nraVarArr.length) {
                                    nra nraVar = nraVarArr[i2];
                                    if (nraVar.F == i) {
                                        nraVar.b = true;
                                        tsaVar2.I1(nraVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        tsaVar2.K.f();
                        break;
                    }
                }
                break;
        }
    }
}
