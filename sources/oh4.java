// default package

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class oh4 extends k99 {
    public final /* synthetic */ vh4 c;

    public oh4(vh4 vh4Var) {
        this.c = vh4Var;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return true;
    }

    @Override // r99
    public final int b() {
        vh4 vh4Var = this.c;
        ArrayList arrayList = vh4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!vh4Var.O ? 1 : 0);
    }

    @Override // r99
    public final int d(int i) {
        return i >= this.c.f.size() ? 3 : 0;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        if (na9Var.f == 0) {
            xf3 xf3Var = (xf3) na9Var.a;
            vh4 vh4Var = this.c;
            y57 y57Var = (y57) vh4Var.f.get(i);
            xf3Var.P = vh4Var.q0;
            xf3Var.e0(y57.B0(y57Var.k), y57Var, y57Var.k.date, false, false);
            xf3Var.t2 = i != b() - 1;
            xf3Var.getViewTreeObserver().addOnPreDrawListener(new x32(this, xf3Var, y57Var, xf3Var.getMessage() != null && xf3Var.getMessage().e1() == y57Var.e1(), (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [m65] */
    /* JADX WARN: Type inference failed for: r4v4, types: [pl4] */
    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        xl3 xl3Var;
        ?? r2;
        if (i == 0) {
            xl3Var = new xl3((byte) 1, viewGroup.getContext(), true);
        } else {
            if (i != 3) {
                r2 = new m65(viewGroup.getContext(), null);
                r2.setText(sc6.M0(2131745476, null));
                return uv6.h(r2, r2, -1, -2);
            }
            ?? pl4Var = new pl4(viewGroup.getContext(), null);
            pl4Var.setIsSingleCell(true);
            pl4Var.setViewType(1);
            xl3Var = pl4Var;
        }
        r2 = xl3Var;
        return uv6.h(r2, r2, -1, -2);
    }
}
