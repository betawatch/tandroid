// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ix8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ tud c;

    public /* synthetic */ ix8(e eVar, tud tudVar, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = tudVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tud tudVar = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                eVar.presentFragment(new b3g(eVar.getCurrentAccount(), tudVar.address));
                break;
            default:
                eVar.presentFragment(new b3g(eVar.getCurrentAccount(), tudVar.address));
                break;
        }
    }
}
