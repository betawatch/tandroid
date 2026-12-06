// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fi9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ nvb d;
    public final /* synthetic */ si9 e;

    public /* synthetic */ fi9(e eVar, Context context, nvb nvbVar, si9 si9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = nvbVar;
        this.e = si9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        si9 si9Var = this.e;
        nvb nvbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                h41.b0(eVar).c(ul.P2(fg6.M0(2131754480, null), -1, 2, new eh1(context, (byte) 11), nvbVar)).j();
                ul.e3(si9Var);
                break;
            case 1:
                h41.b0(eVar).c(ul.P2(fg6.M0(2131754480, null), -1, 2, new eh1(context, (byte) 9), nvbVar)).j();
                ul.e3(si9Var);
                break;
            default:
                h41.b0(eVar).c(ul.P2(fg6.M0(2131754480, null), -1, 2, new eh1(context, (byte) 14), nvbVar)).j();
                ul.e3(si9Var);
                break;
        }
    }
}
