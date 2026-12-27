// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qp5 extends no9 {
    public final Context c;
    public final /* synthetic */ up5 d;

    public qp5(up5 up5Var, Context context) {
        this.d = up5Var;
        this.c = context;
    }

    @Override // to9
    public final void A(pp9 pp9Var) {
        View view = pp9Var.a;
        if (view instanceof sw6) {
            ((sw6) view).a();
        }
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        View view = pp9Var.a;
        if ((view instanceof sw6) && this.d.Y1.contains(Long.valueOf(((sw6) view).getUserId()))) {
            return false;
        }
        int i = pp9Var.f;
        return i == 0 || i == 1;
    }

    @Override // to9
    public final int b() {
        return this.d.k2;
    }

    @Override // to9
    public final int d(int i) {
        up5 up5Var = this.d;
        if (i >= up5Var.d2 && i < up5Var.e2) {
            return 0;
        }
        if (i >= up5Var.g2 && i < up5Var.h2) {
            return 0;
        }
        if (i == up5Var.b2) {
            return 1;
        }
        if (i == up5Var.i2 || i == up5Var.f2) {
            return 2;
        }
        if (i == 0) {
            return 3;
        }
        if (i == up5Var.c2) {
            return 4;
        }
        return i == up5Var.j2 ? 5 : 0;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        TLObject tLObject;
        int i2;
        up5 up5Var = this.d;
        ArrayList arrayList = up5Var.Q1;
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        if (i3 == 0) {
            sw6 sw6Var = (sw6) view;
            sw6Var.setTag(Integer.valueOf(i));
            int i4 = up5Var.d2;
            if (i < i4 || i >= up5Var.e2) {
                int i5 = up5Var.g2;
                tLObject = (i < i5 || i >= up5Var.h2) ? null : (TLObject) up5Var.R1.get(i - i5);
            } else {
                tLObject = (TLObject) arrayList.get(i - i4);
            }
            if (i < up5Var.d2 || i >= (i2 = up5Var.e2)) {
                i2 = up5Var.h2;
            }
            TLRPC.User b2 = kq7.w1(up5Var.a).b2(Long.valueOf(tLObject instanceof TLRPC.TL_contact ? ((TLRPC.TL_contact) tLObject).user_id : tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.ChannelParticipant ? vh7.F1(((TLRPC.ChannelParticipant) tLObject).peer) : ((TLRPC.ChatParticipant) tLObject).user_id));
            if (b2 != null) {
                sw6Var.setCustomImageVisible(up5Var.Y1.contains(Long.valueOf(b2.id)));
                sw6Var.c(b2, null, null, i != i2 - 1);
                return;
            }
            return;
        }
        if (i3 == 1) {
            ow6 ow6Var = (ow6) view;
            if (i == up5Var.b2) {
                if ((!up5Var.V1 || up5Var.W1) && up5Var.i2 == -1 && !arrayList.isEmpty()) {
                    r2 = true;
                }
                ow6Var.b(R.drawable.msg_link, 7, qo6.M0(2131742835, null), r2);
                return;
            }
            return;
        }
        if (i3 == 2) {
            mh5 mh5Var = (mh5) view;
            if (i == up5Var.i2) {
                mh5Var.setText(qo6.M0(2131752265, null));
            } else if (i == up5Var.f2) {
                if (up5Var.a2) {
                    mh5Var.setText(qo6.M0(2131742171, null));
                } else {
                    mh5Var.setText(qo6.M0(2131749098, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [ow6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, mh5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v5, types: [it4] */
    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        sw6 sw6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? ow6Var = new ow6(context, null);
                int i2 = ord.Yg;
                ow6Var.a(i2, i2);
                ow6Var.setDividerColor(ord.Pg);
                sw6Var = ow6Var;
            } else if (i == 2) {
                ?? mh5Var = new mh5(context, null);
                qsd.h(ord.Sg, null, mh5Var);
                mh5Var.setTextColor(ord.zh);
                sw6Var = mh5Var;
            } else if (i == 3) {
                ?? view = new View(context);
                view.setLayoutParams(new bp9(-1, an.M(56.0f)));
                sw6Var = view;
            } else if (i != 5) {
                sw6Var = new View(context);
            } else {
                ?? it4Var = new it4(context, null);
                it4Var.setViewType(6);
                it4Var.setIsSingleCell(true);
                it4Var.e(ord.Og, ord.Ah, ord.Sg);
                sw6Var = it4Var;
            }
        } else {
            sw6 sw6Var2 = new sw6(6, 2, null, this.c, false);
            sw6Var2.setCustomRightImage(R.drawable.msg_invited);
            sw6Var2.setNameColor(ord.v0(null, ord.Wg, false));
            int v0 = ord.v0(null, ord.Ug, false);
            int v02 = ord.v0(null, ord.Yg, false);
            sw6Var2.S = true;
            sw6Var2.L = v0;
            sw6Var2.M = v02;
            sw6Var2.setDividerColor(ord.Pg);
            sw6Var = sw6Var2;
        }
        return new yn9(sw6Var);
    }
}
