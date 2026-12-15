// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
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
                bm.f3(new ak6(ek6Var, arrayList, (byte) 1));
                break;
            default:
                ek6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    dk6 dk6Var2 = (dk6) arrayList.get(i2);
                    ek6Var.K.k(dk6Var2.a, dk6Var2);
                }
                ek6.q();
                uv7.e().k(uv7.I4, new Object[0]);
                break;
        }
    }
}
