// default package

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mac extends ug9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ sac c;

    public mac(sac sacVar, int i, long j) {
        this.c = sacVar;
        this.a = i;
        this.b = j;
    }

    @Override // ug9
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            bm.w1(editText);
            editText.clearFocus();
        }
    }

    @Override // ug9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        sac sacVar = this.c;
        sacVar.o();
        nb6 nb6Var = (nb6) recyclerView.getLayoutManager();
        if (nb6Var == null || nb6Var.M0() < sacVar.s.c.size() - 3) {
            return;
        }
        if (sacVar.i()) {
            sacVar.j();
            return;
        }
        boolean z = sacVar.d;
        int i3 = this.a;
        if (z) {
            lj7.s1(i3).F1().g(false);
            return;
        }
        z8c z8cVar = lj7.s1(i3).j4;
        long j = -this.b;
        if (z8cVar.e(j)) {
            return;
        }
        z8cVar.o(j);
    }
}
