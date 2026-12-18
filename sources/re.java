// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class re implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ee b;
    public final /* synthetic */ Context c;

    public /* synthetic */ re(ee eeVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = eeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ee eeVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (eeVar != null) {
                    eeVar.dismiss();
                }
                l21.u(context, on6.M0(2131752870, null));
                break;
            case 1:
                if (eeVar != null) {
                    eeVar.dismiss();
                }
                l21.u(context, on6.M0(2131752870, null));
                break;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        eeVar.dismiss();
                        break;
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                }
                break;
        }
    }

    public /* synthetic */ re(ee eeVar, Context context, byte b) {
        this.a = b;
        this.b = eeVar;
        this.c = context;
    }
}
