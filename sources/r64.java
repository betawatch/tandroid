// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r64 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c94 b;

    public /* synthetic */ r64(c94 c94Var, byte b) {
        this.a = b;
        this.b = c94Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c94 c94Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                v64 v64Var = c94Var.x.U.K0;
                if (!v64Var.J) {
                    v64Var.d(true);
                    Utilities.B(new r64(c94Var, (byte) 1), new b94(c94Var, b2));
                    break;
                }
                break;
            default:
                ArrayList arrayList = c94Var.r;
                ArrayList arrayList2 = c94Var.h;
                d94 d94Var = c94Var.x;
                i94 i94Var = d94Var.U;
                if (d94Var.Q == c94Var.b) {
                    arrayList2.remove(arrayList);
                    d94Var.I = c94Var.c;
                    d94Var.J = c94Var.d;
                    d94Var.K = c94Var.e;
                    d94Var.L = c94Var.f;
                    d94Var.M = arrayList2;
                    d94Var.N = c94Var.n;
                    d94Var.O = new ArrayList(arrayList);
                    i94Var.K0.d(false);
                    un9 adapter = i94Var.H0.getAdapter();
                    d94 d94Var2 = i94Var.D0;
                    if (adapter != d94Var2) {
                        i94Var.H0.setAdapter(d94Var2);
                    }
                    d94Var.f();
                    break;
                }
                break;
        }
    }
}
