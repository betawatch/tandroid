// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dk5 extends jf9 {
    public final Context c;
    public final /* synthetic */ gk5 d;

    public dk5(gk5 gk5Var, Context context) {
        this.d = gk5Var;
        this.c = context;
    }

    @Override // of9
    public final void A(kg9 kg9Var) {
        View view = kg9Var.a;
        if (view instanceof kq6) {
            ((kq6) view).a();
        }
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        View view = kg9Var.a;
        if ((view instanceof kq6) && this.d.Y1.contains(Long.valueOf(((kq6) view).getUserId()))) {
            return false;
        }
        int i = kg9Var.f;
        return i == 0 || i == 1;
    }

    @Override // of9
    public final int b() {
        return this.d.k2;
    }

    @Override // of9
    public final int d(int i) {
        gk5 gk5Var = this.d;
        if (i >= gk5Var.d2 && i < gk5Var.e2) {
            return 0;
        }
        if (i >= gk5Var.g2 && i < gk5Var.h2) {
            return 0;
        }
        if (i == gk5Var.b2) {
            return 1;
        }
        if (i == gk5Var.i2 || i == gk5Var.f2) {
            return 2;
        }
        if (i == 0) {
            return 3;
        }
        if (i == gk5Var.c2) {
            return 4;
        }
        return i == gk5Var.j2 ? 5 : 0;
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        TLObject tLObject;
        int i2;
        gk5 gk5Var = this.d;
        ArrayList arrayList = gk5Var.Q1;
        int i3 = kg9Var.f;
        View view = kg9Var.a;
        if (i3 == 0) {
            kq6 kq6Var = (kq6) view;
            kq6Var.setTag(Integer.valueOf(i));
            int i4 = gk5Var.d2;
            if (i < i4 || i >= gk5Var.e2) {
                int i5 = gk5Var.g2;
                tLObject = (i < i5 || i >= gk5Var.h2) ? null : (TLObject) gk5Var.R1.get(i - i5);
            } else {
                tLObject = (TLObject) arrayList.get(i - i4);
            }
            if (i < gk5Var.d2 || i >= (i2 = gk5Var.e2)) {
                i2 = gk5Var.h2;
            }
            qzc b2 = gj7.w1(gk5Var.a).b2(Long.valueOf(tLObject instanceof rxb ? ((rxb) tLObject).user_id : tLObject instanceof qzc ? ((qzc) tLObject).id : tLObject instanceof TLRPC.ChannelParticipant ? xa7.G1(((TLRPC.ChannelParticipant) tLObject).peer) : ((TLRPC.ChatParticipant) tLObject).user_id));
            if (b2 != null) {
                kq6Var.setCustomImageVisible(gk5Var.Y1.contains(Long.valueOf(b2.id)));
                kq6Var.c(b2, null, null, i != i2 - 1);
                return;
            }
            return;
        }
        if (i3 == 1) {
            gq6 gq6Var = (gq6) view;
            if (i == gk5Var.b2) {
                if ((!gk5Var.V1 || gk5Var.W1) && gk5Var.i2 == -1 && !arrayList.isEmpty()) {
                    r2 = true;
                }
                gq6Var.b(R.drawable.msg_link, 7, ki6.M0(2131742835, null), r2);
                return;
            }
            return;
        }
        if (i3 == 2) {
            id5 id5Var = (id5) view;
            if (i == gk5Var.i2) {
                id5Var.setText(ki6.M0(2131752265, null));
            } else if (i == gk5Var.f2) {
                if (gk5Var.a2) {
                    id5Var.setText(ki6.M0(2131742171, null));
                } else {
                    id5Var.setText(ki6.M0(2131749098, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [gq6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, id5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v5, types: [kp4] */
    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        kq6 kq6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? gq6Var = new gq6(context, null);
                int i2 = aje.Yg;
                gq6Var.a(i2, i2);
                gq6Var.setDividerColor(aje.Pg);
                kq6Var = gq6Var;
            } else if (i == 2) {
                ?? id5Var = new id5(context, null);
                cke.h(aje.Sg, null, id5Var);
                id5Var.setTextColor(aje.zh);
                kq6Var = id5Var;
            } else if (i == 3) {
                ?? view = new View(context);
                view.setLayoutParams(new wf9(-1, nm.M(56.0f)));
                kq6Var = view;
            } else if (i != 5) {
                kq6Var = new View(context);
            } else {
                ?? kp4Var = new kp4(context, null);
                kp4Var.setViewType(6);
                kp4Var.setIsSingleCell(true);
                kp4Var.e(aje.Og, aje.Ah, aje.Sg);
                kq6Var = kp4Var;
            }
        } else {
            kq6 kq6Var2 = new kq6(6, 2, null, this.c, false);
            kq6Var2.setCustomRightImage(R.drawable.msg_invited);
            kq6Var2.setNameColor(aje.v0(null, aje.Wg, false));
            int v0 = aje.v0(null, aje.Ug, false);
            int v02 = aje.v0(null, aje.Yg, false);
            kq6Var2.S = true;
            kq6Var2.L = v0;
            kq6Var2.M = v02;
            kq6Var2.setDividerColor(aje.Pg);
            kq6Var = kq6Var2;
        }
        return new ue9(kq6Var);
    }
}
