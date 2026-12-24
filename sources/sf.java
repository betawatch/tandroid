// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef b;
    public final /* synthetic */ Context c;

    public /* synthetic */ sf(ef efVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = efVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ef efVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (efVar != null) {
                    efVar.dismiss();
                }
                m31.u(context, xo6.M0(2131752838, null));
                break;
            case 1:
                if (efVar != null) {
                    efVar.dismiss();
                }
                m31.u(context, xo6.M0(2131752838, null));
                break;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        efVar.dismiss();
                        break;
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                }
                break;
        }
    }

    public /* synthetic */ sf(ef efVar, Context context, byte b) {
        this.a = b;
        this.b = efVar;
        this.c = context;
    }
}
