// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u24 b;

    public /* synthetic */ h04(u24 u24Var, byte b) {
        this.a = b;
        this.b = u24Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u24 u24Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                m04 m04Var = u24Var.x.R.H0;
                if (!m04Var.G) {
                    m04Var.d(true);
                    Utilities.B(new h04(u24Var, (byte) 1), new t24(u24Var, b2));
                    break;
                }
                break;
            default:
                ArrayList arrayList = u24Var.r;
                ArrayList arrayList2 = u24Var.h;
                v24 v24Var = u24Var.x;
                a34 a34Var = v24Var.R;
                if (v24Var.N == u24Var.b) {
                    arrayList2.remove(arrayList);
                    v24Var.F = u24Var.c;
                    v24Var.G = u24Var.d;
                    v24Var.H = u24Var.e;
                    v24Var.I = u24Var.f;
                    v24Var.J = arrayList2;
                    v24Var.K = u24Var.n;
                    v24Var.L = new ArrayList(arrayList);
                    a34Var.H0.d(false);
                    xa9 adapter = a34Var.E0.getAdapter();
                    v24 v24Var2 = a34Var.A0;
                    if (adapter != v24Var2) {
                        a34Var.E0.setAdapter(v24Var2);
                    }
                    v24Var.f();
                    break;
                }
                break;
        }
    }
}
