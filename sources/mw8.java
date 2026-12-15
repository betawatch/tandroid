// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class mw8 extends zf9 {
    public final Context c;
    public final /* synthetic */ nw8 d;

    public mw8(nw8 nw8Var, Context context) {
        this.d = nw8Var;
        this.c = context;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
        return i == 0 || i == 2 || i == 4;
    }

    @Override // fg9
    public final int b() {
        return this.d.e;
    }

    @Override // fg9
    public final int d(int i) {
        nw8 nw8Var = this.d;
        if (i == nw8Var.x) {
            return 4;
        }
        if (i == nw8Var.n) {
            return 3;
        }
        if (i == nw8Var.f) {
            return 2;
        }
        return (i == nw8Var.h || i == nw8Var.w) ? 1 : 0;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        String M0;
        nw8 nw8Var = this.d;
        boolean z = nw8Var.E;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 == 0) {
            cq6 cq6Var = (cq6) view;
            if (!z) {
                throw null;
            }
            long keyAt = nw8Var.getMessagesController().z0.keyAt(i - nw8Var.r);
            cq6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                TLRPC.Chat M02 = nw8Var.getMessagesController().M0(Long.valueOf(-keyAt));
                if (M02 != null) {
                    int i3 = M02.participants_count;
                    cq6Var.c(M02, null, i3 != 0 ? fi6.G(i3, "Members", new Object[0]) : M02.has_geo ? fi6.M0(2131748360, null) : !bf2.t0(M02) ? fi6.M0(2131748359, null) : fi6.M0(2131748356, null), i != nw8Var.s - 1);
                    return;
                }
                return;
            }
            TLRPC.User X1 = nw8Var.getMessagesController().X1(Long.valueOf(keyAt));
            if (X1 != null) {
                if (X1.bot) {
                    M0 = fi6.M0(2131753143, null).substring(0, 1).toUpperCase() + fi6.M0(2131753143, null).substring(1);
                } else {
                    String str = X1.phone;
                    M0 = (str == null || str.length() == 0) ? fi6.M0(2131747474, null) : c4c.k(new StringBuilder("+"), X1.phone, sf8.g());
                }
                cq6Var.c(X1, null, M0, i != nw8Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            fvb fvbVar = (fvb) view;
            if (i != nw8Var.h) {
                if (i == nw8Var.w) {
                    fvbVar.setFixedSize(12);
                    fvbVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                fvbVar.setFixedSize(0);
                fvbVar.setText(fi6.M0(2131753663, null));
                return;
            } else {
                fvbVar.setFixedSize(8);
                fvbVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            zp6 zp6Var = (zp6) view;
            zp6Var.a(vxb.p6, vxb.o6);
            if (z) {
                zp6Var.b(R.drawable.msg_contact_add, 5, fi6.M0(2131753678, null), false);
                return;
            } else {
                fi6.M0(2131746512, null);
                throw null;
            }
        }
        if (i2 == 3) {
            tl5 tl5Var = (tl5) view;
            if (i == nw8Var.n) {
                if (z) {
                    tl5Var.setText(fi6.G(nw8Var.getMessagesController().A0, "BlockedUsersCount", new Object[0]));
                } else {
                    tl5Var.setText(fi6.M0(2131746484, null));
                }
            }
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                frameLayout = new fvb(context);
            } else if (i == 2) {
                frameLayout = new zp6(context, null);
            } else if (i != 4) {
                tl5 tl5Var = new tl5(this.c, vxb.F6, 21, 11, false, null);
                tl5Var.setHeight(43);
                frameLayout = tl5Var;
            } else {
                pub pubVar = new pub(viewGroup.getContext());
                pubVar.k(fi6.M0(2131747557, null), false);
                pubVar.g(-1, vxb.j7);
                frameLayout = pubVar;
            }
        } else {
            cq6 cq6Var = new cq6(this.c, 7, 6, true, null);
            cq6Var.setDelegate(new u78(this, (byte) 16));
            frameLayout = cq6Var;
        }
        return new kf9(frameLayout);
    }
}
