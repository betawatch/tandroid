// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ng5 extends tb9 {
    public final Context c;
    public final /* synthetic */ rg5 d;

    public ng5(rg5 rg5Var, Context context) {
        this.d = rg5Var;
        this.c = context;
    }

    @Override // cc9
    public final void A(zc9 zc9Var) {
        View view = zc9Var.a;
        if (view instanceof rm6) {
            ((rm6) view).a();
        }
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        View view = zc9Var.a;
        if ((view instanceof rm6) && this.d.V1.contains(Long.valueOf(((rm6) view).getUserId()))) {
            return false;
        }
        int i = zc9Var.f;
        return i == 0 || i == 1;
    }

    @Override // cc9
    public final int b() {
        return this.d.h2;
    }

    @Override // cc9
    public final int d(int i) {
        rg5 rg5Var = this.d;
        if (i >= rg5Var.a2 && i < rg5Var.b2) {
            return 0;
        }
        if (i >= rg5Var.d2 && i < rg5Var.e2) {
            return 0;
        }
        if (i == rg5Var.Y1) {
            return 1;
        }
        if (i == rg5Var.f2 || i == rg5Var.c2) {
            return 2;
        }
        if (i == 0) {
            return 3;
        }
        if (i == rg5Var.Z1) {
            return 4;
        }
        return i == rg5Var.g2 ? 5 : 0;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        TLObject tLObject;
        int i2;
        rg5 rg5Var = this.d;
        ArrayList arrayList = rg5Var.N1;
        int i3 = zc9Var.f;
        View view = zc9Var.a;
        if (i3 == 0) {
            rm6 rm6Var = (rm6) view;
            rm6Var.setTag(Integer.valueOf(i));
            int i4 = rg5Var.a2;
            if (i < i4 || i >= rg5Var.b2) {
                int i5 = rg5Var.d2;
                tLObject = (i < i5 || i >= rg5Var.e2) ? null : (TLObject) rg5Var.O1.get(i - i5);
            } else {
                tLObject = (TLObject) arrayList.get(i - i4);
            }
            if (i < rg5Var.a2 || i >= (i2 = rg5Var.b2)) {
                i2 = rg5Var.e2;
            }
            TLRPC.User X1 = fg7.s1(rg5Var.a).X1(Long.valueOf(tLObject instanceof TLRPC.TL_contact ? ((TLRPC.TL_contact) tLObject).user_id : tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.ChannelParticipant ? z77.B1(((TLRPC.ChannelParticipant) tLObject).peer) : ((TLRPC.ChatParticipant) tLObject).user_id));
            if (X1 != null) {
                rm6Var.setCustomImageVisible(rg5Var.V1.contains(Long.valueOf(X1.id)));
                rm6Var.c(X1, null, null, i != i2 - 1);
                return;
            }
            return;
        }
        if (i3 == 1) {
            om6 om6Var = (om6) view;
            if (i == rg5Var.Y1) {
                if ((!rg5Var.S1 || rg5Var.T1) && rg5Var.f2 == -1 && !arrayList.isEmpty()) {
                    r2 = true;
                }
                om6Var.b(R.drawable.msg_link, 7, ue6.M0(2131743029, null), r2);
                return;
            }
            return;
        }
        if (i3 == 2) {
            m85 m85Var = (m85) view;
            if (i == rg5Var.f2) {
                m85Var.setText(ue6.M0(2131752298, null));
            } else if (i == rg5Var.c2) {
                if (rg5Var.X1) {
                    m85Var.setText(ue6.M0(2131742370, null));
                } else {
                    m85Var.setText(ue6.M0(2131749202, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [om6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, m85] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v5, types: [rm4] */
    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        rm6 rm6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? om6Var = new om6(context);
                int i2 = etb.gh;
                om6Var.a(i2, i2);
                om6Var.setDividerColor(etb.Xg);
                rm6Var = om6Var;
            } else if (i == 2) {
                ?? m85Var = new m85(context, null);
                cub.h(etb.ah, null, m85Var);
                m85Var.setTextColor(etb.Hh);
                rm6Var = m85Var;
            } else if (i == 3) {
                ?? view = new View(context);
                view.setLayoutParams(new lc9(-1, gl.M(56.0f)));
                rm6Var = view;
            } else if (i != 5) {
                rm6Var = new View(context);
            } else {
                ?? rm4Var = new rm4(context, null);
                rm4Var.setViewType(6);
                rm4Var.setIsSingleCell(true);
                rm4Var.e(etb.Wg, etb.Ih, etb.ah);
                rm6Var = rm4Var;
            }
        } else {
            rm6 rm6Var2 = new rm6(this.c, 6, 2, false, null);
            rm6Var2.setCustomRightImage(R.drawable.msg_invited);
            rm6Var2.setNameColor(etb.w0(null, etb.eh, false));
            int w0 = etb.w0(null, etb.ch, false);
            int w02 = etb.w0(null, etb.gh, false);
            rm6Var2.P = true;
            rm6Var2.I = w0;
            rm6Var2.J = w02;
            rm6Var2.setDividerColor(etb.Xg);
            rm6Var = rm6Var2;
        }
        return new eb9(rm6Var);
    }
}
