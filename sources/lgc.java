// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lgc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qgc b;

    public /* synthetic */ lgc(qgc qgcVar, byte b) {
        this.a = b;
        this.b = qgcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qgc qgcVar = this.b;
        switch (b) {
            case 0:
                new m09((e) qgcVar, 11, false).show();
                break;
            default:
                qgcVar.e.requestFocus();
                cm.H3(qgcVar.e);
                break;
        }
    }
}
