// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bc9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ ave d;
    public final /* synthetic */ hf9 e;

    public /* synthetic */ bc9(e eVar, Context context, ave aveVar, hf9 hf9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = aveVar;
        this.e = hf9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hf9 hf9Var = this.e;
        ave aveVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                d41.b0(eVar).c(pm.S2(md6.M0(2131754480, null), -1, 2, new wg1(context, (byte) 11), aveVar)).j();
                pm.h3(hf9Var);
                break;
            case 1:
                d41.b0(eVar).c(pm.S2(md6.M0(2131754480, null), -1, 2, new wg1(context, (byte) 9), aveVar)).j();
                pm.h3(hf9Var);
                break;
            default:
                d41.b0(eVar).c(pm.S2(md6.M0(2131754480, null), -1, 2, new wg1(context, (byte) 14), aveVar)).j();
                pm.h3(hf9Var);
                break;
        }
    }
}
