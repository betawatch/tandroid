// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hh5 extends kc9 {
    public final Context c;
    public final /* synthetic */ lh5 d;

    public hh5(lh5 lh5Var, Context context) {
        this.d = lh5Var;
        this.c = context;
    }

    @Override // rc9
    public final void A(od9 od9Var) {
        View view = od9Var.a;
        if (view instanceof kn6) {
            ((kn6) view).a();
        }
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        View view = od9Var.a;
        if ((view instanceof kn6) && this.d.V1.contains(Long.valueOf(((kn6) view).getUserId()))) {
            return false;
        }
        int i = od9Var.f;
        return i == 0 || i == 1;
    }

    @Override // rc9
    public final int b() {
        return this.d.h2;
    }

    @Override // rc9
    public final int d(int i) {
        lh5 lh5Var = this.d;
        if (i >= lh5Var.a2 && i < lh5Var.b2) {
            return 0;
        }
        if (i >= lh5Var.d2 && i < lh5Var.e2) {
            return 0;
        }
        if (i == lh5Var.Y1) {
            return 1;
        }
        if (i == lh5Var.f2 || i == lh5Var.c2) {
            return 2;
        }
        if (i == 0) {
            return 3;
        }
        if (i == lh5Var.Z1) {
            return 4;
        }
        return i == lh5Var.g2 ? 5 : 0;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        TLObject tLObject;
        int i2;
        lh5 lh5Var = this.d;
        ArrayList arrayList = lh5Var.N1;
        int i3 = od9Var.f;
        View view = od9Var.a;
        if (i3 == 0) {
            kn6 kn6Var = (kn6) view;
            kn6Var.setTag(Integer.valueOf(i));
            int i4 = lh5Var.a2;
            if (i < i4 || i >= lh5Var.b2) {
                int i5 = lh5Var.d2;
                tLObject = (i < i5 || i >= lh5Var.e2) ? null : (TLObject) lh5Var.O1.get(i - i5);
            } else {
                tLObject = (TLObject) arrayList.get(i - i4);
            }
            if (i < lh5Var.a2 || i >= (i2 = lh5Var.b2)) {
                i2 = lh5Var.e2;
            }
            TLRPC.User X1 = yg7.s1(lh5Var.a).X1(Long.valueOf(tLObject instanceof TLRPC.TL_contact ? ((TLRPC.TL_contact) tLObject).user_id : tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.ChannelParticipant ? s87.B1(((TLRPC.ChannelParticipant) tLObject).peer) : ((TLRPC.ChatParticipant) tLObject).user_id));
            if (X1 != null) {
                kn6Var.setCustomImageVisible(lh5Var.V1.contains(Long.valueOf(X1.id)));
                kn6Var.c(X1, null, null, i != i2 - 1);
                return;
            }
            return;
        }
        if (i3 == 1) {
            hn6 hn6Var = (hn6) view;
            if (i == lh5Var.Y1) {
                if ((!lh5Var.S1 || lh5Var.T1) && lh5Var.f2 == -1 && !arrayList.isEmpty()) {
                    r2 = true;
                }
                hn6Var.b(R.drawable.msg_link, 7, of6.M0(2131743028, null), r2);
                return;
            }
            return;
        }
        if (i3 == 2) {
            g95 g95Var = (g95) view;
            if (i == lh5Var.f2) {
                g95Var.setText(of6.M0(2131752298, null));
            } else if (i == lh5Var.c2) {
                if (lh5Var.X1) {
                    g95Var.setText(of6.M0(2131742369, null));
                } else {
                    g95Var.setText(of6.M0(2131749202, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [hn6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, g95] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v5, types: [kn4] */
    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        kn6 kn6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? hn6Var = new hn6(context);
                int i2 = wtb.gh;
                hn6Var.a(i2, i2);
                hn6Var.setDividerColor(wtb.Xg);
                kn6Var = hn6Var;
            } else if (i == 2) {
                ?? g95Var = new g95(context, null);
                uub.h(wtb.ah, null, g95Var);
                g95Var.setTextColor(wtb.Hh);
                kn6Var = g95Var;
            } else if (i == 3) {
                ?? view = new View(context);
                view.setLayoutParams(new ad9(-1, ol.M(56.0f)));
                kn6Var = view;
            } else if (i != 5) {
                kn6Var = new View(context);
            } else {
                ?? kn4Var = new kn4(context, null);
                kn4Var.setViewType(6);
                kn4Var.setIsSingleCell(true);
                kn4Var.e(wtb.Wg, wtb.Ih, wtb.ah);
                kn6Var = kn4Var;
            }
        } else {
            kn6 kn6Var2 = new kn6(this.c, 6, 2, false, null);
            kn6Var2.setCustomRightImage(R.drawable.msg_invited);
            kn6Var2.setNameColor(wtb.w0(null, wtb.eh, false));
            int w0 = wtb.w0(null, wtb.ch, false);
            int w02 = wtb.w0(null, wtb.gh, false);
            kn6Var2.P = true;
            kn6Var2.I = w0;
            kn6Var2.J = w02;
            kn6Var2.setDividerColor(wtb.Xg);
            kn6Var = kn6Var2;
        }
        return new vb9(kn6Var);
    }
}
