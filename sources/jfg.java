// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jfg implements gf0 {
    public final /* synthetic */ j35 a;

    public jfg(j35 j35Var) {
        this.a = j35Var;
    }

    @Override // gf0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        v99 v99Var = this.a.y;
        v99Var.sendMessage(v99Var.obtainMessage(1, valueOf));
    }
}
