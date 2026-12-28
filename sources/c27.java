// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class c27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd3 b;
    public final /* synthetic */ j17 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ e27 e;

    public /* synthetic */ c27(e27 e27Var, yd3 yd3Var, j17 j17Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = e27Var;
        this.b = yd3Var;
        this.c = j17Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        j17 j17Var = this.c;
        e27 e27Var = this.e;
        yd3 yd3Var = this.b;
        switch (b) {
            case 0:
                yd3Var.w0(e27Var, j17Var, arrayList);
                break;
            default:
                yd3Var.w0(e27Var, j17Var, arrayList);
                break;
        }
    }
}
