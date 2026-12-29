// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class mqe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pqe b;

    public /* synthetic */ mqe(pqe pqeVar, byte b) {
        this.a = b;
        this.b = pqeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        this.b.c();
    }
}
