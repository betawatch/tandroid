// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class r49 implements md9 {
    public final /* synthetic */ byte a = 1;
    public final md9 b;
    public final sp4 c;

    public r49(sp4 sp4Var, md9 md9Var) {
        this.c = sp4Var;
        this.b = md9Var;
    }

    @Override // nd9
    public final Object get() {
        byte b = this.a;
        sp4 sp4Var = this.c;
        md9 md9Var = this.b;
        switch (b) {
            case 0:
                return new q49((Context) sp4Var.b, (ixc) md9Var.get());
            default:
                return new sq9((tt) md9Var.get(), (i23) sp4Var.b);
        }
    }

    public r49(md9 md9Var, sp4 sp4Var) {
        this.b = md9Var;
        this.c = sp4Var;
    }
}
