// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class d24 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q44 b;

    public /* synthetic */ d24(q44 q44Var, byte b) {
        this.a = b;
        this.b = q44Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q44 q44Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                i24 i24Var = q44Var.x.R.H0;
                if (!i24Var.G) {
                    i24Var.d(true);
                    Utilities.B(new d24(q44Var, (byte) 1), new p44(q44Var, b2));
                    break;
                }
                break;
            default:
                ArrayList arrayList = q44Var.r;
                ArrayList arrayList2 = q44Var.h;
                r44 r44Var = q44Var.x;
                w44 w44Var = r44Var.R;
                if (r44Var.N == q44Var.b) {
                    arrayList2.remove(arrayList);
                    r44Var.F = q44Var.c;
                    r44Var.G = q44Var.d;
                    r44Var.H = q44Var.e;
                    r44Var.I = q44Var.f;
                    r44Var.J = arrayList2;
                    r44Var.K = q44Var.n;
                    r44Var.L = new ArrayList(arrayList);
                    w44Var.H0.d(false);
                    ie9 adapter = w44Var.E0.getAdapter();
                    r44 r44Var2 = w44Var.A0;
                    if (adapter != r44Var2) {
                        w44Var.E0.setAdapter(r44Var2);
                    }
                    r44Var.f();
                    break;
                }
                break;
        }
    }
}
