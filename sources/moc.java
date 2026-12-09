// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class moc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ vec b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ moc(vec vecVar, int i, long j) {
        this.b = vecVar;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        vec vecVar = this.b;
        switch (b) {
            case 0:
                ooc oocVar = (ooc) vecVar.c;
                String str = wkc.a;
                nc3 nc3Var = ((w84) oocVar).a.s;
                ok R = nc3Var.R((n57) nc3Var.d.e);
                nc3Var.V(R, 1018, new jc3(R, i, j));
                break;
            default:
                ooc oocVar2 = (ooc) vecVar.c;
                String str2 = wkc.a;
                nc3 nc3Var2 = ((w84) oocVar2).a.s;
                ok R2 = nc3Var2.R((n57) nc3Var2.d.e);
                nc3Var2.V(R2, 1021, new jc3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ moc(vec vecVar, long j, int i) {
        this.b = vecVar;
        this.c = j;
        this.d = i;
    }
}
