// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dh5 extends qb9 {
    public final Context c;
    public final /* synthetic */ gh5 d;

    public dh5(gh5 gh5Var, Context context) {
        this.d = gh5Var;
        this.c = context;
    }

    @Override // vb9
    public final void A(rc9 rc9Var) {
        View view = rc9Var.a;
        if (view instanceof nn6) {
            ((nn6) view).a();
        }
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        View view = rc9Var.a;
        if ((view instanceof nn6) && this.d.Y1.contains(Long.valueOf(((nn6) view).getUserId()))) {
            return false;
        }
        int i = rc9Var.f;
        return i == 0 || i == 1;
    }

    @Override // vb9
    public final int b() {
        return this.d.k2;
    }

    @Override // vb9
    public final int d(int i) {
        gh5 gh5Var = this.d;
        if (i >= gh5Var.d2 && i < gh5Var.e2) {
            return 0;
        }
        if (i >= gh5Var.g2 && i < gh5Var.h2) {
            return 0;
        }
        if (i == gh5Var.b2) {
            return 1;
        }
        if (i == gh5Var.i2 || i == gh5Var.f2) {
            return 2;
        }
        if (i == 0) {
            return 3;
        }
        if (i == gh5Var.c2) {
            return 4;
        }
        return i == gh5Var.j2 ? 5 : 0;
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        TLObject tLObject;
        int i2;
        gh5 gh5Var = this.d;
        ArrayList arrayList = gh5Var.Q1;
        int i3 = rc9Var.f;
        View view = rc9Var.a;
        if (i3 == 0) {
            nn6 nn6Var = (nn6) view;
            nn6Var.setTag(Integer.valueOf(i));
            int i4 = gh5Var.d2;
            if (i < i4 || i >= gh5Var.e2) {
                int i5 = gh5Var.g2;
                tLObject = (i < i5 || i >= gh5Var.h2) ? null : (TLObject) gh5Var.R1.get(i - i5);
            } else {
                tLObject = (TLObject) arrayList.get(i - i4);
            }
            if (i < gh5Var.d2 || i >= (i2 = gh5Var.e2)) {
                i2 = gh5Var.h2;
            }
            s8d b2 = gg7.w1(gh5Var.a).b2(Long.valueOf(tLObject instanceof jub ? ((jub) tLObject).user_id : tLObject instanceof s8d ? ((s8d) tLObject).id : tLObject instanceof TLRPC.ChannelParticipant ? z77.G1(((TLRPC.ChannelParticipant) tLObject).peer) : ((ksb) tLObject).user_id));
            if (b2 != null) {
                nn6Var.setCustomImageVisible(gh5Var.Y1.contains(Long.valueOf(b2.id)));
                nn6Var.c(b2, null, null, i != i2 - 1);
                return;
            }
            return;
        }
        if (i3 == 1) {
            kn6 kn6Var = (kn6) view;
            if (i == gh5Var.b2) {
                if ((!gh5Var.V1 || gh5Var.W1) && gh5Var.i2 == -1 && !arrayList.isEmpty()) {
                    r2 = true;
                }
                kn6Var.b(R.drawable.msg_link, 7, rf6.M0(2131742798, null), r2);
                return;
            }
            return;
        }
        if (i3 == 2) {
            qa5 qa5Var = (qa5) view;
            if (i == gh5Var.i2) {
                qa5Var.setText(rf6.M0(2131752265, null));
            } else if (i == gh5Var.f2) {
                if (gh5Var.a2) {
                    qa5Var.setText(rf6.M0(2131742134, null));
                } else {
                    qa5Var.setText(rf6.M0(2131749098, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [kn6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, qa5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v5, types: [zm4] */
    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        nn6 nn6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? kn6Var = new kn6(context, null);
                int i2 = ave.Yg;
                kn6Var.a(i2, i2);
                kn6Var.setDividerColor(ave.Pg);
                nn6Var = kn6Var;
            } else if (i == 2) {
                ?? qa5Var = new qa5(context, null);
                bwe.h(ave.Sg, null, qa5Var);
                qa5Var.setTextColor(ave.zh);
                nn6Var = qa5Var;
            } else if (i == 3) {
                ?? view = new View(context);
                view.setLayoutParams(new dc9(-1, pm.M(56.0f)));
                nn6Var = view;
            } else if (i != 5) {
                nn6Var = new View(context);
            } else {
                ?? zm4Var = new zm4(context, null);
                zm4Var.setViewType(6);
                zm4Var.setIsSingleCell(true);
                zm4Var.e(ave.Og, ave.Ah, ave.Sg);
                nn6Var = zm4Var;
            }
        } else {
            nn6 nn6Var2 = new nn6(6, 2, null, this.c, false);
            nn6Var2.setCustomRightImage(R.drawable.msg_invited);
            nn6Var2.setNameColor(ave.v0(null, ave.Wg, false));
            int v0 = ave.v0(null, ave.Ug, false);
            int v02 = ave.v0(null, ave.Yg, false);
            nn6Var2.S = true;
            nn6Var2.L = v0;
            nn6Var2.M = v02;
            nn6Var2.setDividerColor(ave.Pg);
            nn6Var = nn6Var2;
        }
        return new bb9(nn6Var);
    }
}
