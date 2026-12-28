// default package

import android.app.Activity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ int c;
    public final /* synthetic */ wv4 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ wie f;

    public /* synthetic */ uv4(Activity activity, int i, wv4 wv4Var, String str, wie wieVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = i;
        this.d = wv4Var;
        this.e = str;
        this.f = wieVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                wie wieVar = this.f;
                wv4 wv4Var = this.d;
                f7f.g(this.b, this.c, wv4Var, this.e, wv4Var.k1, wieVar);
                break;
            default:
                wie wieVar2 = this.f;
                wv4 wv4Var2 = this.d;
                f7f.g(this.b, this.c, wv4Var2, this.e, wv4Var2.k1, wieVar2);
                break;
        }
    }
}
