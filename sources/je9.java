// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class je9 extends yr5 {
    public static final je9 n;
    public final transient ev7 e;
    public final transient int f;
    public transient xr5 h;

    static {
        ev7 ev7Var = new ev7();
        ev7Var.d(3);
        n = new je9(ev7Var);
    }

    public je9(ev7 ev7Var) {
        this.e = ev7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = ev7Var.c;
            if (i >= i2) {
                this.f = wve.d(j);
                return;
            } else {
                y1f.j(i, i2);
                j += ev7Var.b[i];
                i++;
            }
        }
    }

    @Override // ir5
    public final boolean m() {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
