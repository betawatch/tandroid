// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qf5 extends qa9 {
    public final Context c;
    public final /* synthetic */ uf5 d;

    public qf5(uf5 uf5Var, Context context) {
        this.d = uf5Var;
        this.c = context;
    }

    @Override // xa9
    public final void A(ub9 ub9Var) {
        View view = ub9Var.a;
        if (view instanceof ul6) {
            ((ul6) view).a();
        }
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        View view = ub9Var.a;
        if ((view instanceof ul6) && this.d.Z1.contains(Long.valueOf(((ul6) view).getUserId()))) {
            return false;
        }
        int i = ub9Var.f;
        return i == 0 || i == 1;
    }

    @Override // xa9
    public final int b() {
        return this.d.l2;
    }

    @Override // xa9
    public final int d(int i) {
        uf5 uf5Var = this.d;
        if (i >= uf5Var.e2 && i < uf5Var.f2) {
            return 0;
        }
        if (i >= uf5Var.h2 && i < uf5Var.i2) {
            return 0;
        }
        if (i == uf5Var.c2) {
            return 1;
        }
        if (i == uf5Var.j2 || i == uf5Var.g2) {
            return 2;
        }
        if (i == 0) {
            return 3;
        }
        if (i == uf5Var.d2) {
            return 4;
        }
        return i == uf5Var.k2 ? 5 : 0;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        TLObject tLObject;
        int i2;
        uf5 uf5Var = this.d;
        ArrayList arrayList = uf5Var.R1;
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        if (i3 == 0) {
            ul6 ul6Var = (ul6) view;
            ul6Var.setTag(Integer.valueOf(i));
            int i4 = uf5Var.e2;
            if (i < i4 || i >= uf5Var.f2) {
                int i5 = uf5Var.h2;
                tLObject = (i < i5 || i >= uf5Var.i2) ? null : (TLObject) uf5Var.S1.get(i - i5);
            } else {
                tLObject = (TLObject) arrayList.get(i - i4);
            }
            if (i < uf5Var.e2 || i >= (i2 = uf5Var.f2)) {
                i2 = uf5Var.i2;
            }
            TLRPC.User X1 = ef7.s1(uf5Var.a).X1(Long.valueOf(tLObject instanceof TLRPC.TL_contact ? ((TLRPC.TL_contact) tLObject).user_id : tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.ChannelParticipant ? a77.B1(((TLRPC.ChannelParticipant) tLObject).peer) : ((TLRPC.ChatParticipant) tLObject).user_id));
            if (X1 != null) {
                ul6Var.setCustomImageVisible(uf5Var.Z1.contains(Long.valueOf(X1.id)));
                ul6Var.c(X1, null, null, i != i2 - 1);
                return;
            }
            return;
        }
        if (i3 == 1) {
            rl6 rl6Var = (rl6) view;
            if (i == uf5Var.c2) {
                if ((!uf5Var.W1 || uf5Var.X1) && uf5Var.j2 == -1 && !arrayList.isEmpty()) {
                    r2 = true;
                }
                rl6Var.b(R.drawable.msg_link, 7, xd6.M0(2131743034, null), r2);
                return;
            }
            return;
        }
        if (i3 == 2) {
            p75 p75Var = (p75) view;
            if (i == uf5Var.j2) {
                p75Var.setText(xd6.M0(2131752298, null));
            } else if (i == uf5Var.g2) {
                if (uf5Var.b2) {
                    p75Var.setText(xd6.M0(2131742375, null));
                } else {
                    p75Var.setText(xd6.M0(2131749202, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [rl6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, p75] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v5, types: [ul4] */
    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        ul6 ul6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? rl6Var = new rl6(context);
                int i2 = xrb.gh;
                rl6Var.a(i2, i2);
                rl6Var.setDividerColor(xrb.Xg);
                ul6Var = rl6Var;
            } else if (i == 2) {
                ?? p75Var = new p75(context, null);
                vsb.h(xrb.ah, null, p75Var);
                p75Var.setTextColor(xrb.Hh);
                ul6Var = p75Var;
            } else if (i == 3) {
                ?? view = new View(context);
                view.setLayoutParams(new gb9(-1, hl.M(56.0f)));
                ul6Var = view;
            } else if (i != 5) {
                ul6Var = new View(context);
            } else {
                ?? ul4Var = new ul4(context, null);
                ul4Var.setViewType(6);
                ul4Var.setIsSingleCell(true);
                ul4Var.e(xrb.Wg, xrb.Ih, xrb.ah);
                ul6Var = ul4Var;
            }
        } else {
            ul6 ul6Var2 = new ul6(this.c, 6, 2, false, null);
            ul6Var2.setCustomRightImage(R.drawable.msg_invited);
            ul6Var2.setNameColor(xrb.w0(null, xrb.eh, false));
            int w0 = xrb.w0(null, xrb.ch, false);
            int w02 = xrb.w0(null, xrb.gh, false);
            ul6Var2.P = true;
            ul6Var2.I = w0;
            ul6Var2.J = w02;
            ul6Var2.setDividerColor(xrb.Xg);
            ul6Var = ul6Var2;
        }
        return new ba9(ul6Var);
    }
}
