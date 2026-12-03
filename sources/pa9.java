// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class pa9 extends lc9 {
    public final /* synthetic */ ta9 c;

    public pa9(ta9 ta9Var) {
        this.c = ta9Var;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f == 3;
    }

    @Override // sc9
    public final int b() {
        return this.c.P1.size() + 3;
    }

    @Override // sc9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        ta9 ta9Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) ta9Var.P1.get(i - 3);
            p8a p8aVar = (p8a) view;
            p8aVar.setBoost(tL_myBoost);
            p8aVar.c(ta9Var.O1.contains(tL_myBoost), false);
            return;
        }
        if (i2 == 2) {
            hj5 hj5Var = (hj5) view;
            hj5Var.setTextSize(15.0f);
            hj5Var.setPadding(0, 0, 0, pl.M(2.0f));
            hj5Var.setText(qf6.M0(2131753280, null));
            return;
        }
        if (i2 == 0) {
            sa9 sa9Var = (sa9) view;
            ta9Var.S1 = sa9Var;
            TLRPC.Chat chat = ta9Var.Q1;
            oa6 oa6Var = sa9Var.e;
            try {
                SpannableStringBuilder U2 = pl.U2(qf6.G(mo0.b(), "BoostingReassignBoostTextPluralWithLink", chat == null ? "" : chat.title, "%3$s"));
                SpannableStringBuilder P2 = pl.P2(qf6.M0(2131753305, "BoostingReassignBoostTextLink"), wtb.Xc, 2, new yx0(ta9Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(U2, "%3$s");
                U2.replace(indexOf, indexOf + 4, (CharSequence) P2);
                oa6Var.setText(U2, TextView.BufferType.EDITABLE);
                oa6Var.post(new oi7(sa9Var, indexOf, (byte) 14));
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        ta9 ta9Var = this.c;
        if (i == 0) {
            sa9 sa9Var = new sa9(context);
            sa9Var.a(ta9Var.O1, ta9Var.Q1);
            view = sa9Var;
        } else if (i != 1) {
            view = i != 2 ? i != 3 ? new View(context) : new p8a(context, true, false, ta9Var.H0, true) : new hj5(context, 22);
        } else {
            int i2 = wtb.a7;
            view = new fia(context, wtb.w0(null, i2, false), 0);
            uub.h(i2, null, view);
        }
        return x07.h(view, view, -1, -2);
    }
}
