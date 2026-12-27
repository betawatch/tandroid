// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jm1 extends o71 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm1(o89 o89Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = o89Var;
    }

    @Override // o71
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((vf2) obj).z2();
                break;
            case 1:
                ((vf2) obj).z2();
                break;
            default:
                ((o89) obj).invalidateSelf();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jm1(vf2 vf2Var, vf2 vf2Var2, byte b) {
        super(vf2Var);
        this.k = b;
        this.l = vf2Var2;
    }
}
