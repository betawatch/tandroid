// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class m87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ al3 b;
    public final /* synthetic */ t77 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ o87 e;

    public /* synthetic */ m87(o87 o87Var, al3 al3Var, t77 t77Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = o87Var;
        this.b = al3Var;
        this.c = t77Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        t77 t77Var = this.c;
        o87 o87Var = this.e;
        al3 al3Var = this.b;
        switch (b) {
            case 0:
                al3Var.D(o87Var, t77Var, arrayList);
                break;
            default:
                al3Var.D(o87Var, t77Var, arrayList);
                break;
        }
    }
}
