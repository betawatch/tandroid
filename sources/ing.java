// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ing implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eog b;

    public /* synthetic */ ing(eog eogVar, byte b) {
        this.a = b;
        this.b = eogVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eog eogVar = this.b;
        switch (b) {
            case 0:
                slg slgVar = eogVar.e;
                sx6 sx6Var = (sx6) slgVar.b;
                if (sx6Var == null) {
                    sx6Var = sx6.d((Context) slgVar.a);
                    slgVar.b = sx6Var;
                }
                sx6Var.h(eogVar);
                break;
            default:
                eogVar.n();
                break;
        }
    }
}
