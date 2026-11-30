// default package

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ima extends ag3 {
    public final /* synthetic */ jma b5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ima(jma jmaVar, Context context) {
        super(context, true);
        this.b5 = jmaVar;
    }

    @Override // ag3
    public final boolean Z() {
        return false;
    }

    @Override // ag3
    public final boolean getIsPinned() {
        jma jmaVar = this.b5;
        ArrayList arrayList = jmaVar.f;
        dka dkaVar = jmaVar.s;
        if (dkaVar == null || dkaVar.getAdapter() != jmaVar) {
            return false;
        }
        jmaVar.s.getClass();
        int S = RecyclerView.S(this);
        if (S < 0 || S >= arrayList.size()) {
            return false;
        }
        return ((dx9) arrayList.get(S)).b;
    }
}
