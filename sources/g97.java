// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q97 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ g97(q97 q97Var, Context context, byte b) {
        this.a = b;
        this.b = q97Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        q97 q97Var = this.b;
        switch (b) {
            case 0:
                q97Var.d0.a(false);
                pl.e3(new g97(q97Var, context, (byte) 1));
                break;
            default:
                if (pl.E1(context)) {
                    new dq8(43, q97Var.d0.G, context).show();
                    break;
                }
                break;
        }
    }
}
