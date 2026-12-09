// default package

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class t8c extends yf9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ z8c c;

    public t8c(z8c z8cVar, int i, long j) {
        this.c = z8cVar;
        this.a = i;
        this.b = j;
    }

    @Override // yf9
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            bm.w1(editText);
            editText.clearFocus();
        }
    }

    @Override // yf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        z8c z8cVar = this.c;
        z8cVar.o();
        ra6 ra6Var = (ra6) recyclerView.getLayoutManager();
        if (ra6Var == null || ra6Var.M0() < z8cVar.s.c.size() - 3) {
            return;
        }
        if (z8cVar.i()) {
            z8cVar.j();
            return;
        }
        boolean z = z8cVar.d;
        int i3 = this.a;
        if (z) {
            xi7.s1(i3).F1().g(false);
            return;
        }
        f7c f7cVar = xi7.s1(i3).j4;
        long j = -this.b;
        if (f7cVar.e(j)) {
            return;
        }
        f7cVar.o(j);
    }
}
