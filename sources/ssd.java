// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ssd extends ksd {
    public final WeakReference c;

    public ssd(usd usdVar) {
        super((byte) 1);
        this.c = new WeakReference(usdVar);
    }

    @Override // ksd
    public final void U(nud nudVar) {
        usd usdVar = (usd) this.c.get();
        if (usdVar == null) {
            return;
        }
        qsd qsdVar = new qsd(this, usdVar, usdVar, nudVar);
        vsd vsdVar = usdVar.a.e;
        vsdVar.sendMessage(vsdVar.obtainMessage(1, qsdVar));
    }
}
