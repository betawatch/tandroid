// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                g31.u(context, qo6.M0(2131752838, null));
                break;
            case 1:
                if (dfVar != null) {
                    dfVar.dismiss();
                }
                g31.u(context, qo6.M0(2131752838, null));
                break;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        dfVar.dismiss();
                        break;
                    } catch (Exception e) {
                        mk4.g(e, true);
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
