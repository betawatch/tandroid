// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nv8 extends xe9 {
    public final Context c;
    public final /* synthetic */ ov8 d;

    public nv8(ov8 ov8Var, Context context) {
        this.d = ov8Var;
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        return i == 0 || i == 2 || i == 4;
    }

    @Override // df9
    public final int b() {
        return this.d.e;
    }

    @Override // df9
    public final int d(int i) {
        ov8 ov8Var = this.d;
        if (i == ov8Var.x) {
            return 4;
        }
        if (i == ov8Var.n) {
            return 3;
        }
        if (i == ov8Var.f) {
            return 2;
        }
        return (i == ov8Var.h || i == ov8Var.w) ? 1 : 0;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        String M0;
        ov8 ov8Var = this.d;
        boolean z = ov8Var.E;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 == 0) {
            ip6 ip6Var = (ip6) view;
            if (!z) {
                throw null;
            }
            long keyAt = ov8Var.getMessagesController().z0.keyAt(i - ov8Var.r);
            ip6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                TLRPC.Chat M02 = ov8Var.getMessagesController().M0(Long.valueOf(-keyAt));
                if (M02 != null) {
                    int i3 = M02.participants_count;
                    ip6Var.c(M02, null, i3 != 0 ? jh6.G(i3, "Members", new Object[0]) : M02.has_geo ? jh6.M0(2131748369, null) : !ve2.t0(M02) ? jh6.M0(2131748368, null) : jh6.M0(2131748365, null), i != ov8Var.s - 1);
                    return;
                }
                return;
            }
            TLRPC.User X1 = ov8Var.getMessagesController().X1(Long.valueOf(keyAt));
            if (X1 != null) {
                if (X1.bot) {
                    M0 = jh6.M0(2131753143, null).substring(0, 1).toUpperCase() + jh6.M0(2131753143, null).substring(1);
                } else {
                    String str = X1.phone;
                    M0 = (str == null || str.length() == 0) ? jh6.M0(2131747490, null) : gwb.k(new StringBuilder("+"), X1.phone, qe8.g());
                }
                ip6Var.c(X1, null, M0, i != ov8Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            rtb rtbVar = (rtb) view;
            if (i != ov8Var.h) {
                if (i == ov8Var.w) {
                    rtbVar.setFixedSize(12);
                    rtbVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                rtbVar.setFixedSize(0);
                rtbVar.setText(jh6.M0(2131753663, null));
                return;
            } else {
                rtbVar.setFixedSize(8);
                rtbVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            fp6 fp6Var = (fp6) view;
            fp6Var.a(jwb.v6, jwb.u6);
            if (z) {
                fp6Var.b(R.drawable.msg_contact_add, 5, jh6.M0(2131753678, null), false);
                return;
            } else {
                jh6.M0(2131746528, null);
                throw null;
            }
        }
        if (i2 == 3) {
            yk5 yk5Var = (yk5) view;
            if (i == ov8Var.n) {
                if (z) {
                    yk5Var.setText(jh6.G(ov8Var.getMessagesController().A0, "BlockedUsersCount", new Object[0]));
                } else {
                    yk5Var.setText(jh6.M0(2131746500, null));
                }
            }
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                frameLayout = new rtb(context);
            } else if (i == 2) {
                frameLayout = new fp6(context, null);
            } else if (i != 4) {
                yk5 yk5Var = new yk5(this.c, jwb.L6, 21, 11, false, null);
                yk5Var.setHeight(43);
                frameLayout = yk5Var;
            } else {
                btb btbVar = new btb(viewGroup.getContext());
                btbVar.k(jh6.M0(2131747573, null), false);
                btbVar.g(-1, jwb.p7);
                frameLayout = btbVar;
            }
        } else {
            ip6 ip6Var = new ip6(this.c, 7, 6, true, null);
            ip6Var.setDelegate(new e68(this, (byte) 17));
            frameLayout = ip6Var;
        }
        return new ie9(frameLayout);
    }
}
