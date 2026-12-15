// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bhd extends tgd {
    public final WeakReference c;

    public bhd(dhd dhdVar) {
        super((byte) 1);
        this.c = new WeakReference(dhdVar);
    }

    @Override // tgd
    public final void U(wid widVar) {
        dhd dhdVar = (dhd) this.c.get();
        if (dhdVar == null) {
            return;
        }
        zgd zgdVar = new zgd(this, dhdVar, dhdVar, widVar);
        ehd ehdVar = dhdVar.a.e;
        ehdVar.sendMessage(ehdVar.obtainMessage(1, zgdVar));
    }
}
