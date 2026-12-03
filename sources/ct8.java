// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ct8 extends lc9 {
    public final Context c;
    public final /* synthetic */ dt8 d;

    public ct8(dt8 dt8Var, Context context) {
        this.d = dt8Var;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 0 || i == 2 || i == 4;
    }

    @Override // sc9
    public final int b() {
        return this.d.e;
    }

    @Override // sc9
    public final int d(int i) {
        dt8 dt8Var = this.d;
        if (i == dt8Var.x) {
            return 4;
        }
        if (i == dt8Var.n) {
            return 3;
        }
        if (i == dt8Var.f) {
            return 2;
        }
        return (i == dt8Var.h || i == dt8Var.w) ? 1 : 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        String M0;
        dt8 dt8Var = this.d;
        boolean z = dt8Var.E;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 0) {
            mn6 mn6Var = (mn6) view;
            if (!z) {
                throw null;
            }
            long keyAt = dt8Var.getMessagesController().z0.keyAt(i - dt8Var.r);
            mn6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                TLRPC.Chat M02 = dt8Var.getMessagesController().M0(Long.valueOf(-keyAt));
                if (M02 != null) {
                    int i3 = M02.participants_count;
                    mn6Var.c(M02, null, i3 != 0 ? qf6.G(i3, "Members", new Object[0]) : M02.has_geo ? qf6.M0(2131748385, null) : !oe2.t0(M02) ? qf6.M0(2131748384, null) : qf6.M0(2131748381, null), i != dt8Var.s - 1);
                    return;
                }
                return;
            }
            TLRPC.User X1 = dt8Var.getMessagesController().X1(Long.valueOf(keyAt));
            if (X1 != null) {
                if (X1.bot) {
                    M0 = qf6.M0(2131753141, null).substring(0, 1).toUpperCase() + qf6.M0(2131753141, null).substring(1);
                } else {
                    String str = X1.phone;
                    M0 = (str == null || str.length() == 0) ? qf6.M0(2131747546, null) : zzb.k(new StringBuilder("+"), X1.phone, fc8.g());
                }
                mn6Var.c(X1, null, M0, i != dt8Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            grb grbVar = (grb) view;
            if (i != dt8Var.h) {
                if (i == dt8Var.w) {
                    grbVar.setFixedSize(12);
                    grbVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                grbVar.setFixedSize(0);
                grbVar.setText(qf6.M0(2131753662, null));
                return;
            } else {
                grbVar.setFixedSize(8);
                grbVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            jn6 jn6Var = (jn6) view;
            jn6Var.a(wtb.v6, wtb.u6);
            if (z) {
                jn6Var.b(R.drawable.msg_contact_add, 5, qf6.M0(2131753677, null), false);
                return;
            } else {
                qf6.M0(2131746584, null);
                throw null;
            }
        }
        if (i2 == 3) {
            hj5 hj5Var = (hj5) view;
            if (i == dt8Var.n) {
                if (z) {
                    hj5Var.setText(qf6.G(dt8Var.getMessagesController().A0, "BlockedUsersCount", new Object[0]));
                } else {
                    hj5Var.setText(qf6.M0(2131746556, null));
                }
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        FrameLayout grbVar;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                grbVar = new grb(context);
            } else if (i == 2) {
                grbVar = new jn6(context);
            } else if (i != 4) {
                hj5 hj5Var = new hj5(this.c, wtb.L6, 21, 11, false, null);
                hj5Var.setHeight(43);
                frameLayout = hj5Var;
            } else {
                qqb qqbVar = new qqb(viewGroup.getContext());
                qqbVar.k(qf6.M0(2131747629, null), false);
                qqbVar.g(-1, wtb.p7);
                frameLayout = qqbVar;
            }
            frameLayout = grbVar;
        } else {
            mn6 mn6Var = new mn6(this.c, 7, 6, true, null);
            mn6Var.setDelegate(new i48(this, (byte) 16));
            frameLayout = mn6Var;
        }
        return new wb9(frameLayout);
    }
}
