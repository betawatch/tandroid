// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class lbc implements osa {
    public int a;
    public boolean b;
    public final /* synthetic */ mbc c;

    public lbc(mbc mbcVar) {
        this.c = mbcVar;
    }

    @Override // osa
    public final void M(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > pl.M(20.0f)) {
            mbc mbcVar = this.c;
            if (mbcVar.r0) {
                return;
            }
            mbcVar.y0.p0 = false;
            mbcVar.r0 = true;
        }
    }
}
