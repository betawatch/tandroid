// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ foa b;
    public final /* synthetic */ int c;

    public /* synthetic */ jka(foa foaVar, int i, byte b) {
        this.a = b;
        this.b = foaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        foa foaVar = this.b;
        switch (b) {
            case 0:
                foaVar.U0(i, foaVar.m1, foaVar.y1);
                break;
            case 1:
                foaVar.n1(i, false);
                break;
            case 2:
                foaVar.o1(i);
                break;
            case 3:
                foaVar.V0(i, foaVar.m1, foaVar.y1);
                break;
            default:
                foaVar.o1(i);
                break;
        }
    }
}
