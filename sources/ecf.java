// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ecf implements gg0 {
    public final /* synthetic */ ac5 a;

    public ecf(ac5 ac5Var) {
        this.a = ac5Var;
    }

    @Override // gg0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        mp9 mp9Var = this.a.y;
        mp9Var.sendMessage(mp9Var.obtainMessage(1, valueOf));
    }
}
