// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class q47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u57 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ q47(u57 u57Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = u57Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        u57 u57Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new q47(u57Var, arrayList, str, (byte) 2));
                break;
            case 1:
                u57Var.c(str, arrayList);
                break;
            default:
                u57Var.c(str, arrayList);
                break;
        }
    }
}
