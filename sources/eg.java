// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class eg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ze b;
    public final /* synthetic */ Context c;

    public /* synthetic */ eg(ze zeVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = zeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ze zeVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (zeVar != null) {
                    zeVar.dismiss();
                }
                f21.u(context, fj6.M0(2131752838, null));
                break;
            case 1:
                if (zeVar != null) {
                    zeVar.dismiss();
                }
                f21.u(context, fj6.M0(2131752838, null));
                break;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        zeVar.dismiss();
                        break;
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                }
                break;
        }
    }

    public /* synthetic */ eg(ze zeVar, Context context, byte b) {
        this.a = b;
        this.b = zeVar;
        this.c = context;
    }
}
