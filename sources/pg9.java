// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ stb d;
    public final /* synthetic */ zo9 e;

    public /* synthetic */ pg9(e eVar, Context context, stb stbVar, zo9 zo9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = stbVar;
        this.e = zo9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zo9 zo9Var = this.e;
        stb stbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                c41.b0(eVar).c(pl.P2(qf6.M0(2131754480, null), -1, 2, new zg1(context, (byte) 11), stbVar)).j();
                pl.e3(zo9Var);
                break;
            case 1:
                c41.b0(eVar).c(pl.P2(qf6.M0(2131754480, null), -1, 2, new zg1(context, (byte) 9), stbVar)).j();
                pl.e3(zo9Var);
                break;
            default:
                c41.b0(eVar).c(pl.P2(qf6.M0(2131754480, null), -1, 2, new zg1(context, (byte) 14), stbVar)).j();
                pl.e3(zo9Var);
                break;
        }
    }
}
