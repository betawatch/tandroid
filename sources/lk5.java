// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class lk5 extends ai9 {
    public final Context c;
    public final /* synthetic */ pk5 d;

    public lk5(pk5 pk5Var, Context context) {
        this.d = pk5Var;
        this.c = context;
    }

    @Override // gi9
    public final void A(cj9 cj9Var) {
        View view = cj9Var.a;
        if (view instanceof xq6) {
            ((xq6) view).a();
        }
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        View view = cj9Var.a;
        if ((view instanceof xq6) && this.d.V1.contains(Long.valueOf(((xq6) view).getUserId()))) {
            return false;
        }
        int i = cj9Var.f;
        return i == 0 || i == 1;
    }

    @Override // gi9
    public final int b() {
        return this.d.h2;
    }

    @Override // gi9
    public final int d(int i) {
        pk5 pk5Var = this.d;
        if (i >= pk5Var.a2 && i < pk5Var.b2) {
            return 0;
        }
        if (i >= pk5Var.d2 && i < pk5Var.e2) {
            return 0;
        }
        if (i == pk5Var.Y1) {
            return 1;
        }
        if (i == pk5Var.f2 || i == pk5Var.c2) {
            return 2;
        }
        if (i == 0) {
            return 3;
        }
        if (i == pk5Var.Z1) {
            return 4;
        }
        return i == pk5Var.g2 ? 5 : 0;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        TLObject tLObject;
        int i2;
        pk5 pk5Var = this.d;
        ArrayList arrayList = pk5Var.N1;
        int i3 = cj9Var.f;
        View view = cj9Var.a;
        if (i3 == 0) {
            xq6 xq6Var = (xq6) view;
            xq6Var.setTag(Integer.valueOf(i));
            int i4 = pk5Var.a2;
            if (i < i4 || i >= pk5Var.b2) {
                int i5 = pk5Var.d2;
                tLObject = (i < i5 || i >= pk5Var.e2) ? null : (TLObject) pk5Var.O1.get(i - i5);
            } else {
                tLObject = (TLObject) arrayList.get(i - i4);
            }
            if (i < pk5Var.a2 || i >= (i2 = pk5Var.b2)) {
                i2 = pk5Var.e2;
            }
            TLRPC.User Z1 = pk7.u1(pk5Var.a).Z1(Long.valueOf(tLObject instanceof TLRPC.TL_contact ? ((TLRPC.TL_contact) tLObject).user_id : tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.ChannelParticipant ? fc7.F1(((TLRPC.ChannelParticipant) tLObject).peer) : ((TLRPC.ChatParticipant) tLObject).user_id));
            if (Z1 != null) {
                xq6Var.setCustomImageVisible(pk5Var.V1.contains(Long.valueOf(Z1.id)));
                xq6Var.c(Z1, null, null, i != i2 - 1);
                return;
            }
            return;
        }
        if (i3 == 1) {
            uq6 uq6Var = (uq6) view;
            if (i == pk5Var.Y1) {
                if ((!pk5Var.S1 || pk5Var.T1) && pk5Var.f2 == -1 && !arrayList.isEmpty()) {
                    r2 = true;
                }
                uq6Var.b(R.drawable.msg_link, 7, wi6.M0(2131742863, null), r2);
                return;
            }
            return;
        }
        if (i3 == 2) {
            ec5 ec5Var = (ec5) view;
            if (i == pk5Var.f2) {
                ec5Var.setText(wi6.M0(2131752297, null));
            } else if (i == pk5Var.c2) {
                if (pk5Var.X1) {
                    ec5Var.setText(wi6.M0(2131742199, null));
                } else {
                    ec5Var.setText(wi6.M0(2131749128, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [uq6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, ec5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v5, types: [po4] */
    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        xq6 xq6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? uq6Var = new uq6(context, null);
                int i2 = p0c.Yg;
                uq6Var.a(i2, i2);
                uq6Var.setDividerColor(p0c.Pg);
                xq6Var = uq6Var;
            } else if (i == 2) {
                ?? ec5Var = new ec5(context, null);
                r1c.h(p0c.Sg, null, ec5Var);
                ec5Var.setTextColor(p0c.zh);
                xq6Var = ec5Var;
            } else if (i == 3) {
                ?? view = new View(context);
                view.setLayoutParams(new oi9(-1, bm.M(56.0f)));
                xq6Var = view;
            } else if (i != 5) {
                xq6Var = new View(context);
            } else {
                ?? po4Var = new po4(context, null);
                po4Var.setViewType(6);
                po4Var.setIsSingleCell(true);
                po4Var.e(p0c.Og, p0c.Ah, p0c.Sg);
                xq6Var = po4Var;
            }
        } else {
            xq6 xq6Var2 = new xq6(6, 2, null, this.c, false);
            xq6Var2.setCustomRightImage(R.drawable.msg_invited);
            xq6Var2.setNameColor(p0c.v0(null, p0c.Wg, false));
            int v0 = p0c.v0(null, p0c.Ug, false);
            int v02 = p0c.v0(null, p0c.Yg, false);
            xq6Var2.P = true;
            xq6Var2.I = v0;
            xq6Var2.J = v02;
            xq6Var2.setDividerColor(p0c.Pg);
            xq6Var = xq6Var2;
        }
        return new lh9(xq6Var);
    }
}
