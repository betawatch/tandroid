// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class so5 extends an9 {
    public final Context c;
    public final /* synthetic */ wo5 d;

    public so5(wo5 wo5Var, Context context) {
        this.d = wo5Var;
        this.c = context;
    }

    @Override // gn9
    public final void A(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof ov6) {
            ((ov6) view).a();
        }
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        View view = co9Var.a;
        if ((view instanceof ov6) && this.d.Y1.contains(Long.valueOf(((ov6) view).getUserId()))) {
            return false;
        }
        int i = co9Var.f;
        return i == 0 || i == 1;
    }

    @Override // gn9
    public final int b() {
        return this.d.k2;
    }

    @Override // gn9
    public final int d(int i) {
        wo5 wo5Var = this.d;
        if (i >= wo5Var.d2 && i < wo5Var.e2) {
            return 0;
        }
        if (i >= wo5Var.g2 && i < wo5Var.h2) {
            return 0;
        }
        if (i == wo5Var.b2) {
            return 1;
        }
        if (i == wo5Var.i2 || i == wo5Var.f2) {
            return 2;
        }
        if (i == 0) {
            return 3;
        }
        if (i == wo5Var.c2) {
            return 4;
        }
        return i == wo5Var.j2 ? 5 : 0;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        TLObject tLObject;
        int i2;
        wo5 wo5Var = this.d;
        ArrayList arrayList = wo5Var.Q1;
        int i3 = co9Var.f;
        View view = co9Var.a;
        if (i3 == 0) {
            ov6 ov6Var = (ov6) view;
            ov6Var.setTag(Integer.valueOf(i));
            int i4 = wo5Var.d2;
            if (i < i4 || i >= wo5Var.e2) {
                int i5 = wo5Var.g2;
                tLObject = (i < i5 || i >= wo5Var.h2) ? null : (TLObject) wo5Var.R1.get(i - i5);
            } else {
                tLObject = (TLObject) arrayList.get(i - i4);
            }
            if (i < wo5Var.d2 || i >= (i2 = wo5Var.e2)) {
                i2 = wo5Var.h2;
            }
            TLRPC.User X1 = ep7.s1(wo5Var.a).X1(Long.valueOf(tLObject instanceof TLRPC.TL_contact ? ((TLRPC.TL_contact) tLObject).user_id : tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.ChannelParticipant ? ug7.C1(((TLRPC.ChannelParticipant) tLObject).peer) : ((TLRPC.ChatParticipant) tLObject).user_id));
            if (X1 != null) {
                ov6Var.setCustomImageVisible(wo5Var.Y1.contains(Long.valueOf(X1.id)));
                ov6Var.c(X1, null, null, i != i2 - 1);
                return;
            }
            return;
        }
        if (i3 == 1) {
            lv6 lv6Var = (lv6) view;
            if (i == wo5Var.b2) {
                if ((!wo5Var.V1 || wo5Var.W1) && wo5Var.i2 == -1 && !arrayList.isEmpty()) {
                    r2 = true;
                }
                lv6Var.b(R.drawable.msg_link, 7, on6.M0(2131742908, null), r2);
                return;
            }
            return;
        }
        if (i3 == 2) {
            og5 og5Var = (og5) view;
            if (i == wo5Var.i2) {
                og5Var.setText(on6.M0(2131752300, null));
            } else if (i == wo5Var.f2) {
                if (wo5Var.a2) {
                    og5Var.setText(on6.M0(2131742244, null));
                } else {
                    og5Var.setText(on6.M0(2131749141, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [lv6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, og5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v5, types: [js4] */
    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        ov6 ov6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? lv6Var = new lv6(context, null);
                int i2 = j6c.Yg;
                lv6Var.a(i2, i2);
                lv6Var.setDividerColor(j6c.Pg);
                ov6Var = lv6Var;
            } else if (i == 2) {
                ?? og5Var = new og5(context, null);
                m7c.h(j6c.Sg, null, og5Var);
                og5Var.setTextColor(j6c.zh);
                ov6Var = og5Var;
            } else if (i == 3) {
                ?? view = new View(context);
                view.setLayoutParams(new on9(-1, cm.M(56.0f)));
                ov6Var = view;
            } else if (i != 5) {
                ov6Var = new View(context);
            } else {
                ?? js4Var = new js4(context, null);
                js4Var.setViewType(6);
                js4Var.setIsSingleCell(true);
                js4Var.e(j6c.Og, j6c.Ah, j6c.Sg);
                ov6Var = js4Var;
            }
        } else {
            ov6 ov6Var2 = new ov6(this.c, 6, 2, false, null);
            ov6Var2.setCustomRightImage(R.drawable.msg_invited);
            ov6Var2.setNameColor(j6c.v0(null, j6c.Wg, false));
            int v0 = j6c.v0(null, j6c.Ug, false);
            int v02 = j6c.v0(null, j6c.Yg, false);
            ov6Var2.S = true;
            ov6Var2.L = v0;
            ov6Var2.M = v02;
            ov6Var2.setDividerColor(j6c.Pg);
            ov6Var = ov6Var2;
        }
        return new lm9(ov6Var);
    }
}
