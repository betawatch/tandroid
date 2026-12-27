// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u4e implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m5e b;

    public /* synthetic */ u4e(m5e m5eVar, byte b) {
        this.a = b;
        this.b = m5eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m5e m5eVar = this.b;
        switch (b) {
            case 0:
                if (m5eVar.i()) {
                    m5eVar.j();
                    break;
                }
                break;
            default:
                c5e c5eVar = m5eVar.N;
                c5eVar.I1(true);
                a5e a5eVar = m5eVar.y;
                a5eVar.I1(true);
                m5eVar.Q.a(true, true);
                an.a4(a5eVar);
                an.a4(c5eVar);
                break;
        }
    }
}
