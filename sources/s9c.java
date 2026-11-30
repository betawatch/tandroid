// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class s9c extends yo {
    public final /* synthetic */ aac c;

    public s9c(aac aacVar) {
        this.c = aacVar;
    }

    @Override // yo
    public final int i(int i) {
        aac aacVar = this.c;
        xa9 adapter = aacVar.n.getAdapter();
        z9c z9cVar = aacVar.s;
        if (adapter == z9cVar) {
            if ((z9cVar.d.get(i) instanceof Integer) || i >= z9cVar.x) {
                return z9cVar.w;
            }
            return 1;
        }
        w8b w8bVar = aacVar.w;
        SparseArray sparseArray = w8bVar.s;
        if (i == w8bVar.E || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return w8bVar.e.a();
        }
        return 1;
    }
}
