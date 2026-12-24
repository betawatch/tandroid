// default package

import androidx.appcompat.widget.ActionBarContextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class dh3 implements g6d {
    public static final int[] d = {8, 13, 11, 2, 0, 1, 7};
    public boolean a;
    public byte b;
    public Object c;

    public static void d(int i, ArrayList arrayList) {
        int i2 = 0;
        while (true) {
            if (i2 >= 7) {
                i2 = -1;
                break;
            } else if (d[i2] == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1 || arrayList.contains(Integer.valueOf(i))) {
            return;
        }
        arrayList.add(Integer.valueOf(i));
    }

    @Override // g6d
    public final void a() {
        this.a = true;
    }

    @Override // g6d
    public final void b() {
        super/*android.view.ViewGroup*/.setVisibility(0);
        this.a = false;
    }

    @Override // g6d
    public final void c() {
        if (this.a) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.c;
        actionBarContextView.f = null;
        super/*android.view.ViewGroup*/.setVisibility(this.b);
    }

    public final ix4 e(ix4 ix4Var) {
        if (!this.a || !((wuf) this.c).t(ix4Var)) {
            return ix4Var;
        }
        hx4 a = ix4Var.a();
        String str = ix4Var.l;
        a.s = zt7.n("application/x-media3-cues");
        a.T = ((wuf) this.c).W0(ix4Var);
        StringBuilder sb = new StringBuilder();
        sb.append(ix4Var.t);
        sb.append(str != null ? " ".concat(str) : "");
        a.k = sb.toString();
        a.x = Long.MAX_VALUE;
        return new ix4(a);
    }
}
