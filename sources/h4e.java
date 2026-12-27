// default package

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class h4e extends fp9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ n4e c;

    public h4e(n4e n4eVar, int i, long j) {
        this.c = n4eVar;
        this.a = i;
        this.b = j;
    }

    @Override // fp9
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            an.x1(editText);
            editText.clearFocus();
        }
    }

    @Override // fp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        n4e n4eVar = this.c;
        n4eVar.o();
        xh6 xh6Var = (xh6) recyclerView.getLayoutManager();
        if (xh6Var == null || xh6Var.M0() < n4eVar.s.c.size() - 3) {
            return;
        }
        if (n4eVar.i()) {
            n4eVar.j();
            return;
        }
        boolean z = n4eVar.d;
        int i3 = this.a;
        if (z) {
            kq7.w1(i3).J1().g(false);
            return;
        }
        u2e u2eVar = kq7.w1(i3).m4;
        long j = -this.b;
        if (u2eVar.f(j)) {
            return;
        }
        u2eVar.p(j);
    }
}
