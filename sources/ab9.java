// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ab9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ab9(ob9 ob9Var, int i, byte b) {
        this.a = b;
        this.b = ob9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ob9 ob9Var = this.b;
        switch (b) {
            case 0:
                ob9Var.f.scrollBy(0, i);
                break;
            default:
                za zaVar = ob9Var.f;
                if (zaVar != null) {
                    zaVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
