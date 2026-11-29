// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hq8 extends t99 {
    public final Context c;
    public final /* synthetic */ iq8 d;

    public hq8(iq8 iq8Var, Context context) {
        this.d = iq8Var;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return i == 0 || i == 2 || i == 4;
    }

    @Override // aa9
    public final int b() {
        return this.d.e;
    }

    @Override // aa9
    public final int d(int i) {
        iq8 iq8Var = this.d;
        if (i == iq8Var.x) {
            return 4;
        }
        if (i == iq8Var.n) {
            return 3;
        }
        if (i == iq8Var.f) {
            return 2;
        }
        return (i == iq8Var.h || i == iq8Var.w) ? 1 : 0;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        String M0;
        iq8 iq8Var = this.d;
        boolean z = iq8Var.E;
        int i2 = xa9Var.f;
        View view = xa9Var.a;
        if (i2 == 0) {
            ll6 ll6Var = (ll6) view;
            if (!z) {
                throw null;
            }
            long keyAt = iq8Var.getMessagesController().x0.keyAt(i - iq8Var.r);
            ll6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                TLRPC.Chat N0 = iq8Var.getMessagesController().N0(Long.valueOf(-keyAt));
                if (N0 != null) {
                    int i3 = N0.participants_count;
                    ll6Var.c(N0, null, i3 != 0 ? nd6.G(i3, "Members", new Object[0]) : N0.has_geo ? nd6.M0(2131748364, null) : !de2.t0(N0) ? nd6.M0(2131748363, null) : nd6.M0(2131748360, null), i != iq8Var.s - 1);
                    return;
                }
                return;
            }
            TLRPC.User Y1 = iq8Var.getMessagesController().Y1(Long.valueOf(keyAt));
            if (Y1 != null) {
                if (Y1.bot) {
                    M0 = nd6.M0(2131753117, null).substring(0, 1).toUpperCase() + nd6.M0(2131753117, null).substring(1);
                } else {
                    String str = Y1.phone;
                    M0 = (str == null || str.length() == 0) ? nd6.M0(2131747527, null) : yqb.k(new StringBuilder("+"), Y1.phone, o98.f());
                }
                ll6Var.c(Y1, null, M0, i != iq8Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            job jobVar = (job) view;
            if (i != iq8Var.h) {
                if (i == iq8Var.w) {
                    jobVar.setFixedSize(12);
                    jobVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                jobVar.setFixedSize(0);
                jobVar.setText(nd6.M0(2131753638, null));
                return;
            } else {
                jobVar.setFixedSize(8);
                jobVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            il6 il6Var = (il6) view;
            il6Var.a(brb.v6, brb.u6);
            if (z) {
                il6Var.b(R.drawable.msg_contact_add, 5, nd6.M0(2131753653, null), false);
                return;
            } else {
                nd6.M0(2131746565, null);
                throw null;
            }
        }
        if (i2 == 3) {
            fh5 fh5Var = (fh5) view;
            if (i == iq8Var.n) {
                if (z) {
                    fh5Var.setText(nd6.G(iq8Var.getMessagesController().y0, "BlockedUsersCount", new Object[0]));
                } else {
                    fh5Var.setText(nd6.M0(2131746537, null));
                }
            }
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        FrameLayout jobVar;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                jobVar = new job(context);
            } else if (i == 2) {
                jobVar = new il6(context);
            } else if (i != 4) {
                fh5 fh5Var = new fh5(this.c, brb.L6, 21, 11, false, null);
                fh5Var.setHeight(43);
                frameLayout = fh5Var;
            } else {
                tnb tnbVar = new tnb(viewGroup.getContext());
                tnbVar.k(nd6.M0(2131747610, null), false);
                tnbVar.g(-1, brb.p7);
                frameLayout = tnbVar;
            }
            frameLayout = jobVar;
        } else {
            ll6 ll6Var = new ll6(this.c, 7, 6, true, null);
            ll6Var.setDelegate(new ez7(this, (byte) 19));
            frameLayout = ll6Var;
        }
        return new e99(frameLayout);
    }
}
