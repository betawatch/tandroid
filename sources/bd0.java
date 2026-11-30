// default package

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bd0 implements lgc, fd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd0 b;

    public /* synthetic */ bd0(dd0 dd0Var, byte b) {
        this.a = b;
        this.b = dd0Var;
    }

    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        acc accVar = (acc) obj;
        final View view = (View) obj2;
        final dd0 dd0Var = this.b;
        if (dd0Var.c.h(accVar)) {
            return;
        }
        int i = accVar.d;
        if (i == 2 || accVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", dd0Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "away");
            dd0Var.presentFragment(new cv1(bundle));
            return;
        }
        final byte b = 1;
        if (i == 1) {
            dd0Var.r = !dd0Var.r;
            dd0Var.b.g3.O(true);
            dd0Var.Y(true);
            return;
        }
        if (i == 6) {
            v41 v41Var = dd0Var.c;
            dd0Var.s = true;
            v41Var.h = true;
            dd0Var.b.g3.O(true);
            dd0Var.Y(true);
            return;
        }
        final byte b2 = 0;
        if (i == 7) {
            v41 v41Var2 = dd0Var.c;
            dd0Var.s = false;
            v41Var2.h = false;
            dd0Var.b.g3.O(true);
            dd0Var.Y(true);
            return;
        }
        if (i == 3) {
            dd0Var.x = (byte) 0;
            dd0Var.b.g3.O(true);
            dd0Var.Y(true);
            return;
        }
        if (i == 4) {
            dd0Var.x = (byte) 1;
            dd0Var.b.g3.O(true);
            dd0Var.Y(true);
            return;
        }
        if (i == 5) {
            dd0Var.x = (byte) 2;
            dd0Var.b.g3.O(true);
            dd0Var.Y(true);
        } else {
            if (i == 8) {
                jj.x(dd0Var.getParentActivity(), xd6.M0(2131752796, null), xd6.M0(2131752798, null), dd0Var.F, new hj() { // from class: cd0
                    @Override // hj
                    public final void y(int i2, int i3, boolean z) {
                        byte b3 = b2;
                        View view2 = view;
                        dd0 dd0Var2 = dd0Var;
                        switch (b3) {
                            case 0:
                                dd0Var2.F = i2;
                                ((pob) view2).w(xd6.Q(i2), true);
                                dd0Var2.Y(true);
                                break;
                            default:
                                dd0Var2.G = i2;
                                ((pob) view2).w(xd6.Q(i2), true);
                                dd0Var2.Y(true);
                                break;
                        }
                    }
                });
                return;
            }
            if (i == 9) {
                jj.x(dd0Var.getParentActivity(), xd6.M0(2131752799, null), xd6.M0(2131752798, null), dd0Var.G, new hj() { // from class: cd0
                    @Override // hj
                    public final void y(int i2, int i3, boolean z) {
                        byte b3 = b;
                        View view2 = view;
                        dd0 dd0Var2 = dd0Var;
                        switch (b3) {
                            case 0:
                                dd0Var2.F = i2;
                                ((pob) view2).w(xd6.Q(i2), true);
                                dd0Var2.Y(true);
                                break;
                            default:
                                dd0Var2.G = i2;
                                ((pob) view2).w(xd6.Q(i2), true);
                                dd0Var2.Y(true);
                                break;
                        }
                    }
                });
            } else if (i == 10) {
                boolean z = !dd0Var.w;
                dd0Var.w = z;
                ((tob) view).setChecked(z);
                dd0Var.Y(true);
            }
        }
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        dd0 dd0Var = this.b;
        switch (b) {
            case 1:
                dd0Var.b0();
                break;
            default:
                dd0Var.finishFragment();
                break;
        }
    }
}
