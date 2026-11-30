// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class aq8 extends k99 {
    public final Context c;
    public final /* synthetic */ bq8 d;

    public aq8(bq8 bq8Var, Context context) {
        this.d = bq8Var;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        return i == 0 || i == 2 || i == 4;
    }

    @Override // r99
    public final int b() {
        return this.d.e;
    }

    @Override // r99
    public final int d(int i) {
        bq8 bq8Var = this.d;
        if (i == bq8Var.x) {
            return 4;
        }
        if (i == bq8Var.n) {
            return 3;
        }
        if (i == bq8Var.f) {
            return 2;
        }
        return (i == bq8Var.h || i == bq8Var.w) ? 1 : 0;
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        String M0;
        bq8 bq8Var = this.d;
        boolean z = bq8Var.E;
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 == 0) {
            qk6 qk6Var = (qk6) view;
            if (!z) {
                throw null;
            }
            long keyAt = bq8Var.getMessagesController().x0.keyAt(i - bq8Var.r);
            qk6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                TLRPC.Chat M02 = bq8Var.getMessagesController().M0(Long.valueOf(-keyAt));
                if (M02 != null) {
                    int i3 = M02.participants_count;
                    qk6Var.c(M02, null, i3 != 0 ? sc6.G(i3, "Members", new Object[0]) : M02.has_geo ? sc6.M0(2131748388, null) : !fd2.t0(M02) ? sc6.M0(2131748387, null) : sc6.M0(2131748384, null), i != bq8Var.s - 1);
                    return;
                }
                return;
            }
            TLRPC.User X1 = bq8Var.getMessagesController().X1(Long.valueOf(keyAt));
            if (X1 != null) {
                if (X1.bot) {
                    M0 = sc6.M0(2131753141, null).substring(0, 1).toUpperCase() + sc6.M0(2131753141, null).substring(1);
                } else {
                    String str = X1.phone;
                    M0 = (str == null || str.length() == 0) ? sc6.M0(2131747551, null) : mqb.k(new StringBuilder("+"), X1.phone, d98.f());
                }
                qk6Var.c(X1, null, M0, i != bq8Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            xnb xnbVar = (xnb) view;
            if (i != bq8Var.h) {
                if (i == bq8Var.w) {
                    xnbVar.setFixedSize(12);
                    xnbVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                xnbVar.setFixedSize(0);
                xnbVar.setText(sc6.M0(2131753662, null));
                return;
            } else {
                xnbVar.setFixedSize(8);
                xnbVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            nk6 nk6Var = (nk6) view;
            nk6Var.a(pqb.v6, pqb.u6);
            if (z) {
                nk6Var.b(R.drawable.msg_contact_add, 5, sc6.M0(2131753677, null), false);
                return;
            } else {
                sc6.M0(2131746589, null);
                throw null;
            }
        }
        if (i2 == 3) {
            kg5 kg5Var = (kg5) view;
            if (i == bq8Var.n) {
                if (z) {
                    kg5Var.setText(sc6.G(bq8Var.getMessagesController().y0, "BlockedUsersCount", new Object[0]));
                } else {
                    kg5Var.setText(sc6.M0(2131746561, null));
                }
            }
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        FrameLayout xnbVar;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                xnbVar = new xnb(context);
            } else if (i == 2) {
                xnbVar = new nk6(context);
            } else if (i != 4) {
                kg5 kg5Var = new kg5(this.c, pqb.L6, 21, 11, false, null);
                kg5Var.setHeight(43);
                frameLayout = kg5Var;
            } else {
                hnb hnbVar = new hnb(viewGroup.getContext());
                hnbVar.k(sc6.M0(2131747634, null), false);
                hnbVar.g(-1, pqb.p7);
                frameLayout = hnbVar;
            }
            frameLayout = xnbVar;
        } else {
            qk6 qk6Var = new qk6(this.c, 7, 6, true, null);
            qk6Var.setDelegate(new t08(this, (byte) 17));
            frameLayout = qk6Var;
        }
        return new v89(frameLayout);
    }
}
