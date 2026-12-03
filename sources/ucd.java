// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ucd extends laf {
    public final WeakReference a;

    public ucd(vcd vcdVar) {
        this.a = new WeakReference(vcdVar);
    }

    @Override // laf
    public final void a() {
        vcd vcdVar = (vcd) this.a.get();
        if (vcdVar == null) {
            return;
        }
        vcdVar.h();
    }
}
