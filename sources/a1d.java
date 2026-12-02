// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a1d implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ c1d b;
    public final /* synthetic */ b1d c;
    public final /* synthetic */ r0d d;

    public /* synthetic */ a1d(c1d c1dVar, r0d r0dVar, b1d b1dVar) {
        this.b = c1dVar;
        this.d = r0dVar;
        this.c = b1dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r0d r0dVar = this.d;
        b1d b1dVar = this.c;
        c1d c1dVar = this.b;
        switch (b) {
            case 0:
                if (r0dVar == null) {
                    if (b1dVar.e == null) {
                        c1dVar.e(b1dVar);
                        break;
                    } else {
                        c1dVar.c(b1dVar);
                        break;
                    }
                } else {
                    c1dVar.a(b1dVar, r0dVar);
                    break;
                }
            default:
                c1dVar.a(b1dVar, r0dVar);
                break;
        }
    }

    public /* synthetic */ a1d(c1d c1dVar, b1d b1dVar, r0d r0dVar) {
        this.b = c1dVar;
        this.c = b1dVar;
        this.d = r0dVar;
    }
}
