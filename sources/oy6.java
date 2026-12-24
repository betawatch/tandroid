// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class oy6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz6 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ oy6(rz6 rz6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = rz6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        rz6 rz6Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new oy6(rz6Var, arrayList, str, (byte) 2));
                break;
            case 1:
                rz6Var.c(str, arrayList);
                break;
            default:
                rz6Var.c(str, arrayList);
                break;
        }
    }
}
