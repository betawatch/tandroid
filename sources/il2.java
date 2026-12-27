// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class il2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl2 b;

    public /* synthetic */ il2(jl2 jl2Var, byte b) {
        this.a = b;
        this.b = jl2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jl2 jl2Var = this.b;
        switch (b) {
            case 0:
                za zaVar = jl2Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
            default:
                za zaVar2 = jl2Var.a;
                if (zaVar2 != null) {
                    zaVar2.j3.O(true);
                    break;
                }
                break;
        }
    }
}
