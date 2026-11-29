// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d77 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n77 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ d77(n77 n77Var, Context context, byte b) {
        this.a = b;
        this.b = n77Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        n77 n77Var = this.b;
        switch (b) {
            case 0:
                n77Var.d0.a(false);
                hm.c3(new d77(n77Var, context, (byte) 1));
                break;
            default:
                if (hm.C1(context)) {
                    new jn8(43, n77Var.d0.G, context).show();
                    break;
                }
                break;
        }
    }
}
