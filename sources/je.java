// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class je implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wd b;
    public final /* synthetic */ Context c;

    public /* synthetic */ je(wd wdVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = wdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wd wdVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (wdVar != null) {
                    wdVar.dismiss();
                }
                q11.u(context, fg6.M0(2131752869, null));
                break;
            case 1:
                if (wdVar != null) {
                    wdVar.dismiss();
                }
                q11.u(context, fg6.M0(2131752869, null));
                break;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        wdVar.dismiss();
                        break;
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                }
                break;
        }
    }

    public /* synthetic */ je(wd wdVar, Context context, byte b) {
        this.a = b;
        this.b = wdVar;
        this.c = context;
    }
}
