// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ak8 extends aq4 {
    public final wvb f;

    public ak8(xvb xvbVar) {
        super(xvbVar);
        this.f = new wvb();
    }

    @Override // aq4, xvb
    public final uvb f(int i, uvb uvbVar, boolean z) {
        xvb xvbVar = this.e;
        uvb f = xvbVar.f(i, uvbVar, z);
        if (!xvbVar.m(f.c, this.f, 0L).a()) {
            f.f = true;
            return f;
        }
        Object obj = uvbVar.a;
        Object obj2 = uvbVar.b;
        int i2 = uvbVar.c;
        long j = uvbVar.d;
        long j2 = uvbVar.e;
        ea eaVar = ea.c;
        f.h(obj, obj2, i2, j, j2, true);
        return f;
    }
}
