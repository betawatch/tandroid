// default package

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qac extends xg9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ wac c;

    public qac(wac wacVar, int i, long j) {
        this.c = wacVar;
        this.a = i;
        this.b = j;
    }

    @Override // xg9
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            bm.w1(editText);
            editText.clearFocus();
        }
    }

    @Override // xg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        wac wacVar = this.c;
        wacVar.o();
        qb6 qb6Var = (qb6) recyclerView.getLayoutManager();
        if (qb6Var == null || qb6Var.M0() < wacVar.s.c.size() - 3) {
            return;
        }
        if (wacVar.i()) {
            wacVar.j();
            return;
        }
        boolean z = wacVar.d;
        int i3 = this.a;
        if (z) {
            oj7.s1(i3).F1().g(false);
            return;
        }
        d9c d9cVar = oj7.s1(i3).j4;
        long j = -this.b;
        if (d9cVar.e(j)) {
            return;
        }
        d9cVar.o(j);
    }
}
