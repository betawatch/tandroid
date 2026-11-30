// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class lhd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hid b;

    public /* synthetic */ lhd(hid hidVar, byte b) {
        this.a = b;
        this.b = hidVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hid hidVar = this.b;
        switch (b) {
            case 0:
                z9b z9bVar = hidVar.e;
                px6 px6Var = (px6) z9bVar.c;
                if (px6Var == null) {
                    px6Var = px6.d((Context) z9bVar.b);
                    z9bVar.c = px6Var;
                }
                px6Var.h(hidVar);
                break;
            default:
                hidVar.n();
                break;
        }
    }
}
