// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class ox6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ py6 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ String d;

    public /* synthetic */ ox6(py6 py6Var, ArrayList arrayList, String str, byte b) {
        this.a = b;
        this.b = py6Var;
        this.c = arrayList;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ArrayList arrayList = this.c;
        py6 py6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new ox6(py6Var, arrayList, str, (byte) 2));
                break;
            case 1:
                py6Var.i(str, arrayList);
                break;
            default:
                py6Var.i(str, arrayList);
                break;
        }
    }
}
