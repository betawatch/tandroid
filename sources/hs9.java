// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hs9 implements r18 {
    public final /* synthetic */ v18 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ yvc d;

    public hs9(v18 v18Var, int i, boolean z, yvc yvcVar) {
        this.a = v18Var;
        this.b = i;
        this.c = z;
        this.d = yvcVar;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.a.n(this, v18.I3);
        it9 l0 = it9.l0(this.b, this.c);
        if (l0 != null) {
            this.d.a(l0);
        }
    }
}
