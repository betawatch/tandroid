// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class j47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n57 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ j47(n57 n57Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = n57Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        n57 n57Var = this.b;
        switch (b) {
            case 0:
                an.h3(new j47(n57Var, arrayList, str, (byte) 2));
                break;
            case 1:
                n57Var.c(str, arrayList);
                break;
            default:
                n57Var.c(str, arrayList);
                break;
        }
    }
}
