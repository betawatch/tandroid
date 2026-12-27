// default package

import java.util.Collections;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aya implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s1b b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ aya(s1b s1bVar, TLRPC.TL_error tL_error, int i, int i2, TLObject tLObject, byte b) {
        this.a = b;
        this.b = s1bVar;
        this.c = tL_error;
        this.d = i;
        this.e = i2;
        this.f = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                s1b s1bVar = this.b;
                e38.f(s1bVar.k1.getCurrentAccount()).d(new aya(s1bVar, this.c, this.d, this.e, this.f, (byte) 1));
                break;
            default:
                s1b s1bVar2 = this.b;
                h1b[] h1bVarArr = s1bVar2.i1;
                if (this.c == null) {
                    int i = this.e;
                    h1b h1bVar = h1bVarArr[i];
                    if (this.d == h1bVar.p) {
                        inc incVar = (inc) this.f;
                        h1bVar.e.clear();
                        int size = incVar.positions.size();
                        int i2 = 0;
                        for (int i3 = 0; i3 < size; i3++) {
                            t7c t7cVar = incVar.positions.get(i3);
                            int i4 = t7cVar.date;
                            if (i4 != 0) {
                                s0b s0bVar = new s0b();
                                s0bVar.c = i4;
                                s0bVar.d = t7cVar.msg_id;
                                s0bVar.b = t7cVar.offset;
                                s0bVar.a = qo6.e0(i4, true);
                                h1bVarArr[i].e.add(s0bVar);
                            }
                        }
                        Collections.sort(h1bVarArr[i].e, new rfa((byte) 7));
                        h1b h1bVar2 = h1bVarArr[i];
                        h1bVar2.f[0] = incVar.count;
                        h1bVar2.h = true;
                        if (!h1bVar2.e.isEmpty()) {
                            while (true) {
                                o0b[] o0bVarArr = s1bVar2.b0;
                                if (i2 < o0bVarArr.length) {
                                    o0b o0bVar = o0bVarArr[i2];
                                    if (o0bVar.y == i) {
                                        o0bVar.b = true;
                                        s1bVar2.H1(o0bVar, true);
                                    }
                                    i2++;
                                }
                            }
                        }
                        s1bVar2.n.f();
                        break;
                    }
                }
                break;
        }
    }
}
