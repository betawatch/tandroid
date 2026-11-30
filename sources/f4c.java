// default package

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class f4c extends kb9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ l4c c;

    public f4c(l4c l4cVar, int i, long j) {
        this.c = l4cVar;
        this.a = i;
        this.b = j;
    }

    @Override // kb9
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            hl.u1(editText);
            editText.clearFocus();
        }
    }

    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        l4c l4cVar = this.c;
        l4cVar.o();
        e76 e76Var = (e76) recyclerView.getLayoutManager();
        if (e76Var == null || e76Var.M0() < l4cVar.s.c.size() - 3) {
            return;
        }
        if (l4cVar.i()) {
            l4cVar.j();
            return;
        }
        boolean z = l4cVar.d;
        int i3 = this.a;
        if (z) {
            ef7.s1(i3).F1().g(false);
            return;
        }
        p2c p2cVar = ef7.s1(i3).h4;
        long j = -this.b;
        if (p2cVar.e(j)) {
            return;
        }
        p2cVar.o(j);
    }
}
