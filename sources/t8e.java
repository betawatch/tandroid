// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t8e extends xq {
    public final /* synthetic */ b9e c;

    public t8e(b9e b9eVar) {
        this.c = b9eVar;
    }

    @Override // xq
    public final int i(int i) {
        b9e b9eVar = this.c;
        un9 adapter = b9eVar.n.getAdapter();
        a9e a9eVar = b9eVar.s;
        if (adapter == a9eVar) {
            if ((a9eVar.d.get(i) instanceof Integer) || i >= a9eVar.x) {
                return a9eVar.w;
            }
            return 1;
        }
        jnb jnbVar = b9eVar.w;
        SparseArray sparseArray = jnbVar.s;
        if (i == jnbVar.H || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return jnbVar.e.a();
        }
        return 1;
    }
}
