// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r72 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o82 b;
    public final /* synthetic */ int c;

    public /* synthetic */ r72(o82 o82Var, int i, byte b) {
        this.a = b;
        this.b = o82Var;
        this.c = i;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        int i = this.c;
        o82 o82Var = this.b;
        switch (b) {
            case 0:
                o82Var.v0(i, (fm8) obj);
                break;
            default:
                o82Var.v0(i, new km8((String) obj));
                break;
        }
    }
}
