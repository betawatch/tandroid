// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mj1 extends w41 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj1(mu8 mu8Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = mu8Var;
    }

    @Override // w41
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((ec2) obj).r2();
                break;
            case 1:
                ((ec2) obj).r2();
                break;
            default:
                ((mu8) obj).invalidateSelf();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mj1(ec2 ec2Var, ec2 ec2Var2, byte b) {
        super(ec2Var);
        this.k = b;
        this.l = ec2Var2;
    }
}
