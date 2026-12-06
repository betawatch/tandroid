// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ru8 extends be9 {
    public final Context c;
    public final /* synthetic */ su8 d;

    public ru8(su8 su8Var, Context context) {
        this.d = su8Var;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
        return i == 0 || i == 2 || i == 4;
    }

    @Override // ie9
    public final int b() {
        return this.d.e;
    }

    @Override // ie9
    public final int d(int i) {
        su8 su8Var = this.d;
        if (i == su8Var.x) {
            return 4;
        }
        if (i == su8Var.n) {
            return 3;
        }
        if (i == su8Var.f) {
            return 2;
        }
        return (i == su8Var.h || i == su8Var.w) ? 1 : 0;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        String M0;
        su8 su8Var = this.d;
        boolean z = su8Var.E;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        if (i2 == 0) {
            co6 co6Var = (co6) view;
            if (!z) {
                throw null;
            }
            long keyAt = su8Var.getMessagesController().z0.keyAt(i - su8Var.r);
            co6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                TLRPC.Chat M02 = su8Var.getMessagesController().M0(Long.valueOf(-keyAt));
                if (M02 != null) {
                    int i3 = M02.participants_count;
                    co6Var.c(M02, null, i3 != 0 ? fg6.G(i3, "Members", new Object[0]) : M02.has_geo ? fg6.M0(2131748386, null) : !se2.t0(M02) ? fg6.M0(2131748385, null) : fg6.M0(2131748382, null), i != su8Var.s - 1);
                    return;
                }
                return;
            }
            TLRPC.User X1 = su8Var.getMessagesController().X1(Long.valueOf(keyAt));
            if (X1 != null) {
                if (X1.bot) {
                    M0 = fg6.M0(2131753142, null).substring(0, 1).toUpperCase() + fg6.M0(2131753142, null).substring(1);
                } else {
                    String str = X1.phone;
                    M0 = (str == null || str.length() == 0) ? fg6.M0(2131747507, null) : pvb.k(new StringBuilder("+"), X1.phone, ud8.g());
                }
                co6Var.c(X1, null, M0, i != su8Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            atb atbVar = (atb) view;
            if (i != su8Var.h) {
                if (i == su8Var.w) {
                    atbVar.setFixedSize(12);
                    atbVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                atbVar.setFixedSize(0);
                atbVar.setText(fg6.M0(2131753662, null));
                return;
            } else {
                atbVar.setFixedSize(8);
                atbVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            zn6 zn6Var = (zn6) view;
            zn6Var.a(svb.v6, svb.u6);
            if (z) {
                zn6Var.b(R.drawable.msg_contact_add, 5, fg6.M0(2131753677, null), false);
                return;
            } else {
                fg6.M0(2131746545, null);
                throw null;
            }
        }
        if (i2 == 3) {
            vj5 vj5Var = (vj5) view;
            if (i == su8Var.n) {
                if (z) {
                    vj5Var.setText(fg6.G(su8Var.getMessagesController().A0, "BlockedUsersCount", new Object[0]));
                } else {
                    vj5Var.setText(fg6.M0(2131746517, null));
                }
            }
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                frameLayout = new atb(context);
            } else if (i == 2) {
                frameLayout = new zn6(context, null);
            } else if (i != 4) {
                vj5 vj5Var = new vj5(this.c, svb.L6, 21, 11, false, null);
                vj5Var.setHeight(43);
                frameLayout = vj5Var;
            } else {
                ksb ksbVar = new ksb(viewGroup.getContext());
                ksbVar.k(fg6.M0(2131747590, null), false);
                ksbVar.g(-1, svb.p7);
                frameLayout = ksbVar;
            }
        } else {
            co6 co6Var = new co6(this.c, 7, 6, true, null);
            co6Var.setDelegate(new z58(this, (byte) 16));
            frameLayout = co6Var;
        }
        return new md9(frameLayout);
    }
}
