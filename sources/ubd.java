// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ubd extends k9f {
    public final WeakReference a;

    public ubd(vbd vbdVar) {
        this.a = new WeakReference(vbdVar);
    }

    @Override // k9f
    public final void a() {
        vbd vbdVar = (vbd) this.a.get();
        if (vbdVar == null) {
            return;
        }
        vbdVar.g();
    }
}
