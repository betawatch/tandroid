// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class l22 implements q22 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w8d b;

    public /* synthetic */ l22(w8d w8dVar, byte b) {
        this.a = b;
        this.b = w8dVar;
    }

    @Override // q22
    public final String run() {
        x98 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        w8d w8dVar = this.b;
        switch (b) {
            case 0:
                g = x98.g();
                sb = new StringBuilder("+");
                str = w8dVar.phone;
                break;
            default:
                g = x98.g();
                sb = new StringBuilder("+");
                str = w8dVar.phone;
                break;
        }
        return dja.l(sb, str, g);
    }
}
