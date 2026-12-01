// default package

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ti4 extends sb9 {
    public final /* synthetic */ aj4 c;

    public ti4(aj4 aj4Var) {
        this.c = aj4Var;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    @Override // bc9
    public final int b() {
        aj4 aj4Var = this.c;
        ArrayList arrayList = aj4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!aj4Var.O ? 1 : 0);
    }

    @Override // bc9
    public final int d(int i) {
        return i >= this.c.f.size() ? 3 : 0;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        if (yc9Var.f == 0) {
            tg3 tg3Var = (tg3) yc9Var.a;
            aj4 aj4Var = this.c;
            a87 a87Var = (a87) aj4Var.f.get(i);
            tg3Var.P = aj4Var.q0;
            tg3Var.e0(a87.B0(a87Var.k), a87Var, a87Var.k.date, false, false);
            tg3Var.t2 = i != b() - 1;
            tg3Var.getViewTreeObserver().addOnPreDrawListener(new n42(this, tg3Var, a87Var, tg3Var.getMessage() != null && tg3Var.getMessage().e1() == a87Var.e1(), (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [n85] */
    /* JADX WARN: Type inference failed for: r4v4, types: [sm4] */
    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        sm3 sm3Var;
        ?? r2;
        if (i == 0) {
            sm3Var = new sm3((byte) 1, viewGroup.getContext(), true);
        } else {
            if (i != 3) {
                r2 = new n85(viewGroup.getContext(), null);
                r2.setText(ve6.M0(2131745476, null));
                return sw6.h(r2, r2, -1, -2);
            }
            ?? sm4Var = new sm4(viewGroup.getContext(), null);
            sm4Var.setIsSingleCell(true);
            sm4Var.setViewType(1);
            sm3Var = sm4Var;
        }
        r2 = sm3Var;
        return sw6.h(r2, r2, -1, -2);
    }
}
