// default package

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u2e extends go9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ a3e c;

    public u2e(a3e a3eVar, int i, long j) {
        this.c = a3eVar;
        this.a = i;
        this.b = j;
    }

    @Override // go9
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            an.x1(editText);
            editText.clearFocus();
        }
    }

    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        a3e a3eVar = this.c;
        a3eVar.o();
        vh6 vh6Var = (vh6) recyclerView.getLayoutManager();
        if (vh6Var == null || vh6Var.M0() < a3eVar.s.c.size() - 3) {
            return;
        }
        if (a3eVar.i()) {
            a3eVar.j();
            return;
        }
        boolean z = a3eVar.d;
        int i3 = this.a;
        if (z) {
            wp7.w1(i3).J1().g(false);
            return;
        }
        h1e h1eVar = wp7.w1(i3).m4;
        long j = -this.b;
        if (h1eVar.f(j)) {
            return;
        }
        h1eVar.p(j);
    }
}
