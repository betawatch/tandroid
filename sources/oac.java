// default package

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class oac extends vg9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ uac c;

    public oac(uac uacVar, int i, long j) {
        this.c = uacVar;
        this.a = i;
        this.b = j;
    }

    @Override // vg9
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            bm.w1(editText);
            editText.clearFocus();
        }
    }

    @Override // vg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        uac uacVar = this.c;
        uacVar.o();
        ob6 ob6Var = (ob6) recyclerView.getLayoutManager();
        if (ob6Var == null || ob6Var.M0() < uacVar.s.c.size() - 3) {
            return;
        }
        if (uacVar.i()) {
            uacVar.j();
            return;
        }
        boolean z = uacVar.d;
        int i3 = this.a;
        if (z) {
            mj7.s1(i3).F1().g(false);
            return;
        }
        b9c b9cVar = mj7.s1(i3).j4;
        long j = -this.b;
        if (b9cVar.e(j)) {
            return;
        }
        b9cVar.o(j);
    }
}
