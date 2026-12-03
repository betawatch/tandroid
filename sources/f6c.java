// default package

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
            ol.u1(editText);
            editText.clearFocus();
        }
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        l6c l6cVar = this.c;
        l6cVar.o();
        v86 v86Var = (v86) recyclerView.getLayoutManager();
        if (v86Var == null || v86Var.M0() < l6cVar.s.c.size() - 3) {
            return;
        }
        if (l6cVar.i()) {
            l6cVar.j();
            return;
        }
        boolean z = l6cVar.d;
        int i3 = this.a;
        if (z) {
            zg7.s1(i3).F1().g(false);
            return;
        }
        q4c q4cVar = zg7.s1(i3).h4;
        long j = -this.b;
        if (q4cVar.e(j)) {
            return;
        }
        q4cVar.o(j);
    }
}
