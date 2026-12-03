// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class jh5 extends lc9 {
    public final Context c;
    public final /* synthetic */ nh5 d;

    public jh5(nh5 nh5Var, Context context) {
        this.d = nh5Var;
        this.c = context;
    }

    @Override // sc9
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof mn6) {
            ((mn6) view).a();
        }
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        View view = pd9Var.a;
        if ((view instanceof mn6) && this.d.V1.contains(Long.valueOf(((mn6) view).getUserId()))) {
            return false;
        }
        int i = pd9Var.f;
        return i == 0 || i == 1;
    }

    @Override // sc9
    public final int b() {
        return this.d.h2;
    }

    @Override // sc9
    public final int d(int i) {
        nh5 nh5Var = this.d;
        if (i >= nh5Var.a2 && i < nh5Var.b2) {
            return 0;
        }
        if (i >= nh5Var.d2 && i < nh5Var.e2) {
            return 0;
        }
        if (i == nh5Var.Y1) {
            return 1;
        }
        if (i == nh5Var.f2 || i == nh5Var.c2) {
            return 2;
        }
        if (i == 0) {
            return 3;
        }
        if (i == nh5Var.Z1) {
            return 4;
        }
        return i == nh5Var.g2 ? 5 : 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        TLObject tLObject;
        int i2;
        nh5 nh5Var = this.d;
        ArrayList arrayList = nh5Var.N1;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        if (i3 == 0) {
            mn6 mn6Var = (mn6) view;
            mn6Var.setTag(Integer.valueOf(i));
            int i4 = nh5Var.a2;
            if (i < i4 || i >= nh5Var.b2) {
                int i5 = nh5Var.d2;
                tLObject = (i < i5 || i >= nh5Var.e2) ? null : (TLObject) nh5Var.O1.get(i - i5);
            } else {
                tLObject = (TLObject) arrayList.get(i - i4);
            }
            if (i < nh5Var.a2 || i >= (i2 = nh5Var.b2)) {
                i2 = nh5Var.e2;
            }
            TLRPC.User X1 = ah7.s1(nh5Var.a).X1(Long.valueOf(tLObject instanceof TLRPC.TL_contact ? ((TLRPC.TL_contact) tLObject).user_id : tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.ChannelParticipant ? u87.C1(((TLRPC.ChannelParticipant) tLObject).peer) : ((TLRPC.ChatParticipant) tLObject).user_id));
            if (X1 != null) {
                mn6Var.setCustomImageVisible(nh5Var.V1.contains(Long.valueOf(X1.id)));
                mn6Var.c(X1, null, null, i != i2 - 1);
                return;
            }
            return;
        }
        if (i3 == 1) {
            jn6 jn6Var = (jn6) view;
            if (i == nh5Var.Y1) {
                if ((!nh5Var.S1 || nh5Var.T1) && nh5Var.f2 == -1 && !arrayList.isEmpty()) {
                    r2 = true;
                }
                jn6Var.b(R.drawable.msg_link, 7, qf6.M0(2131743026, null), r2);
                return;
            }
            return;
        }
        if (i3 == 2) {
            i95 i95Var = (i95) view;
            if (i == nh5Var.f2) {
                i95Var.setText(qf6.M0(2131752298, null));
            } else if (i == nh5Var.c2) {
                if (nh5Var.X1) {
                    i95Var.setText(qf6.M0(2131742367, null));
                } else {
                    i95Var.setText(qf6.M0(2131749202, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [jn6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, i95] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v5, types: [mn4] */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        mn6 mn6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? jn6Var = new jn6(context);
                int i2 = wtb.gh;
                jn6Var.a(i2, i2);
                jn6Var.setDividerColor(wtb.Xg);
                mn6Var = jn6Var;
            } else if (i == 2) {
                ?? i95Var = new i95(context, null);
                uub.h(wtb.ah, null, i95Var);
                i95Var.setTextColor(wtb.Hh);
                mn6Var = i95Var;
            } else if (i == 3) {
                ?? view = new View(context);
                view.setLayoutParams(new bd9(-1, pl.M(56.0f)));
                mn6Var = view;
            } else if (i != 5) {
                mn6Var = new View(context);
            } else {
                ?? mn4Var = new mn4(context, null);
                mn4Var.setViewType(6);
                mn4Var.setIsSingleCell(true);
                mn4Var.e(wtb.Wg, wtb.Ih, wtb.ah);
                mn6Var = mn4Var;
            }
        } else {
            mn6 mn6Var2 = new mn6(this.c, 6, 2, false, null);
            mn6Var2.setCustomRightImage(R.drawable.msg_invited);
            mn6Var2.setNameColor(wtb.w0(null, wtb.eh, false));
            int w0 = wtb.w0(null, wtb.ch, false);
            int w02 = wtb.w0(null, wtb.gh, false);
            mn6Var2.P = true;
            mn6Var2.I = w0;
            mn6Var2.J = w02;
            mn6Var2.setDividerColor(wtb.Xg);
            mn6Var = mn6Var2;
        }
        return new wb9(mn6Var);
    }
}
