// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bj5 extends gf9 {
    public final Context c;
    public final /* synthetic */ fj5 d;

    public bj5(fj5 fj5Var, Context context) {
        this.d = fj5Var;
        this.c = context;
    }

    @Override // mf9
    public final void A(ig9 ig9Var) {
        View view = ig9Var.a;
        if (view instanceof jp6) {
            ((jp6) view).a();
        }
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        View view = ig9Var.a;
        if ((view instanceof jp6) && this.d.V1.contains(Long.valueOf(((jp6) view).getUserId()))) {
            return false;
        }
        int i = ig9Var.f;
        return i == 0 || i == 1;
    }

    @Override // mf9
    public final int b() {
        return this.d.h2;
    }

    @Override // mf9
    public final int d(int i) {
        fj5 fj5Var = this.d;
        if (i >= fj5Var.a2 && i < fj5Var.b2) {
            return 0;
        }
        if (i >= fj5Var.d2 && i < fj5Var.e2) {
            return 0;
        }
        if (i == fj5Var.Y1) {
            return 1;
        }
        if (i == fj5Var.f2 || i == fj5Var.c2) {
            return 2;
        }
        if (i == 0) {
            return 3;
        }
        if (i == fj5Var.Z1) {
            return 4;
        }
        return i == fj5Var.g2 ? 5 : 0;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        TLObject tLObject;
        int i2;
        fj5 fj5Var = this.d;
        ArrayList arrayList = fj5Var.N1;
        int i3 = ig9Var.f;
        View view = ig9Var.a;
        if (i3 == 0) {
            jp6 jp6Var = (jp6) view;
            jp6Var.setTag(Integer.valueOf(i));
            int i4 = fj5Var.a2;
            if (i < i4 || i >= fj5Var.b2) {
                int i5 = fj5Var.d2;
                tLObject = (i < i5 || i >= fj5Var.e2) ? null : (TLObject) fj5Var.O1.get(i - i5);
            } else {
                tLObject = (TLObject) arrayList.get(i - i4);
            }
            if (i < fj5Var.a2 || i >= (i2 = fj5Var.b2)) {
                i2 = fj5Var.e2;
            }
            TLRPC.User X1 = xi7.s1(fj5Var.a).X1(Long.valueOf(tLObject instanceof TLRPC.TL_contact ? ((TLRPC.TL_contact) tLObject).user_id : tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.ChannelParticipant ? pa7.C1(((TLRPC.ChannelParticipant) tLObject).peer) : ((TLRPC.ChatParticipant) tLObject).user_id));
            if (X1 != null) {
                jp6Var.setCustomImageVisible(fj5Var.V1.contains(Long.valueOf(X1.id)));
                jp6Var.c(X1, null, null, i != i2 - 1);
                return;
            }
            return;
        }
        if (i3 == 1) {
            gp6 gp6Var = (gp6) view;
            if (i == fj5Var.Y1) {
                if ((!fj5Var.S1 || fj5Var.T1) && fj5Var.f2 == -1 && !arrayList.isEmpty()) {
                    r2 = true;
                }
                gp6Var.b(R.drawable.msg_link, 7, kh6.M0(2131742975, null), r2);
                return;
            }
            return;
        }
        if (i3 == 2) {
            bb5 bb5Var = (bb5) view;
            if (i == fj5Var.f2) {
                bb5Var.setText(kh6.M0(2131752299, null));
            } else if (i == fj5Var.c2) {
                if (fj5Var.X1) {
                    bb5Var.setText(kh6.M0(2131742316, null));
                } else {
                    bb5Var.setText(kh6.M0(2131749194, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [gp6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, bb5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v5, types: [bo4] */
    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        jp6 jp6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? gp6Var = new gp6(context, null);
                int i2 = nwb.eh;
                gp6Var.a(i2, i2);
                gp6Var.setDividerColor(nwb.Vg);
                jp6Var = gp6Var;
            } else if (i == 2) {
                ?? bb5Var = new bb5(context, null);
                lxb.h(nwb.Yg, null, bb5Var);
                bb5Var.setTextColor(nwb.Fh);
                jp6Var = bb5Var;
            } else if (i == 3) {
                ?? view = new View(context);
                view.setLayoutParams(new uf9(-1, bm.M(56.0f)));
                jp6Var = view;
            } else if (i != 5) {
                jp6Var = new View(context);
            } else {
                ?? bo4Var = new bo4(context, null);
                bo4Var.setViewType(6);
                bo4Var.setIsSingleCell(true);
                bo4Var.e(nwb.Ug, nwb.Gh, nwb.Yg);
                jp6Var = bo4Var;
            }
        } else {
            jp6 jp6Var2 = new jp6(this.c, 6, 2, false, null);
            jp6Var2.setCustomRightImage(R.drawable.msg_invited);
            jp6Var2.setNameColor(nwb.x0(null, nwb.ch, false));
            int x0 = nwb.x0(null, nwb.ah, false);
            int x02 = nwb.x0(null, nwb.eh, false);
            jp6Var2.P = true;
            jp6Var2.I = x0;
            jp6Var2.J = x02;
            jp6Var2.setDividerColor(nwb.Vg);
            jp6Var = jp6Var2;
        }
        return new re9(jp6Var);
    }
}
