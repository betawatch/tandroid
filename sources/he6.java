// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class he6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ me6 b;
    public final /* synthetic */ le6 c;

    public /* synthetic */ he6(me6 me6Var, le6 le6Var, byte b) {
        this.a = b;
        this.b = me6Var;
        this.c = le6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        le6 le6Var = this.c;
        me6 me6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = me6Var.J;
                arrayList.remove(le6Var);
                me6Var.K.l(le6Var.a);
                if (arrayList.isEmpty()) {
                    me6.s();
                }
                ep7.e().k(ep7.G4, new Object[0]);
                break;
            case 1:
                ArrayList arrayList2 = me6Var.J;
                arrayList2.remove(le6Var);
                me6Var.K.l(le6Var.a);
                if (arrayList2.isEmpty()) {
                    me6.s();
                }
                ep7.e().k(ep7.G4, new Object[0]);
                break;
            default:
                ArrayList arrayList3 = me6Var.J;
                arrayList3.remove(le6Var);
                me6Var.K.l(le6Var.a);
                if (arrayList3.isEmpty()) {
                    me6.s();
                }
                ep7.e().k(ep7.G4, new Object[0]);
                break;
        }
    }
}
