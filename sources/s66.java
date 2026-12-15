// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s66 implements qb8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pda b;

    public /* synthetic */ s66(pda pdaVar, byte b) {
        this.a = b;
        this.b = pdaVar;
    }

    @Override // qb8
    public final void c(int i) {
        byte b = this.a;
        pda pdaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                if (i == 1) {
                    pdaVar.run();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    pdaVar.run();
                    break;
                }
                break;
        }
    }
}
