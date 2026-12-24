// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ofa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xfa b;

    public /* synthetic */ ofa(xfa xfaVar, byte b) {
        this.a = b;
        this.b = xfaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xfa xfaVar = this.b;
        switch (b) {
            case 0:
                xfaVar.W0(false);
                break;
            case 1:
                xfaVar.W0(true);
                break;
            case 2:
                o6b o6bVar = new o6b(xfaVar.getContext(), xfaVar.P1, xfaVar.Q1, xfaVar.H0, null);
                long j = xfaVar.T1.id;
                String str = xfaVar.W1;
                o6bVar.o3 = true;
                a9b.v(o6bVar.a, false).H(j, new co9(o6bVar, str, (byte) 15));
                break;
            case 3:
                q00.X0(xfaVar.H0, xfaVar.getContext(), xfaVar.T1);
                break;
            case 4:
                new vab(xfaVar.getContext(), xfaVar.H0).show();
                break;
            default:
                xfaVar.dismiss();
                break;
        }
    }
}
