// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ce implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd b;
    public final /* synthetic */ Context c;

    public /* synthetic */ ce(pd pdVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = pdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pd pdVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (pdVar != null) {
                    pdVar.dismiss();
                }
                k11.u(context, of6.M0(2131752868, null));
                break;
            case 1:
                if (pdVar != null) {
                    pdVar.dismiss();
                }
                k11.u(context, of6.M0(2131752868, null));
                break;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        pdVar.dismiss();
                        break;
                    } catch (Exception e) {
                        ue4.g(e, true);
                    }
                }
                break;
        }
    }

    public /* synthetic */ ce(pd pdVar, Context context, byte b) {
        this.a = b;
        this.b = pdVar;
        this.c = context;
    }
}
