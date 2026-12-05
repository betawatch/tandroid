// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rh5 extends sd9 {
    public final Context c;
    public final /* synthetic */ vh5 d;

    public rh5(vh5 vh5Var, Context context) {
        this.d = vh5Var;
        this.c = context;
    }

    @Override // yd9
    public final void A(ue9 ue9Var) {
        View view = ue9Var.a;
        if (view instanceof wn6) {
            ((wn6) view).a();
        }
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        View view = ue9Var.a;
        if ((view instanceof wn6) && this.d.V1.contains(Long.valueOf(((wn6) view).getUserId()))) {
            return false;
        }
        int i = ue9Var.f;
        return i == 0 || i == 1;
    }

    @Override // yd9
    public final int b() {
        return this.d.h2;
    }

    @Override // yd9
    public final int d(int i) {
        vh5 vh5Var = this.d;
        if (i >= vh5Var.a2 && i < vh5Var.b2) {
            return 0;
        }
        if (i >= vh5Var.d2 && i < vh5Var.e2) {
            return 0;
        }
        if (i == vh5Var.Y1) {
            return 1;
        }
        if (i == vh5Var.f2 || i == vh5Var.c2) {
            return 2;
        }
        if (i == 0) {
            return 3;
        }
        if (i == vh5Var.Z1) {
            return 4;
        }
        return i == vh5Var.g2 ? 5 : 0;
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        TLObject tLObject;
        int i2;
        vh5 vh5Var = this.d;
        ArrayList arrayList = vh5Var.N1;
        int i3 = ue9Var.f;
        View view = ue9Var.a;
        if (i3 == 0) {
            wn6 wn6Var = (wn6) view;
            wn6Var.setTag(Integer.valueOf(i));
            int i4 = vh5Var.a2;
            if (i < i4 || i >= vh5Var.b2) {
                int i5 = vh5Var.d2;
                tLObject = (i < i5 || i >= vh5Var.e2) ? null : (TLObject) vh5Var.O1.get(i - i5);
            } else {
                tLObject = (TLObject) arrayList.get(i - i4);
            }
            if (i < vh5Var.a2 || i >= (i2 = vh5Var.b2)) {
                i2 = vh5Var.e2;
            }
            TLRPC.User X1 = kh7.s1(vh5Var.a).X1(Long.valueOf(tLObject instanceof TLRPC.TL_contact ? ((TLRPC.TL_contact) tLObject).user_id : tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.ChannelParticipant ? e97.C1(((TLRPC.ChannelParticipant) tLObject).peer) : ((TLRPC.ChatParticipant) tLObject).user_id));
            if (X1 != null) {
                wn6Var.setCustomImageVisible(vh5Var.V1.contains(Long.valueOf(X1.id)));
                wn6Var.c(X1, null, null, i != i2 - 1);
                return;
            }
            return;
        }
        if (i3 == 1) {
            tn6 tn6Var = (tn6) view;
            if (i == vh5Var.Y1) {
                if ((!vh5Var.S1 || vh5Var.T1) && vh5Var.f2 == -1 && !arrayList.isEmpty()) {
                    r2 = true;
                }
                tn6Var.b(R.drawable.msg_link, 7, ag6.M0(2131742983, null), r2);
                return;
            }
            return;
        }
        if (i3 == 2) {
            q95 q95Var = (q95) view;
            if (i == vh5Var.f2) {
                q95Var.setText(ag6.M0(2131752298, null));
            } else if (i == vh5Var.c2) {
                if (vh5Var.X1) {
                    q95Var.setText(ag6.M0(2131742324, null));
                } else {
                    q95Var.setText(ag6.M0(2131749202, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [tn6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, q95] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v5, types: [vn4] */
    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        wn6 wn6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? tn6Var = new tn6(context);
                int i2 = lvb.gh;
                tn6Var.a(i2, i2);
                tn6Var.setDividerColor(lvb.Xg);
                wn6Var = tn6Var;
            } else if (i == 2) {
                ?? q95Var = new q95(context, null);
                jwb.h(lvb.ah, null, q95Var);
                q95Var.setTextColor(lvb.Hh);
                wn6Var = q95Var;
            } else if (i == 3) {
                ?? view = new View(context);
                view.setLayoutParams(new ge9(-1, pl.M(56.0f)));
                wn6Var = view;
            } else if (i != 5) {
                wn6Var = new View(context);
            } else {
                ?? vn4Var = new vn4(context, null);
                vn4Var.setViewType(6);
                vn4Var.setIsSingleCell(true);
                vn4Var.e(lvb.Wg, lvb.Ih, lvb.ah);
                wn6Var = vn4Var;
            }
        } else {
            wn6 wn6Var2 = new wn6(this.c, 6, 2, false, null);
            wn6Var2.setCustomRightImage(R.drawable.msg_invited);
            wn6Var2.setNameColor(lvb.w0(null, lvb.eh, false));
            int w0 = lvb.w0(null, lvb.ch, false);
            int w02 = lvb.w0(null, lvb.gh, false);
            wn6Var2.P = true;
            wn6Var2.I = w0;
            wn6Var2.J = w02;
            wn6Var2.setDividerColor(lvb.Xg);
            wn6Var = wn6Var2;
        }
        return new dd9(wn6Var);
    }
}
