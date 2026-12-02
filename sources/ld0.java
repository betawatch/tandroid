// default package

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ld0 implements thc, ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nd0 b;

    public /* synthetic */ ld0(nd0 nd0Var, byte b) {
        this.a = b;
        this.b = nd0Var;
    }

    @Override // thc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        hdc hdcVar = (hdc) obj;
        final View view = (View) obj2;
        final nd0 nd0Var = this.b;
        if (nd0Var.c.h(hdcVar)) {
            return;
        }
        int i = hdcVar.d;
        if (i == 2 || hdcVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", nd0Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "away");
            nd0Var.presentFragment(new ov1(bundle));
            return;
        }
        final byte b = 1;
        if (i == 1) {
            nd0Var.r = !nd0Var.r;
            nd0Var.b.g3.O(true);
            nd0Var.Z(true);
            return;
        }
        if (i == 6) {
            g51 g51Var = nd0Var.c;
            nd0Var.s = true;
            g51Var.h = true;
            nd0Var.b.g3.O(true);
            nd0Var.Z(true);
            return;
        }
        final byte b2 = 0;
        if (i == 7) {
            g51 g51Var2 = nd0Var.c;
            nd0Var.s = false;
            g51Var2.h = false;
            nd0Var.b.g3.O(true);
            nd0Var.Z(true);
            return;
        }
        if (i == 3) {
            nd0Var.x = (byte) 0;
            nd0Var.b.g3.O(true);
            nd0Var.Z(true);
            return;
        }
        if (i == 4) {
            nd0Var.x = (byte) 1;
            nd0Var.b.g3.O(true);
            nd0Var.Z(true);
            return;
        }
        if (i == 5) {
            nd0Var.x = (byte) 2;
            nd0Var.b.g3.O(true);
            nd0Var.Z(true);
        } else {
            if (i == 8) {
                ij.x(nd0Var.getParentActivity(), ue6.M0(2131752796, null), ue6.M0(2131752798, null), nd0Var.F, new gj() { // from class: md0
                    @Override // gj
                    public final void y(int i2, int i3, boolean z) {
                        byte b3 = b2;
                        View view2 = view;
                        nd0 nd0Var2 = nd0Var;
                        switch (b3) {
                            case 0:
                                nd0Var2.F = i2;
                                ((xpb) view2).w(ue6.Q(i2), true);
                                nd0Var2.Z(true);
                                break;
                            default:
                                nd0Var2.G = i2;
                                ((xpb) view2).w(ue6.Q(i2), true);
                                nd0Var2.Z(true);
                                break;
                        }
                    }
                });
                return;
            }
            if (i == 9) {
                ij.x(nd0Var.getParentActivity(), ue6.M0(2131752799, null), ue6.M0(2131752798, null), nd0Var.G, new gj() { // from class: md0
                    @Override // gj
                    public final void y(int i2, int i3, boolean z) {
                        byte b3 = b;
                        View view2 = view;
                        nd0 nd0Var2 = nd0Var;
                        switch (b3) {
                            case 0:
                                nd0Var2.F = i2;
                                ((xpb) view2).w(ue6.Q(i2), true);
                                nd0Var2.Z(true);
                                break;
                            default:
                                nd0Var2.G = i2;
                                ((xpb) view2).w(ue6.Q(i2), true);
                                nd0Var2.Z(true);
                                break;
                        }
                    }
                });
            } else if (i == 10) {
                boolean z = !nd0Var.w;
                nd0Var.w = z;
                ((bqb) view).setChecked(z);
                nd0Var.Z(true);
            }
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        nd0 nd0Var = this.b;
        switch (b) {
            case 1:
                nd0Var.c0();
                break;
            default:
                nd0Var.finishFragment();
                break;
        }
    }
}
