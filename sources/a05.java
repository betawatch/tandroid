// default package

import android.app.Activity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ int c;
    public final /* synthetic */ c05 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ h8c f;

    public /* synthetic */ a05(Activity activity, int i, c05 c05Var, String str, h8c h8cVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = i;
        this.d = c05Var;
        this.e = str;
        this.f = h8cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                h8c h8cVar = this.f;
                c05 c05Var = this.d;
                nxc.g(this.b, this.c, c05Var, this.e, c05Var.k1, h8cVar);
                break;
            default:
                h8c h8cVar2 = this.f;
                c05 c05Var2 = this.d;
                nxc.g(this.b, this.c, c05Var2, this.e, c05Var2.k1, h8cVar2);
                break;
        }
    }
}
