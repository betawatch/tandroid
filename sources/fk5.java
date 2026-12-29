// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fk5 extends bh9 {
    public final Context c;
    public final /* synthetic */ ik5 d;

    public fk5(ik5 ik5Var, Context context) {
        this.d = ik5Var;
        this.c = context;
    }

    @Override // gh9
    public final void A(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof fr6) {
            ((fr6) view).a();
        }
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        View view = ci9Var.a;
        if ((view instanceof fr6) && this.d.Y1.contains(Long.valueOf(((fr6) view).getUserId()))) {
            return false;
        }
        int i = ci9Var.f;
        return i == 0 || i == 1;
    }

    @Override // gh9
    public final int b() {
        return this.d.k2;
    }

    @Override // gh9
    public final int d(int i) {
        ik5 ik5Var = this.d;
        if (i >= ik5Var.d2 && i < ik5Var.e2) {
            return 0;
        }
        if (i >= ik5Var.g2 && i < ik5Var.h2) {
            return 0;
        }
        if (i == ik5Var.b2) {
            return 1;
        }
        if (i == ik5Var.i2 || i == ik5Var.f2) {
            return 2;
        }
        if (i == 0) {
            return 3;
        }
        if (i == ik5Var.c2) {
            return 4;
        }
        return i == ik5Var.j2 ? 5 : 0;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        TLObject tLObject;
        int i2;
        ik5 ik5Var = this.d;
        ArrayList arrayList = ik5Var.Q1;
        int i3 = ci9Var.f;
        View view = ci9Var.a;
        if (i3 == 0) {
            fr6 fr6Var = (fr6) view;
            fr6Var.setTag(Integer.valueOf(i));
            int i4 = ik5Var.d2;
            if (i < i4 || i >= ik5Var.e2) {
                int i5 = ik5Var.g2;
                tLObject = (i < i5 || i >= ik5Var.h2) ? null : (TLObject) ik5Var.R1.get(i - i5);
            } else {
                tLObject = (TLObject) arrayList.get(i - i4);
            }
            if (i < ik5Var.d2 || i >= (i2 = ik5Var.e2)) {
                i2 = ik5Var.h2;
            }
            k2d b2 = mk7.w1(ik5Var.a).b2(Long.valueOf(tLObject instanceof zzb ? ((zzb) tLObject).user_id : tLObject instanceof k2d ? ((k2d) tLObject).id : tLObject instanceof TLRPC.ChannelParticipant ? dc7.G1(((TLRPC.ChannelParticipant) tLObject).peer) : ((TLRPC.ChatParticipant) tLObject).user_id));
            if (b2 != null) {
                fr6Var.setCustomImageVisible(ik5Var.Y1.contains(Long.valueOf(b2.id)));
                fr6Var.c(b2, null, null, i != i2 - 1);
                return;
            }
            return;
        }
        if (i3 == 1) {
            br6 br6Var = (br6) view;
            if (i == ik5Var.b2) {
                if ((!ik5Var.V1 || ik5Var.W1) && ik5Var.i2 == -1 && !arrayList.isEmpty()) {
                    r2 = true;
                }
                br6Var.b(R.drawable.msg_link, 7, fj6.M0(2131742800, null), r2);
                return;
            }
            return;
        }
        if (i3 == 2) {
            kd5 kd5Var = (kd5) view;
            if (i == ik5Var.i2) {
                kd5Var.setText(fj6.M0(2131752265, null));
            } else if (i == ik5Var.f2) {
                if (ik5Var.a2) {
                    kd5Var.setText(fj6.M0(2131742136, null));
                } else {
                    kd5Var.setText(fj6.M0(2131749098, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [br6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, kd5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v5, types: [lp4] */
    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        fr6 fr6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? br6Var = new br6(context, null);
                int i2 = yle.Yg;
                br6Var.a(i2, i2);
                br6Var.setDividerColor(yle.Pg);
                fr6Var = br6Var;
            } else if (i == 2) {
                ?? kd5Var = new kd5(context, null);
                ane.h(yle.Sg, null, kd5Var);
                kd5Var.setTextColor(yle.zh);
                fr6Var = kd5Var;
            } else if (i == 3) {
                ?? view = new View(context);
                view.setLayoutParams(new oh9(-1, nm.M(56.0f)));
                fr6Var = view;
            } else if (i != 5) {
                fr6Var = new View(context);
            } else {
                ?? lp4Var = new lp4(context, null);
                lp4Var.setViewType(6);
                lp4Var.setIsSingleCell(true);
                lp4Var.e(yle.Og, yle.Ah, yle.Sg);
                fr6Var = lp4Var;
            }
        } else {
            fr6 fr6Var2 = new fr6(6, 2, null, this.c, false);
            fr6Var2.setCustomRightImage(R.drawable.msg_invited);
            fr6Var2.setNameColor(yle.v0(null, yle.Wg, false));
            int v0 = yle.v0(null, yle.Ug, false);
            int v02 = yle.v0(null, yle.Yg, false);
            fr6Var2.S = true;
            fr6Var2.L = v0;
            fr6Var2.M = v02;
            fr6Var2.setDividerColor(yle.Pg);
            fr6Var = fr6Var2;
        }
        return new mg9(fr6Var);
    }
}
