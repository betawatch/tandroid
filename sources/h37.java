// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class h37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zd3 b;
    public final /* synthetic */ o27 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ j37 e;

    public /* synthetic */ h37(j37 j37Var, zd3 zd3Var, o27 o27Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = j37Var;
        this.b = zd3Var;
        this.c = o27Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        o27 o27Var = this.c;
        j37 j37Var = this.e;
        zd3 zd3Var = this.b;
        switch (b) {
            case 0:
                zd3Var.D0(j37Var, o27Var, arrayList);
                break;
            default:
                zd3Var.D0(j37Var, o27Var, arrayList);
                break;
        }
    }
}
