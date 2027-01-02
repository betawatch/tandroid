// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf b;
    public final /* synthetic */ Context c;

    public /* synthetic */ ig(bf bfVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = bfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bf bfVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (bfVar != null) {
                    bfVar.dismiss();
                }
                i4h.u(context, md6.M0(2131752838, null));
                break;
            case 1:
                if (bfVar != null) {
                    bfVar.dismiss();
                }
                i4h.u(context, md6.M0(2131752838, null));
                break;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        bfVar.dismiss();
                        break;
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                }
                break;
        }
    }

    public /* synthetic */ ig(bf bfVar, Context context, byte b) {
        this.a = b;
        this.b = bfVar;
        this.c = context;
    }
}
