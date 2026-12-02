// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ stb d;
    public final /* synthetic */ ap9 e;

    public /* synthetic */ pg9(e eVar, Context context, stb stbVar, ap9 ap9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = stbVar;
        this.e = ap9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ap9 ap9Var = this.e;
        stb stbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                b41.b0(eVar).c(ol.O2(pf6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 11), stbVar)).j();
                ol.d3(ap9Var);
                break;
            case 1:
                b41.b0(eVar).c(ol.O2(pf6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 9), stbVar)).j();
                ol.d3(ap9Var);
                break;
            default:
                b41.b0(eVar).c(ol.O2(pf6.M0(2131754480, null), -1, 2, new yg1(context, (byte) 14), stbVar)).j();
                ol.d3(ap9Var);
                break;
        }
    }
}
