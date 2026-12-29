// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wc7 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ nc7(wc7 wc7Var, Context context, byte b) {
        this.a = b;
        this.b = wc7Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        wc7 wc7Var = this.b;
        switch (b) {
            case 0:
                wc7Var.g0.a(false);
                nm.h3(new nc7(wc7Var, context, (byte) 1));
                break;
            default:
                if (nm.G1(context)) {
                    new dv8(43, wc7Var.g0.J, context).show();
                    break;
                }
                break;
        }
    }
}
