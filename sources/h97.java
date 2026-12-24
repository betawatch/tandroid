// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class h97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ei3 b;
    public final /* synthetic */ o87 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ j97 e;

    public /* synthetic */ h97(j97 j97Var, ei3 ei3Var, o87 o87Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = j97Var;
        this.b = ei3Var;
        this.c = o87Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        o87 o87Var = this.c;
        j97 j97Var = this.e;
        ei3 ei3Var = this.b;
        switch (b) {
            case 0:
                ei3Var.N0(j97Var, o87Var, arrayList);
                break;
            default:
                ei3Var.N0(j97Var, o87Var, arrayList);
                break;
        }
    }
}
