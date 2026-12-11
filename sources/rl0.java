// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class rl0 extends uo6 {
    @Override // uo6
    public final void e(uo6 uo6Var) {
        if (uo6Var instanceof rl0) {
            this.b = uo6Var;
        } else {
            ih6.i("Parent of block must also be block (can not be inline)");
        }
    }
}
