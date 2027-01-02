// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class gbg extends fbg {
    public wr5 o;
    public wr5 p;
    public wr5 q;

    public gbg(mbg mbgVar, WindowInsets windowInsets) {
        super(mbgVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // jbg
    public wr5 h() {
        wr5 wr5Var = this.p;
        if (wr5Var != null) {
            return wr5Var;
        }
        wr5 c = wr5.c(this.c.getMandatorySystemGestureInsets());
        this.p = c;
        return c;
    }

    @Override // jbg
    public wr5 j() {
        wr5 wr5Var = this.o;
        if (wr5Var != null) {
            return wr5Var;
        }
        wr5 c = wr5.c(this.c.getSystemGestureInsets());
        this.o = c;
        return c;
    }

    @Override // jbg
    public wr5 l() {
        wr5 wr5Var = this.q;
        if (wr5Var != null) {
            return wr5Var;
        }
        wr5 c = wr5.c(this.c.getTappableElementInsets());
        this.q = c;
        return c;
    }

    @Override // dbg, jbg
    public mbg m(int i, int i2, int i3, int i4) {
        return mbg.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override // ebg, jbg
    public void s(wr5 wr5Var) {
    }
}
