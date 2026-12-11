// default package

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class m8c extends pf9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ s8c c;

    public m8c(s8c s8cVar, int i, long j) {
        this.c = s8cVar;
        this.a = i;
        this.b = j;
    }

    @Override // pf9
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            am.w1(editText);
            editText.clearFocus();
        }
    }

    @Override // pf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        s8c s8cVar = this.c;
        s8cVar.o();
        pa6 pa6Var = (pa6) recyclerView.getLayoutManager();
        if (pa6Var == null || pa6Var.M0() < s8cVar.s.c.size() - 3) {
            return;
        }
        if (s8cVar.i()) {
            s8cVar.j();
            return;
        }
        boolean z = s8cVar.d;
        int i3 = this.a;
        if (z) {
            li7.s1(i3).F1().g(false);
            return;
        }
        z6c z6cVar = li7.s1(i3).j4;
        long j = -this.b;
        if (z6cVar.e(j)) {
            return;
        }
        z6cVar.o(j);
    }
}
