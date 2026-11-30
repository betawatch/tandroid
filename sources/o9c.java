// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class o9c {
    public final /* synthetic */ x9c a;
    public final /* synthetic */ aac b;

    public o9c(aac aacVar, x9c x9cVar) {
        this.b = aacVar;
        this.a = x9cVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        aac aacVar = this.b;
        q9c q9cVar = aacVar.n;
        if (z) {
            xa9 adapter = q9cVar.getAdapter();
            w8b w8bVar = aacVar.w;
            if (adapter == w8bVar) {
                return;
            } else {
                q9cVar.setAdapter(w8bVar);
            }
        } else {
            xa9 adapter2 = q9cVar.getAdapter();
            z9c z9cVar = aacVar.s;
            if (adapter2 == z9cVar) {
                return;
            } else {
                q9cVar.setAdapter(z9cVar);
            }
        }
        if (q9cVar.getAdapter().b() > 0) {
            aacVar.r.h1(0, hl.M(58.0f) + (-q9cVar.getPaddingTop()) + aacVar.F, false);
        }
    }
}
