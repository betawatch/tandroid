// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t04 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ t04(Object obj, float f, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        float f = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                d24 d24Var = ((u04) obj).J;
                try {
                    j66 j66Var = new j66(d24Var.T.getContext(), 0, f);
                    j66Var.a = i;
                    d24Var.U.v0(j66Var);
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            default:
                d1a d1aVar = (d1a) obj;
                try {
                    j66 j66Var2 = new j66(d1aVar.l0.getContext(), 0, f);
                    j66Var2.a = i;
                    d1aVar.v0.v0(j66Var2);
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                }
        }
    }
}
