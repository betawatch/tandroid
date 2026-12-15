// default package

import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class da0 {
    public fa0 a;
    public List b;
    public List c;
    public Boolean d;
    public h23 e;
    public List f;
    public int g;
    public byte h;

    public final ea0 a() {
        fa0 fa0Var;
        if (this.h == 1 && (fa0Var = this.a) != null) {
            return new ea0(fa0Var, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" execution");
        }
        if ((this.h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        irb.b(zu2.m("Missing required properties:", sb));
        return null;
    }
}
