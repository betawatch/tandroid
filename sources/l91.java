// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class l91 extends oc9 {
    public boolean a;
    public final /* synthetic */ w91 b;

    public l91(w91 w91Var) {
        this.b = w91Var;
    }

    @Override // oc9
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
