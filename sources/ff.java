// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ff implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wj b;
    public final /* synthetic */ wd c;
    public final /* synthetic */ e d;

    public /* synthetic */ ff(wj wjVar, wd wdVar, e eVar, byte b) {
        this.a = b;
        this.b = wjVar;
        this.c = wdVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        wd wdVar = this.c;
        wj wjVar = this.b;
        switch (b) {
            case 0:
                ul.e3(new ff(wjVar, wdVar, eVar, (byte) 1));
                break;
            default:
                xj.b0(wjVar, wdVar, eVar);
                break;
        }
    }
}
