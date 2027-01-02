// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hf5 extends z79 {
    public final Context c;
    public final /* synthetic */ kf5 d;

    public hf5(kf5 kf5Var, Context context) {
        this.d = kf5Var;
        this.c = context;
    }

    @Override // d89
    public final void A(z89 z89Var) {
        View view = z89Var.a;
        if (view instanceof il6) {
            ((il6) view).a();
        }
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        View view = z89Var.a;
        if ((view instanceof il6) && this.d.Y1.contains(Long.valueOf(((il6) view).getUserId()))) {
            return false;
        }
        int i = z89Var.f;
        return i == 0 || i == 1;
    }

    @Override // d89
    public final int b() {
        return this.d.k2;
    }

    @Override // d89
    public final int d(int i) {
        kf5 kf5Var = this.d;
        if (i >= kf5Var.d2 && i < kf5Var.e2) {
            return 0;
        }
        if (i >= kf5Var.g2 && i < kf5Var.h2) {
            return 0;
        }
        if (i == kf5Var.b2) {
            return 1;
        }
        if (i == kf5Var.i2 || i == kf5Var.f2) {
            return 2;
        }
        if (i == 0) {
            return 3;
        }
        if (i == kf5Var.c2) {
            return 4;
        }
        return i == kf5Var.j2 ? 5 : 0;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        TLObject tLObject;
        int i2;
        kf5 kf5Var = this.d;
        ArrayList arrayList = kf5Var.Q1;
        int i3 = z89Var.f;
        View view = z89Var.a;
        if (i3 == 0) {
            il6 il6Var = (il6) view;
            il6Var.setTag(Integer.valueOf(i));
            int i4 = kf5Var.d2;
            if (i < i4 || i >= kf5Var.e2) {
                int i5 = kf5Var.g2;
                tLObject = (i < i5 || i >= kf5Var.h2) ? null : (TLObject) kf5Var.R1.get(i - i5);
            } else {
                tLObject = (TLObject) arrayList.get(i - i4);
            }
            if (i < kf5Var.d2 || i >= (i2 = kf5Var.e2)) {
                i2 = kf5Var.h2;
            }
            w8d b2 = rd7.w1(kf5Var.a).b2(Long.valueOf(tLObject instanceof ppb ? ((ppb) tLObject).user_id : tLObject instanceof w8d ? ((w8d) tLObject).id : tLObject instanceof TLRPC.ChannelParticipant ? n57.G1(((TLRPC.ChannelParticipant) tLObject).peer) : ((qnb) tLObject).user_id));
            if (b2 != null) {
                il6Var.setCustomImageVisible(kf5Var.Y1.contains(Long.valueOf(b2.id)));
                il6Var.c(b2, null, null, i != i2 - 1);
                return;
            }
            return;
        }
        if (i3 == 1) {
            fl6 fl6Var = (fl6) view;
            if (i == kf5Var.b2) {
                if ((!kf5Var.V1 || kf5Var.W1) && kf5Var.i2 == -1 && !arrayList.isEmpty()) {
                    r2 = true;
                }
                fl6Var.b(R.drawable.msg_link, 7, md6.M0(2131742736, null), r2);
                return;
            }
            return;
        }
        if (i3 == 2) {
            u85 u85Var = (u85) view;
            if (i == kf5Var.i2) {
                u85Var.setText(md6.M0(2131752265, null));
            } else if (i == kf5Var.f2) {
                if (kf5Var.a2) {
                    u85Var.setText(md6.M0(2131742072, null));
                } else {
                    u85Var.setText(md6.M0(2131749098, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [fl6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, u85] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v5, types: [fl4] */
    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        il6 il6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? fl6Var = new fl6(context, null);
                int i2 = eve.Yg;
                fl6Var.a(i2, i2);
                fl6Var.setDividerColor(eve.Pg);
                il6Var = fl6Var;
            } else if (i == 2) {
                ?? u85Var = new u85(context, null);
                fwe.h(eve.Sg, null, u85Var);
                u85Var.setTextColor(eve.zh);
                il6Var = u85Var;
            } else if (i == 3) {
                ?? view = new View(context);
                view.setLayoutParams(new l89(-1, pm.M(56.0f)));
                il6Var = view;
            } else if (i != 5) {
                il6Var = new View(context);
            } else {
                ?? fl4Var = new fl4(context, null);
                fl4Var.setViewType(6);
                fl4Var.setIsSingleCell(true);
                fl4Var.e(eve.Og, eve.Ah, eve.Sg);
                il6Var = fl4Var;
            }
        } else {
            il6 il6Var2 = new il6(6, 2, null, this.c, false);
            il6Var2.setCustomRightImage(R.drawable.msg_invited);
            il6Var2.setNameColor(eve.v0(null, eve.Wg, false));
            int v0 = eve.v0(null, eve.Ug, false);
            int v02 = eve.v0(null, eve.Yg, false);
            il6Var2.S = true;
            il6Var2.L = v0;
            il6Var2.M = v02;
            il6Var2.setDividerColor(eve.Pg);
            il6Var = il6Var2;
        }
        return new k79(il6Var);
    }
}
