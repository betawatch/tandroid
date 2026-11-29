// default package

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class be0 implements pfc, fe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ de0 b;

    public /* synthetic */ be0(de0 de0Var, byte b) {
        this.a = b;
        this.b = de0Var;
    }

    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ebc ebcVar = (ebc) obj;
        final View view = (View) obj2;
        final de0 de0Var = this.b;
        if (de0Var.c.h(ebcVar)) {
            return;
        }
        int i = ebcVar.d;
        if (i == 2 || ebcVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", de0Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "away");
            de0Var.presentFragment(new zv1(bundle));
            return;
        }
        final byte b = 1;
        if (i == 1) {
            de0Var.r = !de0Var.r;
            de0Var.b.g3.O(true);
            de0Var.Z(true);
            return;
        }
        if (i == 6) {
            u51 u51Var = de0Var.c;
            de0Var.s = true;
            u51Var.h = true;
            de0Var.b.g3.O(true);
            de0Var.Z(true);
            return;
        }
        final byte b2 = 0;
        if (i == 7) {
            u51 u51Var2 = de0Var.c;
            de0Var.s = false;
            u51Var2.h = false;
            de0Var.b.g3.O(true);
            de0Var.Z(true);
            return;
        }
        if (i == 3) {
            de0Var.x = (byte) 0;
            de0Var.b.g3.O(true);
            de0Var.Z(true);
            return;
        }
        if (i == 4) {
            de0Var.x = (byte) 1;
            de0Var.b.g3.O(true);
            de0Var.Z(true);
            return;
        }
        if (i == 5) {
            de0Var.x = (byte) 2;
            de0Var.b.g3.O(true);
            de0Var.Z(true);
        } else {
            if (i == 8) {
                jk.x(de0Var.getParentActivity(), nd6.M0(2131752772, null), nd6.M0(2131752774, null), de0Var.F, new hk() { // from class: ce0
                    @Override // hk
                    public final void y(int i2, int i3, boolean z) {
                        byte b3 = b2;
                        View view2 = view;
                        de0 de0Var2 = de0Var;
                        switch (b3) {
                            case 0:
                                de0Var2.F = i2;
                                ((tnb) view2).w(nd6.Q(i2), true);
                                de0Var2.Z(true);
                                break;
                            default:
                                de0Var2.G = i2;
                                ((tnb) view2).w(nd6.Q(i2), true);
                                de0Var2.Z(true);
                                break;
                        }
                    }
                });
                return;
            }
            if (i == 9) {
                jk.x(de0Var.getParentActivity(), nd6.M0(2131752775, null), nd6.M0(2131752774, null), de0Var.G, new hk() { // from class: ce0
                    @Override // hk
                    public final void y(int i2, int i3, boolean z) {
                        byte b3 = b;
                        View view2 = view;
                        de0 de0Var2 = de0Var;
                        switch (b3) {
                            case 0:
                                de0Var2.F = i2;
                                ((tnb) view2).w(nd6.Q(i2), true);
                                de0Var2.Z(true);
                                break;
                            default:
                                de0Var2.G = i2;
                                ((tnb) view2).w(nd6.Q(i2), true);
                                de0Var2.Z(true);
                                break;
                        }
                    }
                });
            } else if (i == 10) {
                boolean z = !de0Var.w;
                de0Var.w = z;
                ((xnb) view).setChecked(z);
                de0Var.Z(true);
            }
        }
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        de0 de0Var = this.b;
        switch (b) {
            case 1:
                de0Var.c0();
                break;
            default:
                de0Var.finishFragment();
                break;
        }
    }
}
