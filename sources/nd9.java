// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nd9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ kqb d;
    public final /* synthetic */ ep9 e;

    public /* synthetic */ nd9(e eVar, Context context, kqb kqbVar, ep9 ep9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = kqbVar;
        this.e = ep9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ep9 ep9Var = this.e;
        kqb kqbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                e31.b0(eVar).c(gl.O2(sc6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 11), kqbVar)).j();
                gl.d3(ep9Var);
                break;
            case 1:
                e31.b0(eVar).c(gl.O2(sc6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 9), kqbVar)).j();
                gl.d3(ep9Var);
                break;
            default:
                e31.b0(eVar).c(gl.O2(sc6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 14), kqbVar)).j();
                gl.d3(ep9Var);
                break;
        }
    }
}
