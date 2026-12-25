// default package

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ixa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a1b b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ ixa(a1b a1bVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = a1bVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                a1b a1bVar = this.b;
                v28.f(a1bVar.k1.getCurrentAccount()).d(new ixa(a1bVar, this.c, this.d, this.e, this.f, (byte) 1));
                break;
            default:
                a1b a1bVar2 = this.b;
                p0b[] p0bVarArr = a1bVar2.i1;
                if (this.c == null) {
                    int i = this.e;
                    p0b p0bVar = p0bVarArr[i];
                    if (this.d == p0bVar.p) {
                        TLRPC.TL_messages_searchResultsPositions tL_messages_searchResultsPositions = (TLRPC.TL_messages_searchResultsPositions) this.f;
                        p0bVar.e.clear();
                        int size = tL_messages_searchResultsPositions.positions.size();
                        int i2 = 0;
                        for (int i3 = 0; i3 < size; i3++) {
                            TLRPC.TL_searchResultPosition tL_searchResultPosition = tL_messages_searchResultsPositions.positions.get(i3);
                            int i4 = tL_searchResultPosition.date;
                            if (i4 != 0) {
                                a0b a0bVar = new a0b();
                                a0bVar.c = i4;
                                a0bVar.d = tL_searchResultPosition.msg_id;
                                a0bVar.b = tL_searchResultPosition.offset;
                                a0bVar.a = uo6.e0(i4, true);
                                p0bVarArr[i].e.add(a0bVar);
                            }
                        }
                        Collections.sort(p0bVarArr[i].e, new zea((byte) 7));
                        p0b p0bVar2 = p0bVarArr[i];
                        p0bVar2.f[0] = tL_messages_searchResultsPositions.count;
                        p0bVar2.h = true;
                        if (!p0bVar2.e.isEmpty()) {
                            while (true) {
                                wza[] wzaVarArr = a1bVar2.b0;
                                if (i2 < wzaVarArr.length) {
                                    wza wzaVar = wzaVarArr[i2];
                                    if (wzaVar.y == i) {
                                        wzaVar.b = true;
                                        a1bVar2.H1(wzaVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        a1bVar2.n.f();
                        break;
                    }
                }
                break;
        }
    }
}
