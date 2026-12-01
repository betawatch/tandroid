// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ms8 extends sb9 {
    public final Context c;
    public final /* synthetic */ ns8 d;

    public ms8(ns8 ns8Var, Context context) {
        this.d = ns8Var;
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
        return i == 0 || i == 2 || i == 4;
    }

    @Override // bc9
    public final int b() {
        return this.d.e;
    }

    @Override // bc9
    public final int d(int i) {
        ns8 ns8Var = this.d;
        if (i == ns8Var.x) {
            return 4;
        }
        if (i == ns8Var.n) {
            return 3;
        }
        if (i == ns8Var.f) {
            return 2;
        }
        return (i == ns8Var.h || i == ns8Var.w) ? 1 : 0;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        String M0;
        ns8 ns8Var = this.d;
        boolean z = ns8Var.E;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 == 0) {
            sm6 sm6Var = (sm6) view;
            if (!z) {
                throw null;
            }
            long keyAt = ns8Var.getMessagesController().x0.keyAt(i - ns8Var.r);
            sm6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                TLRPC.Chat M02 = ns8Var.getMessagesController().M0(Long.valueOf(-keyAt));
                if (M02 != null) {
                    int i3 = M02.participants_count;
                    sm6Var.c(M02, null, i3 != 0 ? ve6.G(i3, "Members", new Object[0]) : M02.has_geo ? ve6.M0(2131748388, null) : !ae2.t0(M02) ? ve6.M0(2131748387, null) : ve6.M0(2131748384, null), i != ns8Var.s - 1);
                    return;
                }
                return;
            }
            TLRPC.User X1 = ns8Var.getMessagesController().X1(Long.valueOf(keyAt));
            if (X1 != null) {
                if (X1.bot) {
                    M0 = ve6.M0(2131753141, null).substring(0, 1).toUpperCase() + ve6.M0(2131753141, null).substring(1);
                } else {
                    String str = X1.phone;
                    M0 = (str == null || str.length() == 0) ? ve6.M0(2131747551, null) : nsb.l(new StringBuilder("+"), X1.phone, ob8.f());
                }
                sm6Var.c(X1, null, M0, i != ns8Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            lqb lqbVar = (lqb) view;
            if (i != ns8Var.h) {
                if (i == ns8Var.w) {
                    lqbVar.setFixedSize(12);
                    lqbVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                lqbVar.setFixedSize(0);
                lqbVar.setText(ve6.M0(2131753662, null));
                return;
            } else {
                lqbVar.setFixedSize(8);
                lqbVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            pm6 pm6Var = (pm6) view;
            pm6Var.a(ctb.v6, ctb.u6);
            if (z) {
                pm6Var.b(R.drawable.msg_contact_add, 5, ve6.M0(2131753677, null), false);
                return;
            } else {
                ve6.M0(2131746589, null);
                throw null;
            }
        }
        if (i2 == 3) {
            mi5 mi5Var = (mi5) view;
            if (i == ns8Var.n) {
                if (z) {
                    mi5Var.setText(ve6.G(ns8Var.getMessagesController().y0, "BlockedUsersCount", new Object[0]));
                } else {
                    mi5Var.setText(ve6.M0(2131746561, null));
                }
            }
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        FrameLayout lqbVar;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                lqbVar = new lqb(context);
            } else if (i == 2) {
                lqbVar = new pm6(context);
            } else if (i != 4) {
                mi5 mi5Var = new mi5(this.c, ctb.L6, 21, 11, false, null);
                mi5Var.setHeight(43);
                frameLayout = mi5Var;
            } else {
                vpb vpbVar = new vpb(viewGroup.getContext());
                vpbVar.k(ve6.M0(2131747634, null), false);
                vpbVar.g(-1, ctb.p7);
                frameLayout = vpbVar;
            }
            frameLayout = lqbVar;
        } else {
            sm6 sm6Var = new sm6(this.c, 7, 6, true, null);
            sm6Var.setDelegate(new d38(this, (byte) 17));
            frameLayout = sm6Var;
        }
        return new db9(frameLayout);
    }
}
