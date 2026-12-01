// default package

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class k5c extends oc9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ q5c c;

    public k5c(q5c q5cVar, int i, long j) {
        this.c = q5cVar;
        this.a = i;
        this.b = j;
    }

    @Override // oc9
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            gl.u1(editText);
            editText.clearFocus();
        }
    }

    @Override // oc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        q5c q5cVar = this.c;
        q5cVar.o();
        b86 b86Var = (b86) recyclerView.getLayoutManager();
        if (b86Var == null || b86Var.M0() < q5cVar.s.c.size() - 3) {
            return;
        }
        if (q5cVar.i()) {
            q5cVar.j();
            return;
        }
        boolean z = q5cVar.d;
        int i3 = this.a;
        if (z) {
            fg7.s1(i3).F1().g(false);
            return;
        }
        v3c v3cVar = fg7.s1(i3).h4;
        long j = -this.b;
        if (v3cVar.e(j)) {
            return;
        }
        v3cVar.o(j);
    }
}
