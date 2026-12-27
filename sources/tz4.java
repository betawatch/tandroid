// default package

import android.app.Activity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ int c;
    public final /* synthetic */ vz4 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ bqd f;

    public /* synthetic */ tz4(Activity activity, int i, vz4 vz4Var, String str, bqd bqdVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = i;
        this.d = vz4Var;
        this.e = str;
        this.f = bqdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                bqd bqdVar = this.f;
                vz4 vz4Var = this.d;
                gfe.g(this.b, this.c, vz4Var, this.e, vz4Var.k1, bqdVar);
                break;
            default:
                bqd bqdVar2 = this.f;
                vz4 vz4Var2 = this.d;
                gfe.g(this.b, this.c, vz4Var2, this.e, vz4Var2.k1, bqdVar2);
                break;
        }
    }
}
