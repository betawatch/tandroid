// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;

    public /* synthetic */ oi6(byte b, long j, String str) {
        this.a = b;
        this.b = str;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                long[] jArr = (long[]) qi6.j.get(str);
                if (jArr != null) {
                    jArr[1] = j;
                    break;
                }
                break;
            default:
                long[] jArr2 = (long[]) qi6.j.get(str);
                if (jArr2 != null) {
                    jArr2[0] = j;
                }
                qi6.n();
                break;
        }
    }
}
