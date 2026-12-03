// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class tbc extends lp {
    public final /* synthetic */ bcc c;

    public tbc(bcc bccVar) {
        this.c = bccVar;
    }

    @Override // lp
    public final int i(int i) {
        bcc bccVar = this.c;
        sc9 adapter = bccVar.n.getAdapter();
        acc accVar = bccVar.s;
        if (adapter == accVar) {
            if ((accVar.d.get(i) instanceof Integer) || i >= accVar.x) {
                return accVar.w;
            }
            return 1;
        }
        uab uabVar = bccVar.w;
        SparseArray sparseArray = uabVar.s;
        if (i == uabVar.E || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return uabVar.e.a();
        }
        return 1;
    }
}
