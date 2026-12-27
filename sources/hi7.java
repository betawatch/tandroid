// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ri7 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ hi7(ri7 ri7Var, Context context, byte b) {
        this.a = b;
        this.b = ri7Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        ri7 ri7Var = this.b;
        switch (b) {
            case 0:
                ri7Var.g0.a(false);
                an.h3(new hi7(ri7Var, context, (byte) 1));
                break;
            default:
                if (an.G1(context)) {
                    new w19(43, ri7Var.g0.J, context).show();
                    break;
                }
                break;
        }
    }
}
