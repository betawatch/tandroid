// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r8c {
    public final /* synthetic */ a9c a;
    public final /* synthetic */ e9c b;

    public r8c(e9c e9cVar, a9c a9cVar) {
        this.b = e9cVar;
        this.a = a9cVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        e9c e9cVar = this.b;
        t8c t8cVar = e9cVar.n;
        if (z) {
            aa9 adapter = t8cVar.getAdapter();
            w7b w7bVar = e9cVar.w;
            if (adapter == w7bVar) {
                return;
            } else {
                t8cVar.setAdapter(w7bVar);
            }
        } else {
            aa9 adapter2 = t8cVar.getAdapter();
            d9c d9cVar = e9cVar.s;
            if (adapter2 == d9cVar) {
                return;
            } else {
                t8cVar.setAdapter(d9cVar);
            }
        }
        if (t8cVar.getAdapter().b() > 0) {
            e9cVar.r.h1(0, hm.L(58.0f) + (-t8cVar.getPaddingTop()) + e9cVar.F, false);
        }
    }
}
