// default package

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ue0 implements vjf, te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ we0 b;

    public /* synthetic */ ue0(we0 we0Var, byte b) {
        this.a = b;
        this.b = we0Var;
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zef zefVar = (zef) obj;
        final View view = (View) obj2;
        final we0 we0Var = this.b;
        if (we0Var.c.h(zefVar)) {
            return;
        }
        int i = zefVar.d;
        if (i == 2 || zefVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", we0Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "away");
            we0Var.presentFragment(new ku1(bundle));
            return;
        }
        final byte b = 1;
        if (i == 1) {
            we0Var.r = !we0Var.r;
            we0Var.b.j3.O(true);
            we0Var.e0(true);
            return;
        }
        if (i == 6) {
            t51 t51Var = we0Var.c;
            we0Var.s = true;
            t51Var.h = true;
            we0Var.b.j3.O(true);
            we0Var.e0(true);
            return;
        }
        final byte b2 = 0;
        if (i == 7) {
            t51 t51Var2 = we0Var.c;
            we0Var.s = false;
            t51Var2.h = false;
            we0Var.b.j3.O(true);
            we0Var.e0(true);
            return;
        }
        if (i == 3) {
            we0Var.x = (byte) 0;
            we0Var.b.j3.O(true);
            we0Var.e0(true);
            return;
        }
        if (i == 4) {
            we0Var.x = (byte) 1;
            we0Var.b.j3.O(true);
            we0Var.e0(true);
            return;
        }
        if (i == 5) {
            we0Var.x = (byte) 2;
            we0Var.b.j3.O(true);
            we0Var.e0(true);
        } else {
            if (i == 8) {
                sk.x(we0Var.getParentActivity(), md6.M0(2131752766, null), md6.M0(2131752768, null), we0Var.I, new qk() { // from class: ve0
                    @Override // qk
                    public final void y(int i2, int i3, boolean z) {
                        byte b3 = b2;
                        View view2 = view;
                        we0 we0Var2 = we0Var;
                        switch (b3) {
                            case 0:
                                we0Var2.I = i2;
                                ((wre) view2).w(md6.Q(i2), true);
                                we0Var2.e0(true);
                                break;
                            default:
                                we0Var2.J = i2;
                                ((wre) view2).w(md6.Q(i2), true);
                                we0Var2.e0(true);
                                break;
                        }
                    }
                });
                return;
            }
            if (i == 9) {
                sk.x(we0Var.getParentActivity(), md6.M0(2131752769, null), md6.M0(2131752768, null), we0Var.J, new qk() { // from class: ve0
                    @Override // qk
                    public final void y(int i2, int i3, boolean z) {
                        byte b3 = b;
                        View view2 = view;
                        we0 we0Var2 = we0Var;
                        switch (b3) {
                            case 0:
                                we0Var2.I = i2;
                                ((wre) view2).w(md6.Q(i2), true);
                                we0Var2.e0(true);
                                break;
                            default:
                                we0Var2.J = i2;
                                ((wre) view2).w(md6.Q(i2), true);
                                we0Var2.e0(true);
                                break;
                        }
                    }
                });
            } else if (i == 10) {
                boolean z = !we0Var.w;
                we0Var.w = z;
                ((ase) view).setChecked(z);
                we0Var.e0(true);
            }
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        we0 we0Var = this.b;
        switch (b) {
            case 1:
                we0Var.i0();
                break;
            default:
                we0Var.finishFragment();
                break;
        }
    }
}
