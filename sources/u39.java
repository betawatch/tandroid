// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u39 extends on9 {
    public final Context c;
    public final /* synthetic */ v39 d;

    public u39(v39 v39Var, Context context) {
        this.d = v39Var;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return i == 0 || i == 2 || i == 4;
    }

    @Override // un9
    public final int b() {
        return this.d.e;
    }

    @Override // un9
    public final int d(int i) {
        v39 v39Var = this.d;
        if (i == v39Var.x) {
            return 4;
        }
        if (i == v39Var.n) {
            return 3;
        }
        if (i == v39Var.f) {
            return 2;
        }
        return (i == v39Var.h || i == v39Var.w) ? 1 : 0;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        String M0;
        v39 v39Var = this.d;
        boolean z = v39Var.H;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 == 0) {
            qw6 qw6Var = (qw6) view;
            if (!z) {
                throw null;
            }
            long keyAt = v39Var.getMessagesController().C0.keyAt(i - v39Var.r);
            qw6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                TLRPC.Chat O0 = v39Var.getMessagesController().O0(Long.valueOf(-keyAt));
                if (O0 != null) {
                    int i3 = O0.participants_count;
                    qw6Var.c(O0, null, i3 != 0 ? oo6.G(i3, "Members", new Object[0]) : O0.has_geo ? oo6.M0(2131748281, null) : !xg2.t0(O0) ? oo6.M0(2131748280, null) : oo6.M0(2131748277, null), i != v39Var.s - 1);
                    return;
                }
                return;
            }
            TLRPC.User b2 = v39Var.getMessagesController().b2(Long.valueOf(keyAt));
            if (b2 != null) {
                if (b2.bot) {
                    M0 = oo6.M0(2131753111, null).substring(0, 1).toUpperCase() + oo6.M0(2131753111, null).substring(1);
                } else {
                    String str = b2.phone;
                    M0 = (str == null || str.length() == 0) ? oo6.M0(2131747397, null) : uwb.k(new StringBuilder("+"), b2.phone, wm8.g());
                }
                qw6Var.c(b2, null, M0, i != v39Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            ond ondVar = (ond) view;
            if (i != v39Var.h) {
                if (i == v39Var.w) {
                    ondVar.setFixedSize(12);
                    ondVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                ondVar.setFixedSize(0);
                ondVar.setText(oo6.M0(2131753631, null));
                return;
            } else {
                ondVar.setFixedSize(8);
                ondVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            mw6 mw6Var = (mw6) view;
            mw6Var.a(fqd.p6, fqd.o6);
            if (z) {
                mw6Var.b(R.drawable.msg_contact_add, 5, oo6.M0(2131753646, null), false);
                return;
            } else {
                oo6.M0(2131746434, null);
                throw null;
            }
        }
        if (i2 == 3) {
            mr5 mr5Var = (mr5) view;
            if (i == v39Var.n) {
                if (z) {
                    mr5Var.setText(oo6.G(v39Var.getMessagesController().D0, "BlockedUsersCount", new Object[0]));
                } else {
                    mr5Var.setText(oo6.M0(2131746406, null));
                }
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                frameLayout = new ond(context);
            } else if (i == 2) {
                frameLayout = new mw6(context, null);
            } else if (i != 4) {
                mr5 mr5Var = new mr5(this.c, fqd.F6, 21, 11, false, null);
                mr5Var.setHeight(43);
                frameLayout = mr5Var;
            } else {
                ymd ymdVar = new ymd(viewGroup.getContext());
                ymdVar.k(oo6.M0(2131747480, null), false);
                ymdVar.g(-1, fqd.j7);
                frameLayout = ymdVar;
            }
        } else {
            qw6 qw6Var = new qw6(7, 6, null, this.c, true);
            qw6Var.setDelegate(new yb8(this, (byte) 20));
            frameLayout = qw6Var;
        }
        return new zm9(frameLayout);
    }
}
