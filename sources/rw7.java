// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rw7 extends v5a {
    public final /* synthetic */ ww7 d;

    public rw7(ww7 ww7Var) {
        this.d = ww7Var;
    }

    @Override // v5a
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override // v5a
    public final CharSequence d() {
        ww7 ww7Var = this.d;
        nkc nkcVar = ww7Var.v0;
        int i = ww7Var.I;
        return nkcVar != null ? (CharSequence) nkcVar.a(Integer.valueOf(i)) : ww7Var.d(i);
    }
}
