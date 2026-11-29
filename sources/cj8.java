// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cj8 extends aq4 {
    public final bvb f;

    public cj8(cvb cvbVar) {
        super(cvbVar);
        this.f = new bvb();
    }

    @Override // aq4, cvb
    public final zub f(int i, zub zubVar, boolean z) {
        cvb cvbVar = this.e;
        zub f = cvbVar.f(i, zubVar, z);
        if (!cvbVar.m(f.c, this.f, 0L).a()) {
            f.f = true;
            return f;
        }
        Object obj = zubVar.a;
        Object obj2 = zubVar.b;
        int i2 = zubVar.c;
        long j = zubVar.d;
        long j2 = zubVar.e;
        ea eaVar = ea.c;
        f.h(obj, obj2, i2, j, j2, true);
        return f;
    }
}
