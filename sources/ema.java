// default package

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ema implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bqa b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ ema(bqa bqaVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = bqaVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bqa bqaVar = this.b;
                rt7.f(bqaVar.y1.getCurrentAccount()).d(new ema(bqaVar, this.c, this.d, this.e, this.f, (byte) 1));
                break;
            default:
                bqa bqaVar2 = this.b;
                qpa[] qpaVarArr = bqaVar2.w1;
                if (this.c == null) {
                    int i = this.e;
                    qpa qpaVar = qpaVarArr[i];
                    if (this.d == qpaVar.p) {
                        TLRPC.TL_messages_searchResultsPositions tL_messages_searchResultsPositions = (TLRPC.TL_messages_searchResultsPositions) this.f;
                        qpaVar.e.clear();
                        int size = tL_messages_searchResultsPositions.positions.size();
                        int i2 = 0;
                        for (int i3 = 0; i3 < size; i3++) {
                            TLRPC.TL_searchResultPosition tL_searchResultPosition = tL_messages_searchResultsPositions.positions.get(i3);
                            int i4 = tL_searchResultPosition.date;
                            if (i4 != 0) {
                                bpa bpaVar = new bpa();
                                bpaVar.c = i4;
                                bpaVar.d = tL_searchResultPosition.msg_id;
                                bpaVar.b = tL_searchResultPosition.offset;
                                bpaVar.a = ag6.e0(i4, true);
                                qpaVarArr[i].e.add(bpaVar);
                            }
                        }
                        Collections.sort(qpaVarArr[i].e, new cr7((byte) 29));
                        qpa qpaVar2 = qpaVarArr[i];
                        qpaVar2.f[0] = tL_messages_searchResultsPositions.count;
                        qpaVar2.h = true;
                        if (!qpaVar2.e.isEmpty()) {
                            while (true) {
                                xoa[] xoaVarArr = bqaVar2.n0;
                                if (i2 < xoaVarArr.length) {
                                    xoa xoaVar = xoaVarArr[i2];
                                    if (xoaVar.F == i) {
                                        xoaVar.b = true;
                                        bqaVar2.I1(xoaVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        bqaVar2.K.f();
                        break;
                    }
                }
                break;
        }
    }
}
