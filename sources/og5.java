// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class og5 extends sb9 {
    public final Context c;
    public final /* synthetic */ sg5 d;

    public og5(sg5 sg5Var, Context context) {
        this.d = sg5Var;
        this.c = context;
    }

    @Override // bc9
    public final void A(yc9 yc9Var) {
        View view = yc9Var.a;
        if (view instanceof sm6) {
            ((sm6) view).a();
        }
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        View view = yc9Var.a;
        if ((view instanceof sm6) && this.d.V1.contains(Long.valueOf(((sm6) view).getUserId()))) {
            return false;
        }
        int i = yc9Var.f;
        return i == 0 || i == 1;
    }

    @Override // bc9
    public final int b() {
        return this.d.h2;
    }

    @Override // bc9
    public final int d(int i) {
        sg5 sg5Var = this.d;
        if (i >= sg5Var.a2 && i < sg5Var.b2) {
            return 0;
        }
        if (i >= sg5Var.d2 && i < sg5Var.e2) {
            return 0;
        }
        if (i == sg5Var.Y1) {
            return 1;
        }
        if (i == sg5Var.f2 || i == sg5Var.c2) {
            return 2;
        }
        if (i == 0) {
            return 3;
        }
        if (i == sg5Var.Z1) {
            return 4;
        }
        return i == sg5Var.g2 ? 5 : 0;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        TLObject tLObject;
        int i2;
        sg5 sg5Var = this.d;
        ArrayList arrayList = sg5Var.N1;
        int i3 = yc9Var.f;
        View view = yc9Var.a;
        if (i3 == 0) {
            sm6 sm6Var = (sm6) view;
            sm6Var.setTag(Integer.valueOf(i));
            int i4 = sg5Var.a2;
            if (i < i4 || i >= sg5Var.b2) {
                int i5 = sg5Var.d2;
                tLObject = (i < i5 || i >= sg5Var.e2) ? null : (TLObject) sg5Var.O1.get(i - i5);
            } else {
                tLObject = (TLObject) arrayList.get(i - i4);
            }
            if (i < sg5Var.a2 || i >= (i2 = sg5Var.b2)) {
                i2 = sg5Var.e2;
            }
            TLRPC.User X1 = fg7.s1(sg5Var.a).X1(Long.valueOf(tLObject instanceof TLRPC.TL_contact ? ((TLRPC.TL_contact) tLObject).user_id : tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.ChannelParticipant ? a87.B1(((TLRPC.ChannelParticipant) tLObject).peer) : ((TLRPC.ChatParticipant) tLObject).user_id));
            if (X1 != null) {
                sm6Var.setCustomImageVisible(sg5Var.V1.contains(Long.valueOf(X1.id)));
                sm6Var.c(X1, null, null, i != i2 - 1);
                return;
            }
            return;
        }
        if (i3 == 1) {
            pm6 pm6Var = (pm6) view;
            if (i == sg5Var.Y1) {
                if ((!sg5Var.S1 || sg5Var.T1) && sg5Var.f2 == -1 && !arrayList.isEmpty()) {
                    r2 = true;
                }
                pm6Var.b(R.drawable.msg_link, 7, ve6.M0(2131743034, null), r2);
                return;
            }
            return;
        }
        if (i3 == 2) {
            n85 n85Var = (n85) view;
            if (i == sg5Var.f2) {
                n85Var.setText(ve6.M0(2131752298, null));
            } else if (i == sg5Var.c2) {
                if (sg5Var.X1) {
                    n85Var.setText(ve6.M0(2131742375, null));
                } else {
                    n85Var.setText(ve6.M0(2131749202, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [pm6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, n85] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v5, types: [sm4] */
    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        sm6 sm6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? pm6Var = new pm6(context);
                int i2 = ctb.gh;
                pm6Var.a(i2, i2);
                pm6Var.setDividerColor(ctb.Xg);
                sm6Var = pm6Var;
            } else if (i == 2) {
                ?? n85Var = new n85(context, null);
                aub.h(ctb.ah, null, n85Var);
                n85Var.setTextColor(ctb.Hh);
                sm6Var = n85Var;
            } else if (i == 3) {
                ?? view = new View(context);
                view.setLayoutParams(new kc9(-1, gl.M(56.0f)));
                sm6Var = view;
            } else if (i != 5) {
                sm6Var = new View(context);
            } else {
                ?? sm4Var = new sm4(context, null);
                sm4Var.setViewType(6);
                sm4Var.setIsSingleCell(true);
                sm4Var.e(ctb.Wg, ctb.Ih, ctb.ah);
                sm6Var = sm4Var;
            }
        } else {
            sm6 sm6Var2 = new sm6(this.c, 6, 2, false, null);
            sm6Var2.setCustomRightImage(R.drawable.msg_invited);
            sm6Var2.setNameColor(ctb.w0(null, ctb.eh, false));
            int w0 = ctb.w0(null, ctb.ch, false);
            int w02 = ctb.w0(null, ctb.gh, false);
            sm6Var2.P = true;
            sm6Var2.I = w0;
            sm6Var2.J = w02;
            sm6Var2.setDividerColor(ctb.Xg);
            sm6Var = sm6Var2;
        }
        return new db9(sm6Var);
    }
}
