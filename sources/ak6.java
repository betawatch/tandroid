// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ak6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ek6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ ak6(ek6 ek6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ek6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        ek6 ek6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = ek6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    dk6 dk6Var = (dk6) arrayList2.get(i);
                    ek6Var.a.k(dk6Var.a, dk6Var);
                }
                nm.h3(new ak6(ek6Var, arrayList, (byte) 1));
                break;
            default:
                ek6Var.M.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    dk6 dk6Var2 = (dk6) arrayList.get(i2);
                    ek6Var.N.k(dk6Var2.a, dk6Var2);
                }
                ek6.q();
                yv7.e().k(yv7.M4, new Object[0]);
                break;
        }
    }
}
