// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v4b b;
    public final /* synthetic */ long c;

    public /* synthetic */ f1b(v4b v4bVar, long j, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                v4bVar.V1(j);
                break;
            case 1:
                v4bVar.V1(j);
                break;
            case 2:
                d1b d1bVar = v4bVar.s3;
                v4bVar.w2(1, true, null);
                if (j > 0) {
                    bm.r(d1bVar);
                    bm.f3(d1bVar);
                    break;
                }
                break;
            case 3:
                v4bVar.V1(j);
                break;
            case 4:
                v4bVar.V1(j);
                break;
            case 5:
                v4bVar.R1(j);
                break;
            case 6:
                b9b b9bVar = new b9b(v4bVar.getContext(), v4bVar.H0, this.c, 10, null, new dra(v4bVar, new boolean[]{false}, (byte) 16), 0L);
                b9bVar.setOnDismissListener(new l2b(v4bVar, (byte) 0));
                b9bVar.show();
                break;
            case 7:
                v4bVar.V1(j);
                break;
            case 8:
                v4bVar.R1(j);
                break;
            case 9:
                v4bVar.V1(j);
                break;
            case 10:
                v4bVar.R1(j);
                break;
            case 11:
                v4bVar.V1(j);
                break;
            default:
                v4bVar.R1(j);
                break;
        }
    }
}
