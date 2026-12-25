// default package

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tjc extends lo9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ zjc c;

    public tjc(zjc zjcVar, int i, long j) {
        this.c = zjcVar;
        this.a = i;
        this.b = j;
    }

    @Override // lo9
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            cn.x1(editText);
            editText.clearFocus();
        }
    }

    @Override // lo9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        zjc zjcVar = this.c;
        zjcVar.o();
        bi6 bi6Var = (bi6) recyclerView.getLayoutManager();
        if (bi6Var == null || bi6Var.M0() < zjcVar.s.c.size() - 3) {
            return;
        }
        if (zjcVar.i()) {
            zjcVar.j();
            return;
        }
        boolean z = zjcVar.d;
        int i3 = this.a;
        if (z) {
            cq7.w1(i3).J1().g(false);
            return;
        }
        gic gicVar = cq7.w1(i3).m4;
        long j = -this.b;
        if (gicVar.f(j)) {
            return;
        }
        gicVar.p(j);
    }
}
