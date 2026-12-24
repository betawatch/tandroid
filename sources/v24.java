// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v24 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h54 b;

    public /* synthetic */ v24(h54 h54Var, byte b) {
        this.a = b;
        this.b = h54Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h54 h54Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                a34 a34Var = h54Var.x.R.H0;
                if (!a34Var.G) {
                    a34Var.d(true);
                    Utilities.B(new v24(h54Var, (byte) 1), new g54(h54Var, b2));
                    break;
                }
                break;
            default:
                ArrayList arrayList = h54Var.r;
                ArrayList arrayList2 = h54Var.h;
                i54 i54Var = h54Var.x;
                n54 n54Var = i54Var.R;
                if (i54Var.N == h54Var.b) {
                    arrayList2.remove(arrayList);
                    i54Var.F = h54Var.c;
                    i54Var.G = h54Var.d;
                    i54Var.H = h54Var.e;
                    i54Var.I = h54Var.f;
                    i54Var.J = arrayList2;
                    i54Var.K = h54Var.n;
                    i54Var.L = new ArrayList(arrayList);
                    n54Var.H0.d(false);
                    gi9 adapter = n54Var.E0.getAdapter();
                    i54 i54Var2 = n54Var.A0;
                    if (adapter != i54Var2) {
                        n54Var.E0.setAdapter(i54Var2);
                    }
                    i54Var.f();
                    break;
                }
                break;
        }
    }
}
