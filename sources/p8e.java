// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p8e {
    public final /* synthetic */ y8e a;
    public final /* synthetic */ b9e b;

    public p8e(b9e b9eVar, y8e y8eVar) {
        this.b = b9eVar;
        this.a = y8eVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        b9e b9eVar = this.b;
        r8e r8eVar = b9eVar.n;
        if (z) {
            un9 adapter = r8eVar.getAdapter();
            jnb jnbVar = b9eVar.w;
            if (adapter == jnbVar) {
                return;
            } else {
                r8eVar.setAdapter(jnbVar);
            }
        } else {
            un9 adapter2 = r8eVar.getAdapter();
            a9e a9eVar = b9eVar.s;
            if (adapter2 == a9eVar) {
                return;
            } else {
                r8eVar.setAdapter(a9eVar);
            }
        }
        if (r8eVar.getAdapter().b() > 0) {
            b9eVar.r.h1(0, an.M(58.0f) + (-r8eVar.getPaddingTop()) + b9eVar.I, false);
        }
    }
}
