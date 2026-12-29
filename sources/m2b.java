// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class m2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;
    public final /* synthetic */ aid c;

    public /* synthetic */ m2b(v4b v4bVar, aid aidVar, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = aidVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aid aidVar = this.c;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                mk7.w1(v4bVar.a).d4(aidVar.updates, false);
                break;
            default:
                mk7.w1(v4bVar.a).d4(aidVar.updates, false);
                break;
        }
    }
}
