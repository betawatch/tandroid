// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class g37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i47 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ g37(i47 i47Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = i47Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        i47 i47Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new g37(i47Var, arrayList, str, (byte) 2));
                break;
            case 1:
                i47Var.c(str, arrayList);
                break;
            default:
                i47Var.c(str, arrayList);
                break;
        }
    }
}
