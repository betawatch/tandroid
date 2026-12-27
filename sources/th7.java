// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class th7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ di7 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ th7(di7 di7Var, Context context, byte b) {
        this.a = b;
        this.b = di7Var;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Context context = this.c;
        di7 di7Var = this.b;
        switch (b) {
            case 0:
                di7Var.g0.a(false);
                an.h3(new th7(di7Var, context, (byte) 1));
                break;
            default:
                if (an.G1(context)) {
                    new w09(43, di7Var.g0.J, context).show();
                    break;
                }
                break;
        }
    }
}
