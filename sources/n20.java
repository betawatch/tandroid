// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class n20 extends Exception {
    public final int a;
    public final boolean b;

    public n20(int i, boolean z) {
        super(mob.j(i, "AudioOutput write failed: "));
        this.b = z;
        this.a = i;
    }
}
