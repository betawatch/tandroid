// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv8 b;
    public final /* synthetic */ int c;

    public /* synthetic */ hv8(uv8 uv8Var, int i, byte b) {
        this.a = b;
        this.b = uv8Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        uv8 uv8Var = this.b;
        switch (b) {
            case 0:
                uv8Var.f.scrollBy(0, i);
                break;
            default:
                za zaVar = uv8Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
