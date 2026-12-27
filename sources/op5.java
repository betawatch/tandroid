// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class op5 extends on9 {
    public final Context c;
    public final /* synthetic */ sp5 d;

    public op5(sp5 sp5Var, Context context) {
        this.d = sp5Var;
        this.c = context;
    }

    @Override // un9
    public final void A(qo9 qo9Var) {
        View view = qo9Var.a;
        if (view instanceof qw6) {
            ((qw6) view).a();
        }
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        View view = qo9Var.a;
        if ((view instanceof qw6) && this.d.Y1.contains(Long.valueOf(((qw6) view).getUserId()))) {
            return false;
        }
        int i = qo9Var.f;
        return i == 0 || i == 1;
    }

    @Override // un9
    public final int b() {
        return this.d.k2;
    }

    @Override // un9
    public final int d(int i) {
        sp5 sp5Var = this.d;
        if (i >= sp5Var.d2 && i < sp5Var.e2) {
            return 0;
        }
        if (i >= sp5Var.g2 && i < sp5Var.h2) {
            return 0;
        }
        if (i == sp5Var.b2) {
            return 1;
        }
        if (i == sp5Var.i2 || i == sp5Var.f2) {
            return 2;
        }
        if (i == 0) {
            return 3;
        }
        if (i == sp5Var.c2) {
            return 4;
        }
        return i == sp5Var.j2 ? 5 : 0;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        TLObject tLObject;
        int i2;
        sp5 sp5Var = this.d;
        ArrayList arrayList = sp5Var.Q1;
        int i3 = qo9Var.f;
        View view = qo9Var.a;
        if (i3 == 0) {
            qw6 qw6Var = (qw6) view;
            qw6Var.setTag(Integer.valueOf(i));
            int i4 = sp5Var.d2;
            if (i < i4 || i >= sp5Var.e2) {
                int i5 = sp5Var.g2;
                tLObject = (i < i5 || i >= sp5Var.h2) ? null : (TLObject) sp5Var.R1.get(i - i5);
            } else {
                tLObject = (TLObject) arrayList.get(i - i4);
            }
            if (i < sp5Var.d2 || i >= (i2 = sp5Var.e2)) {
                i2 = sp5Var.h2;
            }
            TLRPC.User b2 = wp7.w1(sp5Var.a).b2(Long.valueOf(tLObject instanceof TLRPC.TL_contact ? ((TLRPC.TL_contact) tLObject).user_id : tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.ChannelParticipant ? hh7.F1(((TLRPC.ChannelParticipant) tLObject).peer) : ((TLRPC.ChatParticipant) tLObject).user_id));
            if (b2 != null) {
                qw6Var.setCustomImageVisible(sp5Var.Y1.contains(Long.valueOf(b2.id)));
                qw6Var.c(b2, null, null, i != i2 - 1);
                return;
            }
            return;
        }
        if (i3 == 1) {
            mw6 mw6Var = (mw6) view;
            if (i == sp5Var.b2) {
                if ((!sp5Var.V1 || sp5Var.W1) && sp5Var.i2 == -1 && !arrayList.isEmpty()) {
                    r2 = true;
                }
                mw6Var.b(R.drawable.msg_link, 7, oo6.M0(2131742835, null), r2);
                return;
            }
            return;
        }
        if (i3 == 2) {
            kh5 kh5Var = (kh5) view;
            if (i == sp5Var.i2) {
                kh5Var.setText(oo6.M0(2131752265, null));
            } else if (i == sp5Var.f2) {
                if (sp5Var.a2) {
                    kh5Var.setText(oo6.M0(2131742171, null));
                } else {
                    kh5Var.setText(oo6.M0(2131749098, null));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [mw6] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.view.View, kh5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v5, types: [ht4] */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        qw6 qw6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? mw6Var = new mw6(context, null);
                int i2 = fqd.Yg;
                mw6Var.a(i2, i2);
                mw6Var.setDividerColor(fqd.Pg);
                qw6Var = mw6Var;
            } else if (i == 2) {
                ?? kh5Var = new kh5(context, null);
                hrd.h(fqd.Sg, null, kh5Var);
                kh5Var.setTextColor(fqd.zh);
                qw6Var = kh5Var;
            } else if (i == 3) {
                ?? view = new View(context);
                view.setLayoutParams(new co9(-1, an.M(56.0f)));
                qw6Var = view;
            } else if (i != 5) {
                qw6Var = new View(context);
            } else {
                ?? ht4Var = new ht4(context, null);
                ht4Var.setViewType(6);
                ht4Var.setIsSingleCell(true);
                ht4Var.e(fqd.Og, fqd.Ah, fqd.Sg);
                qw6Var = ht4Var;
            }
        } else {
            qw6 qw6Var2 = new qw6(6, 2, null, this.c, false);
            qw6Var2.setCustomRightImage(R.drawable.msg_invited);
            qw6Var2.setNameColor(fqd.v0(null, fqd.Wg, false));
            int v0 = fqd.v0(null, fqd.Ug, false);
            int v02 = fqd.v0(null, fqd.Yg, false);
            qw6Var2.S = true;
            qw6Var2.L = v0;
            qw6Var2.M = v02;
            qw6Var2.setDividerColor(fqd.Pg);
            qw6Var = qw6Var2;
        }
        return new zm9(qw6Var);
    }
}
