// default package

import android.app.Activity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ int c;
    public final /* synthetic */ wz4 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ krd f;

    public /* synthetic */ uz4(Activity activity, int i, wz4 wz4Var, String str, krd krdVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = i;
        this.d = wz4Var;
        this.e = str;
        this.f = krdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                krd krdVar = this.f;
                wz4 wz4Var = this.d;
                tge.g(this.b, this.c, wz4Var, this.e, wz4Var.k1, krdVar);
                break;
            default:
                krd krdVar2 = this.f;
                wz4 wz4Var2 = this.d;
                tge.g(this.b, this.c, wz4Var2, this.e, wz4Var2.k1, krdVar2);
                break;
        }
    }
}
