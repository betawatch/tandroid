// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class cpd extends bpd {
    public x26 o;
    public x26 p;
    public x26 q;

    public cpd(ipd ipdVar, WindowInsets windowInsets) {
        super(ipdVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // fpd
    public x26 h() {
        x26 x26Var = this.p;
        if (x26Var != null) {
            return x26Var;
        }
        x26 c = x26.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // fpd
    public x26 j() {
        x26 x26Var = this.o;
        if (x26Var != null) {
            return x26Var;
        }
        x26 c = x26.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // fpd
    public x26 l() {
        x26 x26Var = this.q;
        if (x26Var != null) {
            return x26Var;
        }
        x26 c = x26.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // zod, fpd
    public ipd m(int i, int i2, int i3, int i4) {
        return ipd.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // apd, fpd
    public void s(x26 x26Var) {
    }
}
