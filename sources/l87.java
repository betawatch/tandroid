// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v87 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ l87(v87 v87Var, Context context, byte b) {
        this.a = b;
        this.b = v87Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        v87 v87Var = this.b;
        switch (b) {
            case 0:
                v87Var.d0.a(false);
                gl.d3(new l87(v87Var, context, (byte) 1));
                break;
            default:
                if (gl.D1(context)) {
                    new op8(43, v87Var.d0.G, context).show();
                    break;
                }
                break;
        }
    }
}
