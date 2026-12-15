// default package

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ TL_wallet.card c;

    public /* synthetic */ s49(e eVar, TL_wallet.card cardVar, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = cardVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_wallet.card cardVar = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                eVar.presentFragment(new v4d(eVar.getCurrentAccount(), cardVar.address));
                break;
            default:
                eVar.presentFragment(new v4d(eVar.getCurrentAccount(), cardVar.address));
                break;
        }
    }
}
