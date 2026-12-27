// default package

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf0 implements ohe, ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vf0 b;

    public /* synthetic */ tf0(vf0 vf0Var, byte b) {
        this.a = b;
        this.b = vf0Var;
    }

    @Override // ohe
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        lce lceVar = (lce) obj;
        final View view = (View) obj2;
        final vf0 vf0Var = this.b;
        if (vf0Var.c.h(lceVar)) {
            return;
        }
        int i = lceVar.d;
        if (i == 2 || lceVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", vf0Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "away");
            vf0Var.presentFragment(new rx1(bundle));
            return;
        }
        final byte b = 1;
        if (i == 1) {
            vf0Var.r = !vf0Var.r;
            vf0Var.b.j3.O(true);
            vf0Var.h0(true);
            return;
        }
        if (i == 6) {
            o71 o71Var = vf0Var.c;
            vf0Var.s = true;
            o71Var.h = true;
            vf0Var.b.j3.O(true);
            vf0Var.h0(true);
            return;
        }
        final byte b2 = 0;
        if (i == 7) {
            o71 o71Var2 = vf0Var.c;
            vf0Var.s = false;
            o71Var2.h = false;
            vf0Var.b.j3.O(true);
            vf0Var.h0(true);
            return;
        }
        if (i == 3) {
            vf0Var.x = (byte) 0;
            vf0Var.b.j3.O(true);
            vf0Var.h0(true);
            return;
        }
        if (i == 4) {
            vf0Var.x = (byte) 1;
            vf0Var.b.j3.O(true);
            vf0Var.h0(true);
            return;
        }
        if (i == 5) {
            vf0Var.x = (byte) 2;
            vf0Var.b.j3.O(true);
            vf0Var.h0(true);
        } else {
            if (i == 8) {
                dl.x(vf0Var.getParentActivity(), qo6.M0(2131752766, null), qo6.M0(2131752768, null), vf0Var.I, new bl() { // from class: uf0
                    @Override // bl
                    public final void D(int i2, int i3, boolean z) {
                        byte b3 = b2;
                        View view2 = view;
                        vf0 vf0Var2 = vf0Var;
                        switch (b3) {
                            case 0:
                                vf0Var2.I = i2;
                                ((hod) view2).w(qo6.Q(i2), true);
                                vf0Var2.h0(true);
                                break;
                            default:
                                vf0Var2.J = i2;
                                ((hod) view2).w(qo6.Q(i2), true);
                                vf0Var2.h0(true);
                                break;
                        }
                    }
                });
                return;
            }
            if (i == 9) {
                dl.x(vf0Var.getParentActivity(), qo6.M0(2131752769, null), qo6.M0(2131752768, null), vf0Var.J, new bl() { // from class: uf0
                    @Override // bl
                    public final void D(int i2, int i3, boolean z) {
                        byte b3 = b;
                        View view2 = view;
                        vf0 vf0Var2 = vf0Var;
                        switch (b3) {
                            case 0:
                                vf0Var2.I = i2;
                                ((hod) view2).w(qo6.Q(i2), true);
                                vf0Var2.h0(true);
                                break;
                            default:
                                vf0Var2.J = i2;
                                ((hod) view2).w(qo6.Q(i2), true);
                                vf0Var2.h0(true);
                                break;
                        }
                    }
                });
            } else if (i == 10) {
                boolean z = !vf0Var.w;
                vf0Var.w = z;
                ((lod) view).setChecked(z);
                vf0Var.h0(true);
            }
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        vf0 vf0Var = this.b;
        switch (b) {
            case 1:
                vf0Var.k0();
                break;
            default:
                vf0Var.finishFragment();
                break;
        }
    }
}
