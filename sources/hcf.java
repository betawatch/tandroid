// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hcf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ icf b;
    public final /* synthetic */ String c;

    public /* synthetic */ hcf(icf icfVar, String str, byte b) {
        this.a = b;
        this.b = icfVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        icf icfVar = this.b;
        switch (b) {
            case 0:
                icfVar.j0(str);
                break;
            default:
                if (str.equals(icfVar.f) && !icfVar.isFinishing()) {
                    icfVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
