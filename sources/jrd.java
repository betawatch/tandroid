// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jrd extends xrd {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jrd(krd krdVar, krd krdVar2) {
        super(krdVar2);
        this.c = krdVar;
    }

    @Override // xrd
    public final void a() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((krd) obj).q(1);
                break;
            default:
                ((bi0) obj).a(new sw2(16, null, null));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jrd(nrd nrdVar, wrd wrdVar, bi0 bi0Var) {
        super(wrdVar);
        this.c = bi0Var;
    }
}
