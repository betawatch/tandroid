// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wza b;
    public final /* synthetic */ long c;

    public /* synthetic */ jwa(wza wzaVar, long j, byte b) {
        this.a = b;
        this.b = wzaVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                wzaVar.T1(j);
                break;
            case 1:
                wzaVar.T1(j);
                break;
            case 2:
                hwa hwaVar = wzaVar.o3;
                wzaVar.u2(1, true, null);
                if (j > 0) {
                    gl.r(hwaVar);
                    gl.d3(hwaVar);
                    break;
                }
                break;
            case 3:
                wzaVar.T1(j);
                break;
            case 4:
                wzaVar.T1(j);
                break;
            case 5:
                b4b b4bVar = new b4b(wzaVar.getContext(), wzaVar.H0, this.c, 10, null, new bca(wzaVar, new boolean[]{false}, (byte) 22), 0L);
                b4bVar.setOnDismissListener(new rxa(wzaVar, (byte) 0));
                b4bVar.show();
                break;
            case 6:
                wzaVar.P1(j);
                break;
            case 7:
                wzaVar.T1(j);
                break;
            case 8:
                wzaVar.P1(j);
                break;
            case 9:
                wzaVar.T1(j);
                break;
            case 10:
                wzaVar.P1(j);
                break;
            case 11:
                wzaVar.T1(j);
                break;
            default:
                wzaVar.P1(j);
                break;
        }
    }
}
