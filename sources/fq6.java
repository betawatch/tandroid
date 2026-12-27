// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ fq6(jq6 jq6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = jq6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        jq6 jq6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = jq6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    iq6 iq6Var = (iq6) arrayList2.get(i);
                    jq6Var.a.k(iq6Var.a, iq6Var);
                }
                an.h3(new fq6(jq6Var, arrayList, (byte) 1));
                break;
            default:
                jq6Var.M.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    iq6 iq6Var2 = (iq6) arrayList.get(i2);
                    jq6Var.N.k(iq6Var2.a, iq6Var2);
                }
                jq6.q();
                q28.e().k(q28.M4, new Object[0]);
                break;
        }
    }
}
