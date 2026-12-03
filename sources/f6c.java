// default package

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class f6c extends fd9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ l6c c;

    public f6c(l6c l6cVar, int i, long j) {
        this.c = l6cVar;
        this.a = i;
        this.b = j;
    }

    @Override // fd9
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            pl.v1(editText);
            editText.clearFocus();
        }
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        l6c l6cVar = this.c;
        l6cVar.o();
        w86 w86Var = (w86) recyclerView.getLayoutManager();
        if (w86Var == null || w86Var.M0() < l6cVar.s.c.size() - 3) {
            return;
        }
        if (l6cVar.i()) {
            l6cVar.j();
            return;
        }
        boolean z = l6cVar.d;
        int i3 = this.a;
        if (z) {
            ah7.s1(i3).F1().g(false);
            return;
        }
        q4c q4cVar = ah7.s1(i3).j4;
        long j = -this.b;
        if (q4cVar.e(j)) {
            return;
        }
        q4cVar.o(j);
    }
}
