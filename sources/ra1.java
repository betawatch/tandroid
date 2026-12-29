// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ra1 extends sh9 {
    public boolean a;
    public final /* synthetic */ ab1 b;

    public ra1(ab1 ab1Var) {
        this.b = ab1Var;
    }

    @Override // sh9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ab1 ab1Var = this.b;
        ArrayList arrayList = ab1Var.x;
        int K0 = ab1Var.b.K0();
        int abs = K0 == -1 ? 0 : Math.abs(ab1Var.b.M0() - K0) + 1;
        if (abs > 0) {
            int size = ab1Var.c.j3.H.size();
            if (!ab1Var.I && !ab1Var.y && !arrayList.isEmpty() && K0 + abs >= size - 5) {
                nm.h3(new a21(this, (xa1) h50.g(1, arrayList), (byte) 9));
            }
        }
        if (i2 != 0 && this.a) {
            ab1Var.f.e(i2 < 0, true);
        }
        this.a = true;
    }
}
