// default package

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class i3c extends na9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ o3c c;

    public i3c(o3c o3cVar, int i, long j) {
        this.c = o3cVar;
        this.a = i;
        this.b = j;
    }

    @Override // na9
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            hm.t1(editText);
            editText.clearFocus();
        }
    }

    @Override // na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        o3c o3cVar = this.c;
        o3cVar.o();
        v66 v66Var = (v66) recyclerView.getLayoutManager();
        if (v66Var == null || v66Var.M0() < o3cVar.s.c.size() - 3) {
            return;
        }
        if (o3cVar.i()) {
            o3cVar.j();
            return;
        }
        boolean z = o3cVar.d;
        int i3 = this.a;
        if (z) {
            ye7.t1(i3).G1().g(false);
            return;
        }
        s1c s1cVar = ye7.t1(i3).h4;
        long j = -this.b;
        if (s1cVar.e(j)) {
            return;
        }
        s1cVar.o(j);
    }
}
