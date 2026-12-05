// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aa7 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ q97(aa7 aa7Var, Context context, byte b) {
        this.a = b;
        this.b = aa7Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        aa7 aa7Var = this.b;
        switch (b) {
            case 0:
                aa7Var.d0.a(false);
                pl.e3(new q97(aa7Var, context, (byte) 1));
                break;
            default:
                if (pl.E1(context)) {
                    new mr8(43, aa7Var.d0.G, context).show();
                    break;
                }
                break;
        }
    }
}
