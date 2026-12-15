// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qw8 extends dg9 {
    public final Context c;
    public final /* synthetic */ rw8 d;

    public qw8(rw8 rw8Var, Context context) {
        this.d = rw8Var;
        this.c = context;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return i == 0 || i == 2 || i == 4;
    }

    @Override // jg9
    public final int b() {
        return this.d.e;
    }

    @Override // jg9
    public final int d(int i) {
        rw8 rw8Var = this.d;
        if (i == rw8Var.x) {
            return 4;
        }
        if (i == rw8Var.n) {
            return 3;
        }
        if (i == rw8Var.f) {
            return 2;
        }
        return (i == rw8Var.h || i == rw8Var.w) ? 1 : 0;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        String M0;
        rw8 rw8Var = this.d;
        boolean z = rw8Var.E;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 == 0) {
            fq6 fq6Var = (fq6) view;
            if (!z) {
                throw null;
            }
            long keyAt = rw8Var.getMessagesController().z0.keyAt(i - rw8Var.r);
            fq6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                TLRPC.Chat M02 = rw8Var.getMessagesController().M0(Long.valueOf(-keyAt));
                if (M02 != null) {
                    int i3 = M02.participants_count;
                    fq6Var.c(M02, null, i3 != 0 ? ii6.G(i3, "Members", new Object[0]) : M02.has_geo ? ii6.M0(2131748360, null) : !bf2.t0(M02) ? ii6.M0(2131748359, null) : ii6.M0(2131748356, null), i != rw8Var.s - 1);
                    return;
                }
                return;
            }
            TLRPC.User X1 = rw8Var.getMessagesController().X1(Long.valueOf(keyAt));
            if (X1 != null) {
                if (X1.bot) {
                    M0 = ii6.M0(2131753143, null).substring(0, 1).toUpperCase() + ii6.M0(2131753143, null).substring(1);
                } else {
                    String str = X1.phone;
                    M0 = (str == null || str.length() == 0) ? ii6.M0(2131747474, null) : l4c.k(new StringBuilder("+"), X1.phone, wf8.g());
                }
                fq6Var.c(X1, null, M0, i != rw8Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            ovb ovbVar = (ovb) view;
            if (i != rw8Var.h) {
                if (i == rw8Var.w) {
                    ovbVar.setFixedSize(12);
                    ovbVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                ovbVar.setFixedSize(0);
                ovbVar.setText(ii6.M0(2131753663, null));
                return;
            } else {
                ovbVar.setFixedSize(8);
                ovbVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            cq6 cq6Var = (cq6) view;
            cq6Var.a(eyb.p6, eyb.o6);
            if (z) {
                cq6Var.b(R.drawable.msg_contact_add, 5, ii6.M0(2131753678, null), false);
                return;
            } else {
                ii6.M0(2131746512, null);
                throw null;
            }
        }
        if (i2 == 3) {
            wl5 wl5Var = (wl5) view;
            if (i == rw8Var.n) {
                if (z) {
                    wl5Var.setText(ii6.G(rw8Var.getMessagesController().A0, "BlockedUsersCount", new Object[0]));
                } else {
                    wl5Var.setText(ii6.M0(2131746484, null));
                }
            }
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                frameLayout = new ovb(context);
            } else if (i == 2) {
                frameLayout = new cq6(context, null);
            } else if (i != 4) {
                wl5 wl5Var = new wl5(this.c, eyb.F6, 21, 11, false, null);
                wl5Var.setHeight(43);
                frameLayout = wl5Var;
            } else {
                yub yubVar = new yub(viewGroup.getContext());
                yubVar.k(ii6.M0(2131747557, null), false);
                yubVar.g(-1, eyb.j7);
                frameLayout = yubVar;
            }
        } else {
            fq6 fq6Var = new fq6(this.c, 7, 6, true, null);
            fq6Var.setDelegate(new y78(this, (byte) 16));
            frameLayout = fq6Var;
        }
        return new of9(frameLayout);
    }
}
