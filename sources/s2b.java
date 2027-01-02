// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class s2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o3b b;

    public /* synthetic */ s2b(o3b o3bVar, byte b) {
        this.a = b;
        this.b = o3bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o3b o3bVar = this.b;
        switch (b) {
            case 0:
                o3bVar.s = true;
                o3bVar.l.edit().putBoolean("read_loaded", true).apply();
                break;
            case 1:
            default:
                o3bVar.R = false;
                o3bVar.S = null;
                break;
        }
    }
}
