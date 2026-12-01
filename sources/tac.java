// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class tac {
    public final /* synthetic */ cbc a;
    public final /* synthetic */ fbc b;

    public tac(fbc fbcVar, cbc cbcVar) {
        this.b = fbcVar;
        this.a = cbcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        fbc fbcVar = this.b;
        vac vacVar = fbcVar.n;
        if (z) {
            bc9 adapter = vacVar.getAdapter();
            aab aabVar = fbcVar.w;
            if (adapter == aabVar) {
                return;
            } else {
                vacVar.setAdapter(aabVar);
            }
        } else {
            bc9 adapter2 = vacVar.getAdapter();
            ebc ebcVar = fbcVar.s;
            if (adapter2 == ebcVar) {
                return;
            } else {
                vacVar.setAdapter(ebcVar);
            }
        }
        if (vacVar.getAdapter().b() > 0) {
            fbcVar.r.h1(0, gl.M(58.0f) + (-vacVar.getPaddingTop()) + fbcVar.F, false);
        }
    }
}
