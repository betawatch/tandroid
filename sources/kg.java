// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rk b;
    public final /* synthetic */ bf c;
    public final /* synthetic */ e d;

    public /* synthetic */ kg(rk rkVar, bf bfVar, e eVar, byte b) {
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
                pm.h3(new kg(rkVar, bfVar, eVar, (byte) 1));
                break;
            default:
                sk.b0(rkVar, bfVar, eVar);
                break;
        }
    }
}
