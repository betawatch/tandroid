// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class lkd extends dkd {
    public final WeakReference c;

    public lkd(nkd nkdVar) {
        super((byte) 1);
        this.c = new WeakReference(nkdVar);
    }

    @Override // dkd
    public final void U(gmd gmdVar) {
        nkd nkdVar = (nkd) this.c.get();
        if (nkdVar == null) {
            return;
        }
        jkd jkdVar = new jkd(this, nkdVar, nkdVar, gmdVar);
        okd okdVar = nkdVar.a.e;
        okdVar.sendMessage(okdVar.obtainMessage(1, jkdVar));
    }
}
