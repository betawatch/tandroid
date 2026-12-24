// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class e06 extends ai9 {
    public final /* synthetic */ k06 c;

    public e06(k06 k06Var) {
        this.c = k06Var;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        return i == 3 || i == 1;
    }

    public final TLObject E(int i) {
        k06 k06Var = this.c;
        if (k06Var.c2 == null) {
            return (TLObject) k06Var.U1.get(i - k06Var.O1);
        }
        TLRPC.Dialog dialog = (TLRPC.Dialog) k06Var.d2.get(i - k06Var.O1);
        boolean D = qi3.D(dialog.id);
        int i2 = k06Var.a;
        return D ? pk7.u1(i2).Z1(Long.valueOf(dialog.id)) : pk7.u1(i2).M0(Long.valueOf(-dialog.id));
    }

    @Override // gi9
    public final int b() {
        return this.c.S1;
    }

    @Override // gi9
    public final int d(int i) {
        k06 k06Var = this.c;
        if (i == k06Var.N1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= k06Var.O1 && i < k06Var.P1) {
            return 3;
        }
        if (i == k06Var.R1) {
            return 4;
        }
        return i == k06Var.Q1 ? 5 : 0;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 == 2) {
            view.requestLayout();
            return;
        }
        if (i2 == 3) {
            xj5 xj5Var = (xj5) view;
            TLObject E = E(i);
            Object object = xj5Var.getObject();
            long j = object instanceof TLRPC.User ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            k06 k06Var = this.c;
            xj5Var.e(E, null, null, i != k06Var.P1);
            long j2 = E instanceof TLRPC.User ? ((TLRPC.User) E).id : E instanceof TLRPC.Chat ? -((TLRPC.Chat) E).id : 0L;
            if (j2 != 0) {
                kp6 kp6Var = k06Var.J1;
                if (kp6Var == null || kp6Var.h(j2) < 0) {
                    xj5Var.c(k06Var.V1.h(j2) >= 0, j == j2);
                    xj5Var.setCheckBoxEnabled(true);
                } else {
                    xj5Var.c(true, false);
                    xj5Var.setCheckBoxEnabled(false);
                }
            }
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        if (i != 2) {
            k06 k06Var = this.c;
            int i2 = 0;
            if (i != 3) {
                if (i != 4) {
                    View view3 = null;
                    boolean z = false;
                    if (i != 5) {
                        uq6 uq6Var = new uq6(context, null);
                        uq6Var.b(R.drawable.msg_link, 7, wi6.M0(2131742863, null), true);
                        int i3 = p0c.h5;
                        uq6Var.a(i3, i3);
                        view2 = uq6Var;
                    } else {
                        mj5 mj5Var = new mj5(context, view3, i2, z ? 1 : 0, (byte) 1);
                        mj5Var.setLayoutParams(new oi9(-1, -1));
                        mj5Var.e.setVisibility(8);
                        dx3 dx3Var = k06Var.c2;
                        j1b j1bVar = mj5Var.d;
                        if (dx3Var != null) {
                            j1bVar.setText(wi6.M0(2131750682, null));
                        } else {
                            j1bVar.setText(wi6.M0(2131747820, null));
                        }
                        mj5Var.setAnimateLayoutChange(true);
                        view2 = mj5Var;
                    }
                } else {
                    view2 = new View(context);
                }
                return new lh9(view2);
            }
            view = new xj5(context, 1, 0, k06Var.c2 != null);
        } else {
            view = new wb((byte) 17, context, this);
        }
        view2 = view;
        return new lh9(view2);
    }
}
