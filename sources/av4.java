// default package

import android.app.Activity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class av4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ int c;
    public final /* synthetic */ cv4 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ k0c f;

    public /* synthetic */ av4(Activity activity, int i, cv4 cv4Var, String str, k0c k0cVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = i;
        this.d = cv4Var;
        this.e = str;
        this.f = k0cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                k0c k0cVar = this.f;
                cv4 cv4Var = this.d;
                epc.g(this.b, this.c, cv4Var, this.e, cv4Var.h1, k0cVar);
                break;
            default:
                k0c k0cVar2 = this.f;
                cv4 cv4Var2 = this.d;
                epc.g(this.b, this.c, cv4Var2, this.e, cv4Var2.h1, k0cVar2);
                break;
        }
    }
}
