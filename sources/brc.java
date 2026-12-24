// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class brc extends zq {
    public final /* synthetic */ jrc c;

    public brc(jrc jrcVar) {
        this.c = jrcVar;
    }

    @Override // zq
    public final int i(int i) {
        jrc jrcVar = this.c;
        zo9 adapter = jrcVar.n.getAdapter();
        irc ircVar = jrcVar.s;
        if (adapter == ircVar) {
            if ((ircVar.d.get(i) instanceof Integer) || i >= ircVar.x) {
                return ircVar.w;
            }
            return 1;
        }
        pob pobVar = jrcVar.w;
        SparseArray sparseArray = pobVar.s;
        if (i == pobVar.H || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return pobVar.e.a();
        }
        return 1;
    }
}
