// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ecg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ adg b;

    public /* synthetic */ ecg(adg adgVar, byte b) {
        this.a = b;
        this.b = adgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        adg adgVar = this.b;
        switch (b) {
            case 0:
                ck9 ck9Var = adgVar.e;
                q27 q27Var = (q27) ck9Var.c;
                if (q27Var == null) {
                    q27Var = q27.d((Context) ck9Var.b);
                    ck9Var.c = q27Var;
                }
                q27Var.h(adgVar);
                break;
            default:
                adgVar.n();
                break;
        }
    }
}
