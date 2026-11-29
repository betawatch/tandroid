// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class av5 extends t99 {
    public final /* synthetic */ gv5 c;

    public av5(gv5 gv5Var) {
        this.c = gv5Var;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        gv5 gv5Var = this.c;
        if (gv5Var.g2 == null) {
            return (TLObject) gv5Var.Y1.get(i - gv5Var.S1);
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) gv5Var.h2.get(i - gv5Var.S1);
        boolean D = fh3.D(dialog.id);
        int i2 = gv5Var.a;
        return D ? ye7.t1(i2).Y1(Long.valueOf(dialog.id)) : ye7.t1(i2).N0(Long.valueOf(-dialog.id));
    }

    @Override // aa9
    public final int b() {
        return this.c.W1;
    }

    @Override // aa9
    public final int d(int i) {
        gv5 gv5Var = this.c;
        if (i == gv5Var.R1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= gv5Var.S1 && i < gv5Var.T1) {
            return 3;
        }
        if (i == gv5Var.V1) {
            return 4;
        }
        return i == gv5Var.U1 ? 5 : 0;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            ue5 ue5Var = (ue5) view;
            TLObject E = E(i);
            Object object = ue5Var.getObject();
            long j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            gv5 gv5Var = this.c;
            ue5Var.e(E, null, null, i != gv5Var.T1);
            long j2 = E instanceof TLRPC.User ? ((TLRPC.User) E).id : E instanceof TLRPC.Chat ? -((TLRPC.Chat) E).id : 0L;
            if (j2 != 0) {
                zj6 zj6Var = gv5Var.N1;
                if (zj6Var == null || zj6Var.h(j2) < 0) {
                    ue5Var.c(gv5Var.Z1.h(j2) >= 0, j == j2);
                    ue5Var.setCheckBoxEnabled(true);
                } else {
                    ue5Var.c(true, false);
                    ue5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            gv5 gv5Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        il6 il6Var = new il6(context);
                        il6Var.b(R.drawable.msg_link, 7, nd6.M0(2131743010, null), true);
                        int i3 = brb.n5;
                        il6Var.a(i3, i3);
                        view2 = il6Var;
                    } else {
                        ie5 ie5Var = new ie5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        ie5Var.setLayoutParams(new ja9(-1, -1));
                        ie5Var.e.setVisibility(8);
                        ks3 ks3Var = gv5Var.g2;
                        osa osaVar = ie5Var.d;
                        if (ks3Var != null) {
                            osaVar.setText(nd6.M0(2131750659, null));
                        } else {
                            osaVar.setText(nd6.M0(2131747922, null));
                        }
                        ie5Var.setAnimateLayoutChange(true);
                        view2 = ie5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new e99(view2);
            }
            view = new ue5(context, 1, 0, gv5Var.g2 != null);
        } else {
            view = new tb((byte) 17, context, this);
        }
        view2 = view;
        return new e99(view2);
    }
}
