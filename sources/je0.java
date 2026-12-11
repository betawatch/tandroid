// default package

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class je0 implements vkc, ud {
    public final /* synthetic */ byte a;
    public final /* synthetic */ le0 b;

    public /* synthetic */ je0(le0 le0Var, byte b) {
        this.a = b;
        this.b = le0Var;
    }

    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ggc ggcVar = (ggc) obj;
        final View view = (View) obj2;
        final le0 le0Var = this.b;
        if (le0Var.c.h(ggcVar)) {
            return;
        }
        int i = ggcVar.d;
        if (i == 2 || ggcVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", le0Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "away");
            le0Var.presentFragment(new hw1(bundle));
            return;
        }
        final byte b = 1;
        if (i == 1) {
            le0Var.r = !le0Var.r;
            le0Var.b.h3.O(true);
            le0Var.a0(true);
            return;
        }
        if (i == 6) {
            d61 d61Var = le0Var.c;
            le0Var.s = true;
            d61Var.h = true;
            le0Var.b.h3.O(true);
            le0Var.a0(true);
            return;
        }
        final byte b2 = 0;
        if (i == 7) {
            d61 d61Var2 = le0Var.c;
            le0Var.s = false;
            d61Var2.h = false;
            le0Var.b.h3.O(true);
            le0Var.a0(true);
            return;
        }
        if (i == 3) {
            le0Var.x = (byte) 0;
            le0Var.b.h3.O(true);
            le0Var.a0(true);
            return;
        }
        if (i == 4) {
            le0Var.x = (byte) 1;
            le0Var.b.h3.O(true);
            le0Var.a0(true);
            return;
        }
        if (i == 5) {
            le0Var.x = (byte) 2;
            le0Var.b.h3.O(true);
            le0Var.a0(true);
        } else {
            if (i == 8) {
                ck.x(le0Var.getParentActivity(), jh6.M0(2131752798, null), jh6.M0(2131752800, null), le0Var.F, new ak() { // from class: ke0
                    @Override // ak
                    public final void s(int i2, int i3, boolean z) {
                        byte b3 = b2;
                        View view2 = view;
                        le0 le0Var2 = le0Var;
                        switch (b3) {
                            case 0:
                                le0Var2.F = i2;
                                ((btb) view2).w(jh6.Q(i2), true);
                                le0Var2.a0(true);
                                break;
                            default:
                                le0Var2.G = i2;
                                ((btb) view2).w(jh6.Q(i2), true);
                                le0Var2.a0(true);
                                break;
                        }
                    }
                });
                return;
            }
            if (i == 9) {
                ck.x(le0Var.getParentActivity(), jh6.M0(2131752801, null), jh6.M0(2131752800, null), le0Var.G, new ak() { // from class: ke0
                    @Override // ak
                    public final void s(int i2, int i3, boolean z) {
                        byte b3 = b;
                        View view2 = view;
                        le0 le0Var2 = le0Var;
                        switch (b3) {
                            case 0:
                                le0Var2.F = i2;
                                ((btb) view2).w(jh6.Q(i2), true);
                                le0Var2.a0(true);
                                break;
                            default:
                                le0Var2.G = i2;
                                ((btb) view2).w(jh6.Q(i2), true);
                                le0Var2.a0(true);
                                break;
                        }
                    }
                });
            } else if (i == 10) {
                boolean z = !le0Var.w;
                le0Var.w = z;
                ((ftb) view).setChecked(z);
                le0Var.a0(true);
            }
        }
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        le0 le0Var = this.b;
        switch (b) {
            case 1:
                le0Var.d0();
                break;
            default:
                le0Var.finishFragment();
                break;
        }
    }
}
