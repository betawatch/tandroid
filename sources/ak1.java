// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ak1 extends u51 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak1(bu8 bu8Var) {
        super((View) null);
        this.k = (byte) 2;
        this.l = bu8Var;
    }

    @Override // u51
    public final void b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((nb2) obj).B2();
                break;
            case 1:
                ((nb2) obj).B2();
                break;
            default:
                ((bu8) obj).invalidateSelf();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ak1(nb2 nb2Var, nb2 nb2Var2, byte b) {
        super(nb2Var);
        this.k = b;
        this.l = nb2Var2;
    }
}
