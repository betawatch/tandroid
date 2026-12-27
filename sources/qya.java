// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qya implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s1b b;

    public /* synthetic */ qya(s1b s1bVar, byte b) {
        this.a = b;
        this.b = s1bVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        tja tjaVar;
        byte b = this.a;
        s1b s1bVar = this.b;
        gpb gpbVar = (gpb) obj;
        switch (b) {
            case 0:
                s1bVar.getClass();
                tjaVar = new tja(s1bVar, gpbVar, (byte) 15);
                break;
            default:
                int[] iArr = s1b.i2;
                tjaVar = new tja(s1bVar, gpbVar, (byte) 15);
                break;
        }
        an.i3(tjaVar, 100L);
    }
}
