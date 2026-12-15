// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ky7 extends r7a {
    public final /* synthetic */ py7 d;

    public ky7(py7 py7Var) {
        this.d = py7Var;
    }

    @Override // r7a
    public final void c(boolean z) {
        this.d.a(!z);
    }

    @Override // r7a
    public final CharSequence d() {
        py7 py7Var = this.d;
        anc ancVar = py7Var.v0;
        int i = py7Var.I;
        return ancVar != null ? (CharSequence) ancVar.a(Integer.valueOf(i)) : py7Var.d(i);
    }
}
