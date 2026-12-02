// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hj b;
    public final /* synthetic */ hd c;
    public final /* synthetic */ e d;

    public /* synthetic */ qe(hj hjVar, hd hdVar, e eVar, byte b) {
        this.a = b;
        this.b = hjVar;
        this.c = hdVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        hd hdVar = this.c;
        hj hjVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new qe(hjVar, hdVar, eVar, (byte) 1));
                break;
            default:
                ij.b0(hjVar, hdVar, eVar);
                break;
        }
    }
}
