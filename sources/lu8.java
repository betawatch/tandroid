// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lu8 extends sd9 {
    public final Context c;
    public final /* synthetic */ mu8 d;

    public lu8(mu8 mu8Var, Context context) {
        this.d = mu8Var;
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        return i == 0 || i == 2 || i == 4;
    }

    @Override // yd9
    public final int b() {
        return this.d.e;
    }

    @Override // yd9
    public final int d(int i) {
        mu8 mu8Var = this.d;
        if (i == mu8Var.x) {
            return 4;
        }
        if (i == mu8Var.n) {
            return 3;
        }
        if (i == mu8Var.f) {
            return 2;
        }
        return (i == mu8Var.h || i == mu8Var.w) ? 1 : 0;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        String M0;
        mu8 mu8Var = this.d;
        boolean z = mu8Var.E;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 == 0) {
            wn6 wn6Var = (wn6) view;
            if (!z) {
                throw null;
            }
            long keyAt = mu8Var.getMessagesController().z0.keyAt(i - mu8Var.r);
            wn6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                TLRPC.Chat M02 = mu8Var.getMessagesController().M0(Long.valueOf(-keyAt));
                if (M02 != null) {
                    int i3 = M02.participants_count;
                    wn6Var.c(M02, null, i3 != 0 ? ag6.G(i3, "Members", new Object[0]) : M02.has_geo ? ag6.M0(2131748385, null) : !ne2.t0(M02) ? ag6.M0(2131748384, null) : ag6.M0(2131748381, null), i != mu8Var.s - 1);
                    return;
                }
                return;
            }
            TLRPC.User X1 = mu8Var.getMessagesController().X1(Long.valueOf(keyAt));
            if (X1 != null) {
                if (X1.bot) {
                    M0 = ag6.M0(2131753141, null).substring(0, 1).toUpperCase() + ag6.M0(2131753141, null).substring(1);
                } else {
                    String str = X1.phone;
                    M0 = (str == null || str.length() == 0) ? ag6.M0(2131747506, null) : wub.l(new StringBuilder("+"), X1.phone, nd8.g());
                }
                wn6Var.c(X1, null, M0, i != mu8Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            tsb tsbVar = (tsb) view;
            if (i != mu8Var.h) {
                if (i == mu8Var.w) {
                    tsbVar.setFixedSize(12);
                    tsbVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                tsbVar.setFixedSize(0);
                tsbVar.setText(ag6.M0(2131753662, null));
                return;
            } else {
                tsbVar.setFixedSize(8);
                tsbVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            tn6 tn6Var = (tn6) view;
            tn6Var.a(lvb.v6, lvb.u6);
            if (z) {
                tn6Var.b(R.drawable.msg_contact_add, 5, ag6.M0(2131753677, null), false);
                return;
            } else {
                ag6.M0(2131746544, null);
                throw null;
            }
        }
        if (i2 == 3) {
            pj5 pj5Var = (pj5) view;
            if (i == mu8Var.n) {
                if (z) {
                    pj5Var.setText(ag6.G(mu8Var.getMessagesController().A0, "BlockedUsersCount", new Object[0]));
                } else {
                    pj5Var.setText(ag6.M0(2131746516, null));
                }
            }
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        FrameLayout tsbVar;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                tsbVar = new tsb(context);
            } else if (i == 2) {
                tsbVar = new tn6(context);
            } else if (i != 4) {
                pj5 pj5Var = new pj5(this.c, lvb.L6, 21, 11, false, null);
                pj5Var.setHeight(43);
                frameLayout = pj5Var;
            } else {
                dsb dsbVar = new dsb(viewGroup.getContext());
                dsbVar.k(ag6.M0(2131747589, null), false);
                dsbVar.g(-1, lvb.p7);
                frameLayout = dsbVar;
            }
            frameLayout = tsbVar;
        } else {
            wn6 wn6Var = new wn6(this.c, 7, 6, true, null);
            wn6Var.setDelegate(new r58(this, (byte) 16));
            frameLayout = wn6Var;
        }
        return new dd9(frameLayout);
    }
}
