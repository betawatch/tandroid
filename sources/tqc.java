// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tqc implements h6b {
    public int a;
    public boolean b;
    public final /* synthetic */ uqc c;

    public tqc(uqc uqcVar) {
        this.c = uqcVar;
    }

    @Override // h6b
    public final void Q(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > cn.M(20.0f)) {
            uqc uqcVar = this.c;
            if (uqcVar.b0) {
                return;
            }
            uqcVar.i0.s0 = false;
            uqcVar.b0 = true;
        }
    }
}
