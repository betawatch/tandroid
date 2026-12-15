// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ de b;
    public final /* synthetic */ Context c;

    public /* synthetic */ qe(de deVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = deVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        de deVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (deVar != null) {
                    deVar.dismiss();
                }
                v11.u(context, ii6.M0(2131752870, null));
                break;
            case 1:
                if (deVar != null) {
                    deVar.dismiss();
                }
                v11.u(context, ii6.M0(2131752870, null));
                break;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        deVar.dismiss();
                        break;
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                }
                break;
        }
    }

    public /* synthetic */ qe(de deVar, Context context, byte b) {
        this.a = b;
        this.b = deVar;
        this.c = context;
    }
}
