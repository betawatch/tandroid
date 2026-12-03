// default package

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class e6c extends ed9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ k6c c;

    public e6c(k6c k6cVar, int i, long j) {
        this.c = k6cVar;
        this.a = i;
        this.b = j;
    }

    @Override // ed9
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            ol.u1(editText);
            editText.clearFocus();
        }
    }

    @Override // ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        k6c k6cVar = this.c;
        k6cVar.o();
        u86 u86Var = (u86) recyclerView.getLayoutManager();
        if (u86Var == null || u86Var.M0() < k6cVar.s.c.size() - 3) {
            return;
        }
        if (k6cVar.i()) {
            k6cVar.j();
            return;
        }
        boolean z = k6cVar.d;
        int i3 = this.a;
        if (z) {
            yg7.s1(i3).F1().g(false);
            return;
        }
        p4c p4cVar = yg7.s1(i3).h4;
        long j = -this.b;
        if (p4cVar.e(j)) {
            return;
        }
        p4cVar.o(j);
    }
}
