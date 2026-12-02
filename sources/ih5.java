// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ih5 extends lc9 {
    public final Context c;
    public final /* synthetic */ mh5 d;

    public ih5(mh5 mh5Var, Context context) {
        this.d = mh5Var;
        this.c = context;
    }

    @Override // sc9
    public final void A(pd9 pd9Var) {
        View view = pd9Var.a;
        if (view instanceof ln6) {
            ((ln6) view).a();
        }
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        View view = pd9Var.a;
        if ((view instanceof ln6) && this.d.V1.contains(Long.valueOf(((ln6) view).getUserId()))) {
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
        mh5 mh5Var = this.d;
        if (i >= mh5Var.a2 && i < mh5Var.b2) {
            return 0;
        }
        if (i >= mh5Var.d2 && i < mh5Var.e2) {
            return 0;
        }
        if (i == mh5Var.Y1) {
            return 1;
        }
        if (i == mh5Var.f2 || i == mh5Var.c2) {
            return 2;
        }
        if (i == 0) {
            return 3;
        }
        if (i == mh5Var.Z1) {
            return 4;
        }
        return i == mh5Var.g2 ? 5 : 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        TLObject tLObject;
        int i2;
        mh5 mh5Var = this.d;
        ArrayList arrayList = mh5Var.N1;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        if (i3 == 0) {
            ln6 ln6Var = (ln6) view;
            ln6Var.setTag(Integer.valueOf(i));
            int i4 = mh5Var.a2;
            if (i < i4 || i >= mh5Var.b2) {
                int i5 = mh5Var.d2;
                tLObject = (i < i5 || i >= mh5Var.e2) ? null : (TLObject) mh5Var.O1.get(i - i5);
            } else {
                tLObject = (TLObject) arrayList.get(i - i4);
            }
            if (i < mh5Var.a2 || i >= (i2 = mh5Var.b2)) {
                i2 = mh5Var.e2;
            }
            TLRPC.User X1 = zg7.s1(mh5Var.a).X1(Long.valueOf(tLObject instanceof TLRPC.TL_contact ? ((TLRPC.TL_contact) tLObject).user_id : tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.ChannelParticipant ? t87.B1(((TLRPC.ChannelParticipant) tLObject).peer) : ((TLRPC.ChatParticipant) tLObject).user_id));
            if (X1 != null) {
                ln6Var.setCustomImageVisible(mh5Var.V1.contains(Long.valueOf(X1.id)));
                ln6Var.c(X1, null, null, i != i2 - 1);
                return;
            }
            return;
        }
        if (i3 == 1) {
            in6 in6Var = (in6) view;
            if (i == mh5Var.Y1) {
                if ((!mh5Var.S1 || mh5Var.T1) && mh5Var.f2 == -1 && !arrayList.isEmpty()) {
                    r2 = true;
                }
                in6Var.b(R.drawable.msg_link, 7, pf6.M0(2131743028, null), r2);
                return;
            }
            return;
        }
        if (i3 == 2) {
            h95 h95Var = (h95) view;
            if (i == mh5Var.f2) {
                h95Var.setText(pf6.M0(2131752298, null));
            } else if (i == mh5Var.c2) {
                if (mh5Var.X1) {
                    h95Var.setText(pf6.M0(2131742369, null));
                } else {
                    h95Var.setText(pf6.M0(2131749202, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [in6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, h95] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v5, types: [ln4] */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        ln6 ln6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? in6Var = new in6(context);
                int i2 = xtb.gh;
                in6Var.a(i2, i2);
                in6Var.setDividerColor(xtb.Xg);
                ln6Var = in6Var;
            } else if (i == 2) {
                ?? h95Var = new h95(context, null);
                vub.h(xtb.ah, null, h95Var);
                h95Var.setTextColor(xtb.Hh);
                ln6Var = h95Var;
            } else if (i == 3) {
                ?? view = new View(context);
                view.setLayoutParams(new bd9(-1, ol.M(56.0f)));
                ln6Var = view;
            } else if (i != 5) {
                ln6Var = new View(context);
            } else {
                ?? ln4Var = new ln4(context, null);
                ln4Var.setViewType(6);
                ln4Var.setIsSingleCell(true);
                ln4Var.e(xtb.Wg, xtb.Ih, xtb.ah);
                ln6Var = ln4Var;
            }
        } else {
            ln6 ln6Var2 = new ln6(this.c, 6, 2, false, null);
            ln6Var2.setCustomRightImage(R.drawable.msg_invited);
            ln6Var2.setNameColor(xtb.w0(null, xtb.eh, false));
            int w0 = xtb.w0(null, xtb.ch, false);
            int w02 = xtb.w0(null, xtb.gh, false);
            ln6Var2.P = true;
            ln6Var2.I = w0;
            ln6Var2.J = w02;
            ln6Var2.setDividerColor(xtb.Xg);
            ln6Var = ln6Var2;
        }
        return new wb9(ln6Var);
    }
}
