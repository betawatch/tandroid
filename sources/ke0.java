// default package

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ke0 implements aqc, vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ me0 b;

    public /* synthetic */ ke0(me0 me0Var, byte b) {
        this.a = b;
        this.b = me0Var;
    }

    @Override // aqc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ykc ykcVar = (ykc) obj;
        final View view = (View) obj2;
        final me0 me0Var = this.b;
        if (me0Var.c.h(ykcVar)) {
            return;
        }
        int i = ykcVar.d;
        if (i == 2 || ykcVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", me0Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "away");
            me0Var.presentFragment(new zv1(bundle));
            return;
        }
        final byte b = 1;
        if (i == 1) {
            me0Var.r = !me0Var.r;
            me0Var.b.g3.O(true);
            me0Var.Z(true);
            return;
        }
        if (i == 6) {
            a61 a61Var = me0Var.c;
            me0Var.s = true;
            a61Var.h = true;
            me0Var.b.g3.O(true);
            me0Var.Z(true);
            return;
        }
        final byte b2 = 0;
        if (i == 7) {
            a61 a61Var2 = me0Var.c;
            me0Var.s = false;
            a61Var2.h = false;
            me0Var.b.g3.O(true);
            me0Var.Z(true);
            return;
        }
        if (i == 3) {
            me0Var.x = (byte) 0;
            me0Var.b.g3.O(true);
            me0Var.Z(true);
            return;
        }
        if (i == 4) {
            me0Var.x = (byte) 1;
            me0Var.b.g3.O(true);
            me0Var.Z(true);
            return;
        }
        if (i == 5) {
            me0Var.x = (byte) 2;
            me0Var.b.g3.O(true);
            me0Var.Z(true);
        } else {
            if (i == 8) {
                dk.x(me0Var.getParentActivity(), wi6.M0(2131752798, null), wi6.M0(2131752800, null), me0Var.F, new bk() { // from class: le0
                    @Override // bk
                    public final void F(int i2, int i3, boolean z) {
                        byte b3 = b2;
                        View view2 = view;
                        me0 me0Var2 = me0Var;
                        switch (b3) {
                            case 0:
                                me0Var2.F = i2;
                                ((gxb) view2).w(wi6.Q(i2), true);
                                me0Var2.Z(true);
                                break;
                            default:
                                me0Var2.G = i2;
                                ((gxb) view2).w(wi6.Q(i2), true);
                                me0Var2.Z(true);
                                break;
                        }
                    }
                });
                return;
            }
            if (i == 9) {
                dk.x(me0Var.getParentActivity(), wi6.M0(2131752801, null), wi6.M0(2131752800, null), me0Var.G, new bk() { // from class: le0
                    @Override // bk
                    public final void F(int i2, int i3, boolean z) {
                        byte b3 = b;
                        View view2 = view;
                        me0 me0Var2 = me0Var;
                        switch (b3) {
                            case 0:
                                me0Var2.F = i2;
                                ((gxb) view2).w(wi6.Q(i2), true);
                                me0Var2.Z(true);
                                break;
                            default:
                                me0Var2.G = i2;
                                ((gxb) view2).w(wi6.Q(i2), true);
                                me0Var2.Z(true);
                                break;
                        }
                    }
                });
            } else if (i == 10) {
                boolean z = !me0Var.w;
                me0Var.w = z;
                ((kxb) view).setChecked(z);
                me0Var.Z(true);
            }
        }
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        me0 me0Var = this.b;
        switch (b) {
            case 1:
                me0Var.c0();
                break;
            default:
                me0Var.finishFragment();
                break;
        }
    }
}
