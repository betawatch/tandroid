// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ffg extends jfi {
    public final WeakReference a;

    public ffg(gfg gfgVar) {
        this.a = new WeakReference(gfgVar);
    }

    @Override // jfi
    public final void a() {
        gfg gfgVar = (gfg) this.a.get();
        if (gfgVar == null) {
            return;
        }
        gfgVar.g();
    }
}
