// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class dl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ ubf c;

    public /* synthetic */ dl9(h7b h7bVar, boolean[] zArr, ubf ubfVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = ubfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ubf ubfVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && ubfVar != null) {
                    zArr[0] = true;
                    ubfVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && ubfVar != null) {
                    zArr[0] = true;
                    ubfVar.a(Boolean.TRUE);
                }
                nm.i3(new ln6((byte) 21), 220L);
                break;
            default:
                if (!zArr[0] && ubfVar != null) {
                    ubfVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ dl9(byte b, ubf ubfVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = ubfVar;
    }
}
