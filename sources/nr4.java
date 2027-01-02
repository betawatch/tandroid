// default package

import android.app.Activity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nr4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ int c;
    public final /* synthetic */ pr4 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ ave f;

    public /* synthetic */ nr4(Activity activity, int i, pr4 pr4Var, String str, ave aveVar, byte b) {
        this.a = b;
        this.b = activity;
        this.c = i;
        this.d = pr4Var;
        this.e = str;
        this.f = aveVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ave aveVar = this.f;
                pr4 pr4Var = this.d;
                ajf.g(this.b, this.c, pr4Var, this.e, pr4Var.k1, aveVar);
                break;
            default:
                ave aveVar2 = this.f;
                pr4 pr4Var2 = this.d;
                ajf.g(this.b, this.c, pr4Var2, this.e, pr4Var2.k1, aveVar2);
                break;
        }
    }
}
