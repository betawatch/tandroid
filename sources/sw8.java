// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sw8 extends fg9 {
    public final Context c;
    public final /* synthetic */ tw8 d;

    public sw8(tw8 tw8Var, Context context) {
        this.d = tw8Var;
        this.c = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return i == 0 || i == 2 || i == 4;
    }

    @Override // lg9
    public final int b() {
        return this.d.e;
    }

    @Override // lg9
    public final int d(int i) {
        tw8 tw8Var = this.d;
        if (i == tw8Var.x) {
            return 4;
        }
        if (i == tw8Var.n) {
            return 3;
        }
        if (i == tw8Var.f) {
            return 2;
        }
        return (i == tw8Var.h || i == tw8Var.w) ? 1 : 0;
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        String M0;
        tw8 tw8Var = this.d;
        boolean z = tw8Var.E;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        if (i2 == 0) {
            hq6 hq6Var = (hq6) view;
            if (!z) {
                throw null;
            }
            long keyAt = tw8Var.getMessagesController().z0.keyAt(i - tw8Var.r);
            hq6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                TLRPC.Chat M02 = tw8Var.getMessagesController().M0(Long.valueOf(-keyAt));
                if (M02 != null) {
                    int i3 = M02.participants_count;
                    hq6Var.c(M02, null, i3 != 0 ? ki6.G(i3, "Members", new Object[0]) : M02.has_geo ? ki6.M0(2131748360, null) : !bf2.t0(M02) ? ki6.M0(2131748359, null) : ki6.M0(2131748356, null), i != tw8Var.s - 1);
                    return;
                }
                return;
            }
            TLRPC.User X1 = tw8Var.getMessagesController().X1(Long.valueOf(keyAt));
            if (X1 != null) {
                if (X1.bot) {
                    M0 = ki6.M0(2131753143, null).substring(0, 1).toUpperCase() + ki6.M0(2131753143, null).substring(1);
                } else {
                    String str = X1.phone;
                    M0 = (str == null || str.length() == 0) ? ki6.M0(2131747474, null) : n4c.k(new StringBuilder("+"), X1.phone, yf8.g());
                }
                hq6Var.c(X1, null, M0, i != tw8Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            qvb qvbVar = (qvb) view;
            if (i != tw8Var.h) {
                if (i == tw8Var.w) {
                    qvbVar.setFixedSize(12);
                    qvbVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                qvbVar.setFixedSize(0);
                qvbVar.setText(ki6.M0(2131753663, null));
                return;
            } else {
                qvbVar.setFixedSize(8);
                qvbVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            eq6 eq6Var = (eq6) view;
            eq6Var.a(gyb.p6, gyb.o6);
            if (z) {
                eq6Var.b(R.drawable.msg_contact_add, 5, ki6.M0(2131753678, null), false);
                return;
            } else {
                ki6.M0(2131746512, null);
                throw null;
            }
        }
        if (i2 == 3) {
            yl5 yl5Var = (yl5) view;
            if (i == tw8Var.n) {
                if (z) {
                    yl5Var.setText(ki6.G(tw8Var.getMessagesController().A0, "BlockedUsersCount", new Object[0]));
                } else {
                    yl5Var.setText(ki6.M0(2131746484, null));
                }
            }
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                frameLayout = new qvb(context);
            } else if (i == 2) {
                frameLayout = new eq6(context, null);
            } else if (i != 4) {
                yl5 yl5Var = new yl5(this.c, gyb.F6, 21, 11, false, null);
                yl5Var.setHeight(43);
                frameLayout = yl5Var;
            } else {
                avb avbVar = new avb(viewGroup.getContext());
                avbVar.k(ki6.M0(2131747557, null), false);
                avbVar.g(-1, gyb.j7);
                frameLayout = avbVar;
            }
        } else {
            hq6 hq6Var = new hq6(this.c, 7, 6, true, null);
            hq6Var.setDelegate(new a88(this, (byte) 16));
            frameLayout = hq6Var;
        }
        return new qf9(frameLayout);
    }
}
