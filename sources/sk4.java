// default package

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class sk4 extends dg9 {
    public final /* synthetic */ zk4 c;

    public sk4(zk4 zk4Var) {
        this.c = zk4Var;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    @Override // jg9
    public final int b() {
        zk4 zk4Var = this.c;
        ArrayList arrayList = zk4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!zk4Var.O ? 1 : 0);
    }

    @Override // jg9
    public final int d(int i) {
        return i >= this.c.f.size() ? 3 : 0;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        if (fh9Var.f == 0) {
            ki3 ki3Var = (ki3) fh9Var.a;
            zk4 zk4Var = this.c;
            bb7 bb7Var = (bb7) zk4Var.f.get(i);
            ki3Var.O = zk4Var.q0;
            ki3Var.d0(bb7.B0(bb7Var.k), bb7Var, bb7Var.k.date, false, false);
            ki3Var.s2 = i != b() - 1;
            ki3Var.getViewTreeObserver().addOnPreDrawListener(new f52(this, ki3Var, bb7Var, ki3Var.getMessage() != null && ki3Var.getMessage().f1() == bb7Var.f1(), (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [vb5] */
    /* JADX WARN: Type inference failed for: r4v4, types: [ro4] */
    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        fo3 fo3Var;
        ?? r2;
        byte b = 1;
        boolean z = true;
        if (i == 0) {
            fo3Var = new fo3(b, viewGroup.getContext(), z ? 1 : 0);
        } else {
            if (i != 3) {
                r2 = new vb5(viewGroup.getContext(), null);
                r2.setText(ii6.M0(2131745396, null));
                return e37.h(r2, r2, -1, -2);
            }
            ?? ro4Var = new ro4(viewGroup.getContext(), null);
            ro4Var.setIsSingleCell(true);
            ro4Var.setViewType(1);
            fo3Var = ro4Var;
        }
        r2 = fo3Var;
        return e37.h(r2, r2, -1, -2);
    }
}
