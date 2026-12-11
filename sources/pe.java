// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce b;
    public final /* synthetic */ Context c;

    public /* synthetic */ pe(ce ceVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = ceVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ce ceVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (ceVar != null) {
                    ceVar.dismiss();
                }
                v11.u(context, jh6.M0(2131752870, null));
                break;
            case 1:
                if (ceVar != null) {
                    ceVar.dismiss();
                }
                v11.u(context, jh6.M0(2131752870, null));
                break;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        ceVar.dismiss();
                        break;
                    } catch (Exception e) {
                        lf4.g(e, true);
                    }
                }
                break;
        }
    }

    public /* synthetic */ pe(ce ceVar, Context context, byte b) {
        this.a = b;
        this.b = ceVar;
        this.c = context;
    }
}
