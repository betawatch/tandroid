// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jja b;

    public /* synthetic */ eia(jja jjaVar, byte b) {
        this.a = b;
        this.b = jjaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jja jjaVar = this.b;
        switch (b) {
            case 0:
                jjaVar.r2 = true;
                ps4 ps4Var = jjaVar.p2;
                ps4Var.r.setText("");
                gl.F3(ps4Var.r);
                break;
            default:
                wj6 wj6Var = new wj6((byte) 24);
                if (!jjaVar.d) {
                    wj6Var.run();
                    break;
                } else {
                    ps4 ps4Var2 = jjaVar.p2;
                    if (ps4Var2 != null) {
                        gl.u1(ps4Var2.r);
                    }
                    gl.e3(wj6Var, 300L);
                    break;
                }
        }
    }
}
