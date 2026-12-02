// default package

import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class si4 extends tb9 {
    public final /* synthetic */ zi4 c;

    public si4(zi4 zi4Var) {
        this.c = zi4Var;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    @Override // cc9
    public final int b() {
        zi4 zi4Var = this.c;
        ArrayList arrayList = zi4Var.f;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + (!zi4Var.O ? 1 : 0);
    }

    @Override // cc9
    public final int d(int i) {
        return i >= this.c.f.size() ? 3 : 0;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        if (zc9Var.f == 0) {
            tg3 tg3Var = (tg3) zc9Var.a;
            zi4 zi4Var = this.c;
            z77 z77Var = (z77) zi4Var.f.get(i);
            tg3Var.P = zi4Var.q0;
            tg3Var.e0(z77.B0(z77Var.k), z77Var, z77Var.k.date, false, false);
            tg3Var.t2 = i != b() - 1;
            tg3Var.getViewTreeObserver().addOnPreDrawListener(new n42(this, tg3Var, z77Var, tg3Var.getMessage() != null && tg3Var.getMessage().e1() == z77Var.e1(), (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5, types: [m85] */
    /* JADX WARN: Type inference failed for: r4v4, types: [rm4] */
    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        rm3 rm3Var;
        ?? r2;
        if (i == 0) {
            rm3Var = new rm3((byte) 1, viewGroup.getContext(), true);
        } else {
            if (i != 3) {
                r2 = new m85(viewGroup.getContext(), null);
                r2.setText(ue6.M0(2131745471, null));
                return rw6.h(r2, r2, -1, -2);
            }
            ?? rm4Var = new rm4(viewGroup.getContext(), null);
            rm4Var.setIsSingleCell(true);
            rm4Var.setViewType(1);
            rm3Var = rm4Var;
        }
        r2 = rm3Var;
        return rw6.h(r2, r2, -1, -2);
    }
}
