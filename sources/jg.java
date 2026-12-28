// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk b;
    public final /* synthetic */ ze c;
    public final /* synthetic */ e d;

    public /* synthetic */ jg(pk pkVar, ze zeVar, e eVar, byte b) {
        this.a = b;
        this.b = pkVar;
        this.c = zeVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        ze zeVar = this.c;
        pk pkVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new jg(pkVar, zeVar, eVar, (byte) 1));
                break;
            default:
                qk.b0(pkVar, zeVar, eVar);
                break;
        }
    }
}
