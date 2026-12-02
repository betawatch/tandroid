// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class lk1 extends t51 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk1(qx8 qx8Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = qx8Var;
    }

    @Override // t51
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((ld2) obj).r2();
                break;
            case 1:
                ((ld2) obj).r2();
                break;
            default:
                ((qx8) obj).invalidateSelf();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lk1(ld2 ld2Var, ld2 ld2Var2, byte b) {
        super(ld2Var);
        this.k = b;
        this.l = ld2Var2;
    }
}
