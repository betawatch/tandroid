// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ iwb d;
    public final /* synthetic */ wx9 e;

    public /* synthetic */ jj9(e eVar, Context context, iwb iwbVar, wx9 wx9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = iwbVar;
        this.e = wx9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wx9 wx9Var = this.e;
        iwb iwbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                m41.b0(eVar).c(bm.Q2(kh6.M0(2131754480, null), -1, 2, new ih1(context, (byte) 11), iwbVar)).j();
                bm.f3(wx9Var);
                break;
            case 1:
                m41.b0(eVar).c(bm.Q2(kh6.M0(2131754480, null), -1, 2, new ih1(context, (byte) 9), iwbVar)).j();
                bm.f3(wx9Var);
                break;
            default:
                m41.b0(eVar).c(bm.Q2(kh6.M0(2131754480, null), -1, 2, new ih1(context, (byte) 14), iwbVar)).j();
                bm.f3(wx9Var);
                break;
        }
    }
}
