// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class lhd implements ye0 {
    public final /* synthetic */ j65 a;

    public lhd(j65 j65Var) {
        this.a = j65Var;
    }

    @Override // ye0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        bi9 bi9Var = this.a.y;
        bi9Var.sendMessage(bi9Var.obtainMessage(1, valueOf));
    }
}
