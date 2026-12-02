// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class dv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ew6 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ dv6(ew6 ew6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = ew6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        ew6 ew6Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new dv6(ew6Var, arrayList, str, (byte) 2));
                break;
            case 1:
                ew6Var.b(str, arrayList);
                break;
            default:
                ew6Var.b(str, arrayList);
                break;
        }
    }
}
