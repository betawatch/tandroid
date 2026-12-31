// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class r09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ oud c;

    public /* synthetic */ r09(e eVar, oud oudVar, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = oudVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oud oudVar = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                eVar.presentFragment(new e3g(eVar.getCurrentAccount(), oudVar.address));
                break;
            default:
                eVar.presentFragment(new e3g(eVar.getCurrentAccount(), oudVar.address));
                break;
        }
    }
}
