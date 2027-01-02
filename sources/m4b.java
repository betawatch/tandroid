// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class m4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n4b b;

    public /* synthetic */ m4b(n4b n4bVar, byte b) {
        this.a = b;
        this.b = n4bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n4b n4bVar = this.b;
        switch (b) {
            case 0:
                o4b o4bVar = n4bVar.v;
                o4bVar.s = 0;
                o4bVar.requestLayout();
                p4b p4bVar = o4bVar.O;
                p4bVar.L(p4bVar.getWidth(), p4bVar.getHeight());
                p4bVar.requestLayout();
                break;
            case 1:
                o4b o4bVar2 = n4bVar.v;
                o4bVar2.s = 0;
                o4bVar2.requestLayout();
                p4b p4bVar2 = o4bVar2.O;
                p4bVar2.L(p4bVar2.getWidth(), p4bVar2.getHeight());
                p4bVar2.requestLayout();
                break;
            case 2:
                n4bVar.v.post(new m4b(n4bVar, (byte) 3));
                break;
            default:
                n4bVar.v.y = true;
                break;
        }
    }
}
