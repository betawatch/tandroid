// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ bqd d;
    public final /* synthetic */ wz9 e;

    public /* synthetic */ sr9(e eVar, Context context, bqd bqdVar, wz9 wz9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = bqdVar;
        this.e = wz9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wz9 wz9Var = this.e;
        bqd bqdVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                w51.b0(eVar).c(an.S2(oo6.M0(2131754480, null), -1, 2, new bj1(context, (byte) 11), bqdVar)).j();
                an.h3(wz9Var);
                break;
            case 1:
                w51.b0(eVar).c(an.S2(oo6.M0(2131754480, null), -1, 2, new bj1(context, (byte) 9), bqdVar)).j();
                an.h3(wz9Var);
                break;
            default:
                w51.b0(eVar).c(an.S2(oo6.M0(2131754480, null), -1, 2, new bj1(context, (byte) 14), bqdVar)).j();
                an.h3(wz9Var);
                break;
        }
    }
}
