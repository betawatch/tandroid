// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class asd implements jf0 {
    public final /* synthetic */ za5 a;

    public asd(za5 za5Var) {
        this.a = za5Var;
    }

    @Override // jf0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        yo9 yo9Var = this.a.y;
        yo9Var.sendMessage(yo9Var.obtainMessage(1, valueOf));
    }
}
