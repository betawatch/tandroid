// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class jjb implements xn4 {
    public final /* synthetic */ bkb a;

    public jjb(bkb bkbVar) {
        this.a = bkbVar;
    }

    @Override // xn4
    public final void setInvert(float f) {
        bkb bkbVar = this.a;
        am.m3(bkbVar.n, f > 0.5f);
        am.p3(bkbVar.n, f > 0.5f);
    }

    @Override // xn4
    public final void invalidate() {
    }
}
