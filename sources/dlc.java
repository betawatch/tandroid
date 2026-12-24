// default package

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dlc extends lp9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ jlc c;

    public dlc(jlc jlcVar, int i, long j) {
        this.c = jlcVar;
        this.a = i;
        this.b = j;
    }

    @Override // lp9
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            cn.x1(editText);
            editText.clearFocus();
        }
    }

    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jlc jlcVar = this.c;
        jlcVar.o();
        di6 di6Var = (di6) recyclerView.getLayoutManager();
        if (di6Var == null || di6Var.M0() < jlcVar.s.c.size() - 3) {
            return;
        }
        if (jlcVar.i()) {
            jlcVar.j();
            return;
        }
        boolean z = jlcVar.d;
        int i3 = this.a;
        if (z) {
            pq7.v1(i3).I1().g(false);
            return;
        }
        qjc qjcVar = pq7.v1(i3).m4;
        long j = -this.b;
        if (qjcVar.f(j)) {
            return;
        }
        qjcVar.p(j);
    }
}
