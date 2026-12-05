// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d1a b;

    public /* synthetic */ en1(d1a d1aVar, byte b) {
        this.a = b;
        this.b = d1aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d1a d1aVar = this.b;
        switch (b) {
            case 0:
                if (!d1aVar.N) {
                    d1aVar.N = true;
                    d1aVar.a(new en1(d1aVar, (byte) 2), false);
                    d1aVar.s.invalidate();
                    break;
                }
                break;
            case 1:
                d1aVar.dismiss();
                break;
            case 2:
                d1aVar.getClass();
                pl.e3(new en1(d1aVar, (byte) 4));
                break;
            case 3:
                pl.e3(new en1(d1aVar, (byte) 5));
                break;
            case 4:
                d1aVar.c();
                break;
            default:
                d1aVar.b();
                break;
        }
    }
}
