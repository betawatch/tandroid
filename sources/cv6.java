// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class cv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dw6 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ cv6(dw6 dw6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = dw6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        dw6 dw6Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new cv6(dw6Var, arrayList, str, (byte) 2));
                break;
            case 1:
                dw6Var.b(str, arrayList);
                break;
            default:
                dw6Var.b(str, arrayList);
                break;
        }
    }
}
