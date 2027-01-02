// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ng implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rk b;
    public final /* synthetic */ bf c;
    public final /* synthetic */ e d;

    public /* synthetic */ ng(rk rkVar, bf bfVar, e eVar, byte b) {
        this.a = b;
        this.b = rkVar;
        this.c = bfVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        bf bfVar = this.c;
        rk rkVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new ng(rkVar, bfVar, eVar, (byte) 1));
                break;
            default:
                sk.b0(rkVar, bfVar, eVar);
                break;
        }
    }
}
