// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tk1 extends e61 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk1(f09 f09Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = f09Var;
    }

    @Override // e61
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((td2) obj).t2();
                break;
            case 1:
                ((td2) obj).t2();
                break;
            default:
                ((f09) obj).invalidateSelf();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tk1(td2 td2Var, td2 td2Var2, byte b) {
        super(td2Var);
        this.k = b;
        this.l = td2Var2;
    }
}
