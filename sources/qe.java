// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
