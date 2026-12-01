// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m9a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v9a b;

    public /* synthetic */ m9a(v9a v9aVar, byte b) {
        this.a = b;
        this.b = v9aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v9a v9aVar = this.b;
        switch (b) {
            case 0:
                v9aVar.V0(false);
                break;
            case 1:
                v9aVar.V0(true);
                break;
            case 2:
                wza wzaVar = new wza(v9aVar.getContext(), v9aVar.P1, v9aVar.Q1, v9aVar.H0, null);
                long j = v9aVar.T1.id;
                String str = v9aVar.W1;
                wzaVar.h3 = true;
                i2b.v(wzaVar.a, false).H(j, new yv9(wzaVar, str, (byte) 9));
                break;
            case 3:
                qz.W0(v9aVar.H0, v9aVar.getContext(), v9aVar.T1);
                break;
            case 4:
                new c4b(v9aVar.getContext(), v9aVar.H0).show();
                break;
            default:
                v9aVar.dismiss();
                break;
        }
    }
}
