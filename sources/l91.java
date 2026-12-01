// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class l91 extends pc9 {
    public boolean a;
    public final /* synthetic */ w91 b;

    public l91(w91 w91Var) {
        this.b = w91Var;
    }

    @Override // pc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        w91 w91Var = this.b;
        ArrayList arrayList = w91Var.x;
        int K0 = w91Var.b.K0();
        int abs = K0 == -1 ? 0 : Math.abs(w91Var.b.M0() - K0) + 1;
        if (abs > 0) {
            int size = w91Var.c.g3.E.size();
            if (!w91Var.F && !w91Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                gl.d3(new l31(this, (t91) m00.g(1, arrayList), (byte) 6));
            }
        }
        if (i2 != 0 && this.a) {
            w91Var.f.e(i2 < 0, true);
        }
        this.a = true;
    }
}
