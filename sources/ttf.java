// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ttf implements Runnable {
    public final azf a;
    public final hxf b;

    public ttf(azf azfVar, hxf hxfVar) {
        this.a = azfVar;
        this.b = hxfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            hxf hxfVar = this.b;
            if (kuf.h.f(this.a, this, azf.h(hxfVar))) {
                azf.j(this.a);
            }
        }
    }
}
