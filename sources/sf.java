// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ik b;
    public final /* synthetic */ ie c;
    public final /* synthetic */ e d;

    public /* synthetic */ sf(ik ikVar, ie ieVar, e eVar, byte b) {
        this.a = b;
        this.b = ikVar;
        this.c = ieVar;
        this.d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        ie ieVar = this.c;
        ik ikVar = this.b;
        switch (b) {
            case 0:
                hm.c3(new sf(ikVar, ieVar, eVar, (byte) 1));
                break;
            default:
                jk.b0(ikVar, ieVar, eVar);
                break;
        }
    }
}
