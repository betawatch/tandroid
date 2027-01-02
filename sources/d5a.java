// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class d5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u6a b;
    public final /* synthetic */ a9c c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ d5a(u6a u6aVar, a9c a9cVar, boolean z, byte b) {
        this.a = b;
        this.b = u6aVar;
        this.c = a9cVar;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        a9c a9cVar = this.c;
        u6a u6aVar = this.b;
        switch (b) {
            case 0:
                u6aVar.c0(a9cVar.id);
                u6aVar.h0(a9cVar.id, z);
                break;
            case 1:
                u6aVar.c0(a9cVar.id);
                u6aVar.h0(a9cVar.id, z);
                break;
            default:
                u6aVar.f0(a9cVar, z);
                break;
        }
    }
}
