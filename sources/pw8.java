// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pw8 extends cg9 {
    public final Context c;
    public final /* synthetic */ qw8 d;

    public pw8(qw8 qw8Var, Context context) {
        this.d = qw8Var;
        this.c = context;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        return i == 0 || i == 2 || i == 4;
    }

    @Override // ig9
    public final int b() {
        return this.d.e;
    }

    @Override // ig9
    public final int d(int i) {
        qw8 qw8Var = this.d;
        if (i == qw8Var.x) {
            return 4;
        }
        if (i == qw8Var.n) {
            return 3;
        }
        if (i == qw8Var.f) {
            return 2;
        }
        return (i == qw8Var.h || i == qw8Var.w) ? 1 : 0;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        String M0;
        qw8 qw8Var = this.d;
        boolean z = qw8Var.E;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        if (i2 == 0) {
            eq6 eq6Var = (eq6) view;
            if (!z) {
                throw null;
            }
            long keyAt = qw8Var.getMessagesController().z0.keyAt(i - qw8Var.r);
            eq6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                TLRPC.Chat M02 = qw8Var.getMessagesController().M0(Long.valueOf(-keyAt));
                if (M02 != null) {
                    int i3 = M02.participants_count;
                    eq6Var.c(M02, null, i3 != 0 ? hi6.G(i3, "Members", new Object[0]) : M02.has_geo ? hi6.M0(2131748360, null) : !bf2.t0(M02) ? hi6.M0(2131748359, null) : hi6.M0(2131748356, null), i != qw8Var.s - 1);
                    return;
                }
                return;
            }
            TLRPC.User X1 = qw8Var.getMessagesController().X1(Long.valueOf(keyAt));
            if (X1 != null) {
                if (X1.bot) {
                    M0 = hi6.M0(2131753143, null).substring(0, 1).toUpperCase() + hi6.M0(2131753143, null).substring(1);
                } else {
                    String str = X1.phone;
                    M0 = (str == null || str.length() == 0) ? hi6.M0(2131747474, null) : j4c.k(new StringBuilder("+"), X1.phone, vf8.g());
                }
                eq6Var.c(X1, null, M0, i != qw8Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            mvb mvbVar = (mvb) view;
            if (i != qw8Var.h) {
                if (i == qw8Var.w) {
                    mvbVar.setFixedSize(12);
                    mvbVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                mvbVar.setFixedSize(0);
                mvbVar.setText(hi6.M0(2131753663, null));
                return;
            } else {
                mvbVar.setFixedSize(8);
                mvbVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            bq6 bq6Var = (bq6) view;
            bq6Var.a(cyb.p6, cyb.o6);
            if (z) {
                bq6Var.b(R.drawable.msg_contact_add, 5, hi6.M0(2131753678, null), false);
                return;
            } else {
                hi6.M0(2131746512, null);
                throw null;
            }
        }
        if (i2 == 3) {
            vl5 vl5Var = (vl5) view;
            if (i == qw8Var.n) {
                if (z) {
                    vl5Var.setText(hi6.G(qw8Var.getMessagesController().A0, "BlockedUsersCount", new Object[0]));
                } else {
                    vl5Var.setText(hi6.M0(2131746484, null));
                }
            }
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                frameLayout = new mvb(context);
            } else if (i == 2) {
                frameLayout = new bq6(context, null);
            } else if (i != 4) {
                vl5 vl5Var = new vl5(this.c, cyb.F6, 21, 11, false, null);
                vl5Var.setHeight(43);
                frameLayout = vl5Var;
            } else {
                wub wubVar = new wub(viewGroup.getContext());
                wubVar.k(hi6.M0(2131747557, null), false);
                wubVar.g(-1, cyb.j7);
                frameLayout = wubVar;
            }
        } else {
            eq6 eq6Var = new eq6(this.c, 7, 6, true, null);
            eq6Var.setDelegate(new x78(this, (byte) 16));
            frameLayout = eq6Var;
        }
        return new nf9(frameLayout);
    }
}
