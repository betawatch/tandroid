// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class k7f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c8f b;

    public /* synthetic */ k7f(c8f c8fVar, byte b) {
        this.a = b;
        this.b = c8fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c8f c8fVar = this.b;
        switch (b) {
            case 0:
                if (c8fVar.i()) {
                    c8fVar.j();
                    break;
                }
                break;
            default:
                t7f t7fVar = c8fVar.N;
                t7fVar.I1(true);
                r7f r7fVar = c8fVar.y;
                r7fVar.I1(true);
                c8fVar.Q.a(true, true);
                pm.a4(r7fVar);
                pm.a4(t7fVar);
                break;
        }
    }
}
