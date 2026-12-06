// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class di9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ mkc c;

    public /* synthetic */ di9(x4b x4bVar, boolean[] zArr, mkc mkcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = mkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mkc mkcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && mkcVar != null) {
                    zArr[0] = true;
                    mkcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0] && mkcVar != null) {
                    zArr[0] = true;
                    mkcVar.a(Boolean.TRUE);
                }
                ul.f3(new hl6((byte) 19), 220L);
                break;
            default:
                if (!zArr[0] && mkcVar != null) {
                    mkcVar.a("cancelled");
                    zArr[0] = true;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ di9(byte b, mkc mkcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = mkcVar;
    }
}
