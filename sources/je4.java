// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class je4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ le4 b;
    public final /* synthetic */ int[] c;

    public /* synthetic */ je4(le4 le4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = le4Var;
        this.c = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        le4 le4Var = this.b;
        switch (b) {
            case 0:
                le4Var.q.add(Integer.valueOf(iArr[0]));
                break;
            default:
                le4Var.q.remove(Integer.valueOf(iArr[0]));
                break;
        }
    }
}
