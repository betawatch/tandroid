// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ho3 b;
    public final /* synthetic */ String c;

    public /* synthetic */ bo3(ho3 ho3Var, String str, byte b) {
        this.a = b;
        this.b = ho3Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ho3 ho3Var = this.b;
        switch (b) {
            case 0:
                ho3Var.D(str);
                break;
            default:
                ho3Var.L = str;
                gn3 gn3Var = new gn3(w8c.z0(w8c.E0(str, null, null)), 0L, null, false);
                gn3Var.e = str;
                gn3Var.f = R.drawable.outline_ai_translate2;
                ho3Var.c(gn3Var);
                break;
        }
    }
}
