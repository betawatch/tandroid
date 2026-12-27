// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class eq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq6 b;
    public final /* synthetic */ iq6 c;

    public /* synthetic */ eq6(jq6 jq6Var, iq6 iq6Var, byte b) {
        this.a = b;
        this.b = jq6Var;
        this.c = iq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iq6 iq6Var = this.c;
        jq6 jq6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = jq6Var.M;
                arrayList.remove(iq6Var);
                jq6Var.N.l(iq6Var.a);
                if (arrayList.isEmpty()) {
                    jq6.s();
                }
                q28.e().k(q28.M4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = jq6Var.M;
                arrayList2.remove(iq6Var);
                jq6Var.N.l(iq6Var.a);
                if (arrayList2.isEmpty()) {
                    jq6.s();
                }
                q28.e().k(q28.M4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = jq6Var.M;
                arrayList3.remove(iq6Var);
                jq6Var.N.l(iq6Var.a);
                if (arrayList3.isEmpty()) {
                    jq6.s();
                }
                q28.e().k(q28.M4, new Object[0]);
                break;
        }
    }
}
