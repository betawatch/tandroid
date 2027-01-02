// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class q98 implements fq7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ xjf b;
    public final /* synthetic */ fq7[] c;

    public q98(int i, xjf xjfVar, fq7[] fq7VarArr) {
        this.a = i;
        this.b = xjfVar;
        this.c = fq7VarArr;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.y5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                xjf xjfVar = this.b;
                if (xjfVar != null) {
                    xjfVar.a(iArr);
                }
                jq7.e().n(this.c[0], i3);
            }
        }
    }
}
