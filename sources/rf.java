// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df b;
    public final /* synthetic */ Context c;

    public /* synthetic */ rf(df dfVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = dfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        df dfVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (dfVar != null) {
                    dfVar.dismiss();
                }
                f31.u(context, oo6.M0(2131752838, null));
                break;
            case 1:
                if (dfVar != null) {
                    dfVar.dismiss();
                }
                f31.u(context, oo6.M0(2131752838, null));
                break;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        dfVar.dismiss();
                        break;
                    } catch (Exception e) {
                        lk4.g(e, true);
                    }
                }
                break;
        }
    }

    public /* synthetic */ rf(df dfVar, Context context, byte b) {
        this.a = b;
        this.b = dfVar;
        this.c = context;
    }
}
