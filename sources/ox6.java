// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                nm.h3(new ox6(py6Var, arrayList, str, (byte) 2));
                break;
            case 1:
                py6Var.c(str, arrayList);
                break;
            default:
                py6Var.c(str, arrayList);
                break;
        }
    }
}
