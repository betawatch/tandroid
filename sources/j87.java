// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class j87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s87 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ j87(s87 s87Var, Context context, byte b) {
        this.a = b;
        this.b = s87Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        s87 s87Var = this.b;
        switch (b) {
            case 0:
                s87Var.g0.a(false);
                pm.h3(new j87(s87Var, context, (byte) 1));
                break;
            default:
                if (pm.G1(context)) {
                    new gq8(43, s87Var.g0.J, context).show();
                    break;
                }
                break;
        }
    }
}
