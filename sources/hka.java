// default package

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ foa b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ hka(foa foaVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = foaVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                foa foaVar = this.b;
                or7.f(foaVar.y1.getCurrentAccount()).d(new hka(foaVar, this.c, this.d, this.e, this.f, (byte) 1));
                break;
            default:
                foa foaVar2 = this.b;
                una[] unaVarArr = foaVar2.w1;
                if (this.c == null) {
                    int i = this.e;
                    una unaVar = unaVarArr[i];
                    if (this.d == unaVar.p) {
                        TLRPC.TL_messages_searchResultsPositions tL_messages_searchResultsPositions = (TLRPC.TL_messages_searchResultsPositions) this.f;
                        unaVar.e.clear();
                        int size = tL_messages_searchResultsPositions.positions.size();
                        int i2 = 0;
                        for (int i3 = 0; i3 < size; i3++) {
                            TLRPC.TL_searchResultPosition tL_searchResultPosition = tL_messages_searchResultsPositions.positions.get(i3);
                            int i4 = tL_searchResultPosition.date;
                            if (i4 != 0) {
                                ena enaVar = new ena();
                                enaVar.c = i4;
                                enaVar.d = tL_searchResultPosition.msg_id;
                                enaVar.b = tL_searchResultPosition.offset;
                                enaVar.a = ue6.e0(i4, true);
                                unaVarArr[i].e.add(enaVar);
                            }
                        }
                        Collections.sort(unaVarArr[i].e, new zp7((byte) 29));
                        una unaVar2 = unaVarArr[i];
                        unaVar2.f[0] = tL_messages_searchResultsPositions.count;
                        unaVar2.h = true;
                        if (!unaVar2.e.isEmpty()) {
                            while (true) {
                                zma[] zmaVarArr = foaVar2.n0;
                                if (i2 < zmaVarArr.length) {
                                    zma zmaVar = zmaVarArr[i2];
                                    if (zmaVar.F == i) {
                                        zmaVar.b = true;
                                        foaVar2.D1(zmaVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        foaVar2.K.f();
                        break;
                    }
                }
                break;
        }
    }
}
