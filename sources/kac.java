// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uac b;

    public /* synthetic */ kac(uac uacVar, byte b) {
        this.a = b;
        this.b = uacVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ob6 ob6Var;
        byte b = this.a;
        uac uacVar = this.b;
        switch (b) {
            case 0:
                uacVar.P = null;
                uacVar.j();
                break;
            default:
                long j = uacVar.b;
                if (!uacVar.d && uacVar.y > 0.0f && (ob6Var = (ob6) uacVar.r.getLayoutManager()) != null && ob6Var.M0() >= uacVar.s.c.size() - 3) {
                    if (!uacVar.i()) {
                        b9c b9cVar = mj7.s1(uacVar.a).j4;
                        long j2 = -j;
                        if (!b9cVar.e(j2)) {
                            b9cVar.o(j2);
                            break;
                        }
                    } else {
                        uacVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
