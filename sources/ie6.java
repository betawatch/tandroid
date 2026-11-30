// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ie6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ me6 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ ie6(me6 me6Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = me6Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        me6 me6Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList2 = me6Var.b;
                arrayList2.addAll(arrayList);
                for (int i = 0; i < arrayList2.size(); i++) {
                    le6 le6Var = (le6) arrayList2.get(i);
                    me6Var.a.k(le6Var.a, le6Var);
                }
                gl.d3(new ie6(me6Var, arrayList, (byte) 1));
                break;
            default:
                me6Var.J.addAll(arrayList);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    le6 le6Var2 = (le6) arrayList.get(i2);
                    me6Var.K.k(le6Var2.a, le6Var2);
                }
                me6.q();
                ep7.e().k(ep7.G4, new Object[0]);
                break;
        }
    }
}
