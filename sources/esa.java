// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class esa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fsa b;
    public final /* synthetic */ int c;

    public /* synthetic */ esa(fsa fsaVar, int i, byte b) {
        this.a = b;
        this.b = fsaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        fsa fsaVar = this.b;
        switch (b) {
            case 0:
                fsaVar.post(new esa(fsaVar, i, b2));
                break;
            default:
                if (i == fsaVar.h) {
                    fsaVar.f = false;
                    fsaVar.d = true;
                    fsaVar.b();
                    break;
                }
                break;
        }
    }
}
