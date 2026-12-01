// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w87 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ m87(w87 w87Var, Context context, byte b) {
        this.a = b;
        this.b = w87Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        w87 w87Var = this.b;
        switch (b) {
            case 0:
                w87Var.d0.a(false);
                gl.d3(new m87(w87Var, context, (byte) 1));
                break;
            default:
                if (gl.D1(context)) {
                    new np8(43, w87Var.d0.G, context).show();
                    break;
                }
                break;
        }
    }
}
