// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class bn2 implements bg7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ fq7 e;

    public /* synthetic */ bn2(fq7 fq7Var, bf bfVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = fq7Var;
        this.b = bfVar;
        this.c = j;
        this.d = z;
    }

    @Override // bg7
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        bf bfVar = this.b;
        fq7 fq7Var = this.e;
        switch (b) {
            case 0:
                dn2 dn2Var = (dn2) fq7Var;
                bfVar.dismiss();
                if (j != 0) {
                    dn2Var.b = -j;
                    dn2Var.c = dn2Var.getMessagesController().O0(Long.valueOf(j));
                    dn2Var.g0(j2, z);
                    break;
                }
                break;
            default:
                jo2 jo2Var = (jo2) fq7Var;
                bfVar.dismiss();
                if (j != 0) {
                    jo2Var.B0(rd7.w1(jo2Var.a).O0(Long.valueOf(j)), j2, z);
                    break;
                }
                break;
        }
    }
}
