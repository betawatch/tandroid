// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class t49 extends no9 {
    public final Context c;
    public final /* synthetic */ u49 d;

    public t49(u49 u49Var, Context context) {
        this.d = u49Var;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        return i == 0 || i == 2 || i == 4;
    }

    @Override // to9
    public final int b() {
        return this.d.e;
    }

    @Override // to9
    public final int d(int i) {
        u49 u49Var = this.d;
        if (i == u49Var.x) {
            return 4;
        }
        if (i == u49Var.n) {
            return 3;
        }
        if (i == u49Var.f) {
            return 2;
        }
        return (i == u49Var.h || i == u49Var.w) ? 1 : 0;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        String M0;
        u49 u49Var = this.d;
        boolean z = u49Var.H;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 == 0) {
            sw6 sw6Var = (sw6) view;
            if (!z) {
                throw null;
            }
            long keyAt = u49Var.getMessagesController().C0.keyAt(i - u49Var.r);
            sw6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                TLRPC.Chat O0 = u49Var.getMessagesController().O0(Long.valueOf(-keyAt));
                if (O0 != null) {
                    int i3 = O0.participants_count;
                    sw6Var.c(O0, null, i3 != 0 ? qo6.G(i3, "Members", new Object[0]) : O0.has_geo ? qo6.M0(2131748281, null) : !yg2.t0(O0) ? qo6.M0(2131748280, null) : qo6.M0(2131748277, null), i != u49Var.s - 1);
                    return;
                }
                return;
            }
            TLRPC.User b2 = u49Var.getMessagesController().b2(Long.valueOf(keyAt));
            if (b2 != null) {
                if (b2.bot) {
                    M0 = qo6.M0(2131753111, null).substring(0, 1).toUpperCase() + qo6.M0(2131753111, null).substring(1);
                } else {
                    String str = b2.phone;
                    M0 = (str == null || str.length() == 0) ? qo6.M0(2131747397, null) : ayb.k(new StringBuilder("+"), b2.phone, wn8.g());
                }
                sw6Var.c(b2, null, M0, i != u49Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            xod xodVar = (xod) view;
            if (i != u49Var.h) {
                if (i == u49Var.w) {
                    xodVar.setFixedSize(12);
                    xodVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                xodVar.setFixedSize(0);
                xodVar.setText(qo6.M0(2131753631, null));
                return;
            } else {
                xodVar.setFixedSize(8);
                xodVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            ow6 ow6Var = (ow6) view;
            ow6Var.a(ord.p6, ord.o6);
            if (z) {
                ow6Var.b(R.drawable.msg_contact_add, 5, qo6.M0(2131753646, null), false);
                return;
            } else {
                qo6.M0(2131746434, null);
                throw null;
            }
        }
        if (i2 == 3) {
            or5 or5Var = (or5) view;
            if (i == u49Var.n) {
                if (z) {
                    or5Var.setText(qo6.G(u49Var.getMessagesController().D0, "BlockedUsersCount", new Object[0]));
                } else {
                    or5Var.setText(qo6.M0(2131746406, null));
                }
            }
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                frameLayout = new xod(context);
            } else if (i == 2) {
                frameLayout = new ow6(context, null);
            } else if (i != 4) {
                or5 or5Var = new or5(this.c, ord.F6, 21, 11, false, null);
                or5Var.setHeight(43);
                frameLayout = or5Var;
            } else {
                hod hodVar = new hod(viewGroup.getContext());
                hodVar.k(qo6.M0(2131747480, null), false);
                hodVar.g(-1, ord.j7);
                frameLayout = hodVar;
            }
        } else {
            sw6 sw6Var = new sw6(7, 6, null, this.c, true);
            sw6Var.setDelegate(new ha8(this, (byte) 22));
            frameLayout = sw6Var;
        }
        return new yn9(frameLayout);
    }
}
