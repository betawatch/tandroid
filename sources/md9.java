// default package

import android.app.Activity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class md9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ kqb d;
    public final /* synthetic */ y57 e;

    public /* synthetic */ md9(cv1 cv1Var, Activity activity, kqb kqbVar, y57 y57Var, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = activity;
        this.d = kqbVar;
        this.e = y57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y57 y57Var = this.e;
        kqb kqbVar = this.d;
        Activity activity = this.c;
        cv1 cv1Var = this.b;
        byte b2 = 2;
        switch (b) {
            case 0:
                e31.b0(cv1Var).c(gl.O2(sc6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 3), kqbVar)).j();
                cv1Var.Za(y57Var);
                cv1Var.bb(y57Var);
                break;
            case 1:
                e31.b0(cv1Var).c(gl.O2(sc6.M0(2131754480, null), -1, 2, new m9(activity, b2), kqbVar)).j();
                cv1Var.Za(y57Var);
                cv1Var.bb(y57Var);
                break;
            default:
                e31.b0(cv1Var).c(gl.O2(sc6.M0(2131754480, null), -1, 2, new m9(activity, (byte) 4), kqbVar)).j();
                cv1Var.Za(y57Var);
                cv1Var.bb(y57Var);
                break;
        }
    }
}
