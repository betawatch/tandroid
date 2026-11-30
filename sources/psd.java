// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class psd implements Runnable {
    public final zxd a;
    public final ewd b;

    public psd(zxd zxdVar, ewd ewdVar) {
        this.a = zxdVar;
        this.b = ewdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            ewd ewdVar = this.b;
            if (gtd.h.f(this.a, this, zxd.h(ewdVar))) {
                zxd.j(this.a);
            }
        }
    }
}
