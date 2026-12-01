// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class gw5 extends tb9 {
    public final /* synthetic */ mw5 c;

    public gw5(mw5 mw5Var) {
        this.c = mw5Var;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        mw5 mw5Var = this.c;
        if (mw5Var.c2 == null) {
            return (TLObject) mw5Var.U1.get(i - mw5Var.O1);
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) mw5Var.d2.get(i - mw5Var.O1);
        boolean D = bh3.D(dialog.id);
        int i2 = mw5Var.a;
        return D ? fg7.s1(i2).X1(Long.valueOf(dialog.id)) : fg7.s1(i2).M0(Long.valueOf(-dialog.id));
    }

    @Override // cc9
    public final int b() {
        return this.c.S1;
    }

    @Override // cc9
    public final int d(int i) {
        mw5 mw5Var = this.c;
        if (i == mw5Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= mw5Var.O1 && i < mw5Var.P1) {
            return 3;
        }
        if (i == mw5Var.R1) {
            return 4;
        }
        return i == mw5Var.Q1 ? 5 : 0;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            ag5 ag5Var = (ag5) view;
            TLObject E = E(i);
            Object object = ag5Var.getObject();
            long j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            mw5 mw5Var = this.c;
            ag5Var.e(E, null, null, i != mw5Var.P1);
            long j2 = E instanceof TLRPC.User ? ((TLRPC.User) E).id : E instanceof TLRPC.Chat ? -((TLRPC.Chat) E).id : 0L;
            if (j2 != 0) {
                fl6 fl6Var = mw5Var.J1;
                if (fl6Var == null || fl6Var.h(j2) < 0) {
                    ag5Var.c(mw5Var.V1.h(j2) >= 0, j == j2);
                    ag5Var.setCheckBoxEnabled(true);
                } else {
                    ag5Var.c(true, false);
                    ag5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            mw5 mw5Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        om6 om6Var = new om6(context);
                        om6Var.b(R.drawable.msg_link, 7, ue6.M0(2131743032, null), true);
                        int i3 = etb.n5;
                        om6Var.a(i3, i3);
                        view2 = om6Var;
                    } else {
                        of5 of5Var = new of5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        of5Var.setLayoutParams(new lc9(-1, -1));
                        of5Var.e.setVisibility(8);
                        ov3 ov3Var = mw5Var.c2;
                        sua suaVar = of5Var.d;
                        if (ov3Var != null) {
                            suaVar.setText(ue6.M0(2131750683, null));
                        } else {
                            suaVar.setText(ue6.M0(2131747944, null));
                        }
                        of5Var.setAnimateLayoutChange(true);
                        view2 = of5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new eb9(view2);
            }
            view = new ag5(context, 1, 0, mw5Var.c2 != null);
        } else {
            view = new sb((byte) 17, context, this);
        }
        view2 = view;
        return new eb9(view2);
    }
}
