// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class de implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qd b;
    public final /* synthetic */ Context c;

    public /* synthetic */ de(qd qdVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = qdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qd qdVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (qdVar != null) {
                    qdVar.dismiss();
                }
                l11.u(context, qf6.M0(2131752868, null));
                break;
            case 1:
                if (qdVar != null) {
                    qdVar.dismiss();
                }
                l11.u(context, qf6.M0(2131752868, null));
                break;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        qdVar.dismiss();
                        break;
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                }
                break;
        }
    }

    public /* synthetic */ de(qd qdVar, Context context, byte b) {
        this.a = b;
        this.b = qdVar;
        this.c = context;
    }
}
