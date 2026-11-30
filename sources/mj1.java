// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mj1 extends w41 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mj1(vv8 vv8Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = vv8Var;
    }

    @Override // w41
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((fc2) obj).r2();
                break;
            case 1:
                ((fc2) obj).r2();
                break;
            default:
                ((vv8) obj).invalidateSelf();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mj1(fc2 fc2Var, fc2 fc2Var2, byte b) {
        super(fc2Var);
        this.k = b;
        this.l = fc2Var2;
    }
}
