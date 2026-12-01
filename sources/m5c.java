// default package

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class m5c extends pc9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ s5c c;

    public m5c(s5c s5cVar, int i, long j) {
        this.c = s5cVar;
        this.a = i;
        this.b = j;
    }

    @Override // pc9
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            gl.u1(editText);
            editText.clearFocus();
        }
    }

    @Override // pc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        s5c s5cVar = this.c;
        s5cVar.o();
        a86 a86Var = (a86) recyclerView.getLayoutManager();
        if (a86Var == null || a86Var.M0() < s5cVar.s.c.size() - 3) {
            return;
        }
        if (s5cVar.i()) {
            s5cVar.j();
            return;
        }
        boolean z = s5cVar.d;
        int i3 = this.a;
        if (z) {
            fg7.s1(i3).F1().g(false);
            return;
        }
        x3c x3cVar = fg7.s1(i3).h4;
        long j = -this.b;
        if (x3cVar.e(j)) {
            return;
        }
        x3cVar.o(j);
    }
}
