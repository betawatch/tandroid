// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk b;
    public final /* synthetic */ ce c;
    public final /* synthetic */ e d;

    public /* synthetic */ lf(bk bkVar, ce ceVar, e eVar, byte b) {
        this.a = b;
        this.b = bkVar;
        this.c = ceVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        ce ceVar = this.c;
        bk bkVar = this.b;
        switch (b) {
            case 0:
                am.f3(new lf(bkVar, ceVar, eVar, (byte) 1));
                break;
            default:
                ck.b0(bkVar, ceVar, eVar);
                break;
        }
    }
}
