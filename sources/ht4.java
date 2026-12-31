// default package

import android.app.Activity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ht4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ int c;
    public final /* synthetic */ jt4 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ wue f;

    public /* synthetic */ ht4(Activity activity, int i, jt4 jt4Var, String str, wue wueVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = i;
        this.d = jt4Var;
        this.e = str;
        this.f = wueVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                wue wueVar = this.f;
                jt4 jt4Var = this.d;
                bjf.g(this.b, this.c, jt4Var, this.e, jt4Var.k1, wueVar);
                break;
            default:
                wue wueVar2 = this.f;
                jt4 jt4Var2 = this.d;
                bjf.g(this.b, this.c, jt4Var2, this.e, jt4Var2.k1, wueVar2);
                break;
        }
    }
}
