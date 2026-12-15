// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v24 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i54 b;

    public /* synthetic */ v24(i54 i54Var, byte b) {
        this.a = b;
        this.b = i54Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i54 i54Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                a34 a34Var = i54Var.x.R.H0;
                if (!a34Var.G) {
                    a34Var.d(true);
                    Utilities.B(new v24(i54Var, (byte) 1), new h54(i54Var, b2));
                    break;
                }
                break;
            default:
                ArrayList arrayList = i54Var.r;
                ArrayList arrayList2 = i54Var.h;
                j54 j54Var = i54Var.x;
                o54 o54Var = j54Var.R;
                if (j54Var.N == i54Var.b) {
                    arrayList2.remove(arrayList);
                    j54Var.F = i54Var.c;
                    j54Var.G = i54Var.d;
                    j54Var.H = i54Var.e;
                    j54Var.I = i54Var.f;
                    j54Var.J = arrayList2;
                    j54Var.K = i54Var.n;
                    j54Var.L = new ArrayList(arrayList);
                    o54Var.H0.d(false);
                    ig9 adapter = o54Var.E0.getAdapter();
                    j54 j54Var2 = o54Var.A0;
                    if (adapter != j54Var2) {
                        o54Var.E0.setAdapter(j54Var2);
                    }
                    j54Var.f();
                    break;
                }
                break;
        }
    }
}
