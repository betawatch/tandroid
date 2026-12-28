// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                e21.u(context, ki6.M0(2131752838, null));
                break;
            case 1:
                if (zeVar != null) {
                    zeVar.dismiss();
                }
                e21.u(context, ki6.M0(2131752838, null));
                break;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        zeVar.dismiss();
                        break;
                    } catch (Exception e) {
                        tg4.g(e, true);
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
