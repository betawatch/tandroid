// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r24 b;

    public /* synthetic */ e04(r24 r24Var, byte b) {
        this.a = b;
        this.b = r24Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r24 r24Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                j04 j04Var = r24Var.x.R.H0;
                if (!j04Var.G) {
                    j04Var.d(true);
                    Utilities.B(new e04(r24Var, (byte) 1), new q24(r24Var, b2));
                    break;
                }
                break;
            default:
                ArrayList arrayList = r24Var.r;
                ArrayList arrayList2 = r24Var.h;
                s24 s24Var = r24Var.x;
                x24 x24Var = s24Var.R;
                if (s24Var.N == r24Var.b) {
                    arrayList2.remove(arrayList);
                    s24Var.F = r24Var.c;
                    s24Var.G = r24Var.d;
                    s24Var.H = r24Var.e;
                    s24Var.I = r24Var.f;
                    s24Var.J = arrayList2;
                    s24Var.K = r24Var.n;
                    s24Var.L = new ArrayList(arrayList);
                    x24Var.H0.d(false);
                    r99 adapter = x24Var.E0.getAdapter();
                    s24 s24Var2 = x24Var.A0;
                    if (adapter != s24Var2) {
                        x24Var.E0.setAdapter(s24Var2);
                    }
                    s24Var.f();
                    break;
                }
                break;
        }
    }
}
