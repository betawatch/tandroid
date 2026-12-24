// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class lk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qk6 b;
    public final /* synthetic */ pk6 c;

    public /* synthetic */ lk6(qk6 qk6Var, pk6 pk6Var, byte b) {
        this.a = b;
        this.b = qk6Var;
        this.c = pk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pk6 pk6Var = this.c;
        qk6 qk6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = qk6Var.J;
                arrayList.remove(pk6Var);
                qk6Var.K.l(pk6Var.a);
                if (arrayList.isEmpty()) {
                    qk6.s();
                }
                xw7.e().k(xw7.L4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = qk6Var.J;
                arrayList2.remove(pk6Var);
                qk6Var.K.l(pk6Var.a);
                if (arrayList2.isEmpty()) {
                    qk6.s();
                }
                xw7.e().k(xw7.L4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = qk6Var.J;
                arrayList3.remove(pk6Var);
                qk6Var.K.l(pk6Var.a);
                if (arrayList3.isEmpty()) {
                    qk6.s();
                }
                xw7.e().k(xw7.L4, new Object[0]);
                break;
        }
    }
}
