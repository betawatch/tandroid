// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class arb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qrb b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ arb(qrb qrbVar, int i, int i2, byte b) {
        this.a = b;
        this.b = qrbVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        qrb qrbVar = this.b;
        switch (b) {
            case 0:
                qrbVar.f(i2 + 1, i + 1);
                break;
            default:
                if (!qrbVar.i && i2 == qrbVar.h) {
                    if (qrbVar.m == i) {
                        qrbVar.m = -1;
                    }
                    qrbVar.A = false;
                    qrbVar.o();
                    break;
                }
                break;
        }
    }
}
