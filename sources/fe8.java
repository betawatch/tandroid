// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ he8 b;
    public final /* synthetic */ tz c;

    public /* synthetic */ fe8(he8 he8Var, tz tzVar, byte b) {
        this.a = b;
        this.b = he8Var;
        this.c = tzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tz tzVar = this.c;
        he8 he8Var = this.b;
        switch (b) {
            case 0:
                he8Var.p(tzVar, true);
                break;
            default:
                he8Var.f.f(new fe8(he8Var, tzVar, (byte) 0));
                break;
        }
    }
}
