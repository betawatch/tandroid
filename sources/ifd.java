// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ifd implements xe0 {
    public final /* synthetic */ q55 a;

    public ifd(q55 q55Var) {
        this.a = q55Var;
    }

    @Override // xe0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        vg9 vg9Var = this.a.y;
        vg9Var.sendMessage(vg9Var.obtainMessage(1, valueOf));
    }
}
