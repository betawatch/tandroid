// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qv7 extends t2a {
    public final /* synthetic */ vv7 d;

    public qv7(vv7 vv7Var) {
        this.d = vv7Var;
    }

    @Override // t2a
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override // t2a
    public final CharSequence d() {
        vv7 vv7Var = this.d;
        zjf zjfVar = vv7Var.y0;
        int i = vv7Var.L;
        return zjfVar != null ? (CharSequence) zjfVar.a(Integer.valueOf(i)) : vv7Var.d(i);
    }
}
