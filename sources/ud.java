// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ud implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd b;
    public final /* synthetic */ Context c;

    public /* synthetic */ ud(hd hdVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = hdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hd hdVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (hdVar != null) {
                    hdVar.dismiss();
                }
                y01.u(context, ue6.M0(2131752868, null));
                break;
            case 1:
                if (hdVar != null) {
                    hdVar.dismiss();
                }
                y01.u(context, ue6.M0(2131752868, null));
                break;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        hdVar.dismiss();
                        break;
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                }
                break;
        }
    }

    public /* synthetic */ ud(hd hdVar, Context context, byte b) {
        this.a = b;
        this.b = hdVar;
        this.c = context;
    }
}
