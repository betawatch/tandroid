// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class c1b extends vl3 {
    public final /* synthetic */ d1b e5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1b(d1b d1bVar, Context context, int i, krd krdVar) {
        super(null, context, true, i, krdVar);
        this.e5 = d1bVar;
    }

    @Override // vl3
    public final boolean U() {
        return false;
    }

    @Override // vl3
    public final boolean getIsPinned() {
        d1b d1bVar = this.e5;
        ArrayList arrayList = d1bVar.f;
        bza bzaVar = d1bVar.s;
        if (bzaVar == null || bzaVar.getAdapter() != d1bVar) {
            return false;
        }
        d1bVar.s.getClass();
        int U = RecyclerView.U(this);
        if (U < 0 || U >= arrayList.size()) {
            return false;
        }
        return ((hba) arrayList.get(U)).b;
    }
}
