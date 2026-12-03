// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class og9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ rtb d;
    public final /* synthetic */ zo9 e;

    public /* synthetic */ og9(e eVar, Context context, rtb rtbVar, zo9 zo9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = rtbVar;
        this.e = zo9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zo9 zo9Var = this.e;
        rtb rtbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                b41.b0(eVar).c(ol.O2(of6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 11), rtbVar)).j();
                ol.d3(zo9Var);
                break;
            case 1:
                b41.b0(eVar).c(ol.O2(of6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 9), rtbVar)).j();
                ol.d3(zo9Var);
                break;
            default:
                b41.b0(eVar).c(ol.O2(of6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 14), rtbVar)).j();
                ol.d3(zo9Var);
                break;
        }
    }
}
