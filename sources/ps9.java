// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ps9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ qhe c;

    public /* synthetic */ ps9(sgb sgbVar, boolean[] zArr, qhe qheVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = qheVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qhe qheVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && qheVar != null) {
                    zArr[0] = true;
                    qheVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && qheVar != null) {
                    zArr[0] = true;
                    qheVar.a(Boolean.TRUE);
                }
                an.i3(new w07((byte) 17), 220L);
                break;
            default:
                if (!zArr[0] && qheVar != null) {
                    qheVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ps9(byte b, qhe qheVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = qheVar;
    }
}
