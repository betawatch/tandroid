// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class d3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g3b b;

    public /* synthetic */ d3b(g3b g3bVar, byte b) {
        this.a = b;
        this.b = g3bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g3b g3bVar = this.b;
        switch (b) {
            case 0:
                g3bVar.u = false;
                g3bVar.w = true;
                jq7.f(g3bVar.c).k(jq7.G5, g3bVar, Boolean.FALSE);
                break;
            case 1:
                g3bVar.z = false;
                break;
            case 2:
                g3bVar.k.clear();
                g3bVar.d(true);
                break;
            default:
                jq7.f(g3bVar.c).k(jq7.G5, g3bVar);
                break;
        }
    }
}
