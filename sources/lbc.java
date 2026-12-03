// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        if (i > ol.M(20.0f)) {
            mbc mbcVar = this.c;
            if (mbcVar.r0) {
                return;
            }
            mbcVar.y0.p0 = false;
            mbcVar.r0 = true;
        }
    }
}
