// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s4b b;
    public final /* synthetic */ long c;

    public /* synthetic */ c1b(s4b s4bVar, long j, byte b) {
        this.a = b;
        this.b = s4bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        s4b s4bVar = this.b;
        switch (b) {
            case 0:
                s4bVar.V1(j);
                break;
            case 1:
                s4bVar.V1(j);
                break;
            case 2:
                a1b a1bVar = s4bVar.s3;
                s4bVar.w2(1, true, null);
                if (j > 0) {
                    bm.r(a1bVar);
                    bm.f3(a1bVar);
                    break;
                }
                break;
            case 3:
                s4bVar.V1(j);
                break;
            case 4:
                s4bVar.V1(j);
                break;
            case 5:
                s4bVar.R1(j);
                break;
            case 6:
                y8b y8bVar = new y8b(s4bVar.getContext(), s4bVar.H0, this.c, 10, null, new ara(s4bVar, new boolean[]{false}, (byte) 16), 0L);
                y8bVar.setOnDismissListener(new i2b(s4bVar, (byte) 0));
                y8bVar.show();
                break;
            case 7:
                s4bVar.V1(j);
                break;
            case 8:
                s4bVar.R1(j);
                break;
            case 9:
                s4bVar.V1(j);
                break;
            case 10:
                s4bVar.R1(j);
                break;
            case 11:
                s4bVar.V1(j);
                break;
            default:
                s4bVar.R1(j);
                break;
        }
    }
}
