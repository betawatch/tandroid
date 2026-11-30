// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class k9c implements qqa {
    public int a;
    public boolean b;
    public final /* synthetic */ l9c c;

    public k9c(l9c l9cVar) {
        this.c = l9cVar;
    }

    @Override // qqa
    public final void K(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > hl.M(20.0f)) {
            l9c l9cVar = this.c;
            if (l9cVar.n0) {
                return;
            }
            l9cVar.u0.r0 = false;
            l9cVar.n0 = true;
        }
    }
}
