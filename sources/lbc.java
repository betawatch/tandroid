// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
