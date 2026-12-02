// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class oa9 extends lc9 {
    public final /* synthetic */ sa9 c;

    public oa9(sa9 sa9Var) {
        this.c = sa9Var;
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
        sa9 sa9Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) sa9Var.P1.get(i - 3);
            p8a p8aVar = (p8a) view;
            p8aVar.setBoost(tL_myBoost);
            p8aVar.c(sa9Var.O1.contains(tL_myBoost), false);
            return;
        }
        if (i2 == 2) {
            gj5 gj5Var = (gj5) view;
            gj5Var.setTextSize(15.0f);
            gj5Var.setPadding(0, 0, 0, ol.M(2.0f));
            gj5Var.setText(pf6.M0(2131753280, null));
            return;
        }
        if (i2 == 0) {
            ra9 ra9Var = (ra9) view;
            sa9Var.S1 = ra9Var;
            TLRPC.Chat chat = sa9Var.Q1;
            na6 na6Var = ra9Var.e;
            try {
                SpannableStringBuilder T2 = ol.T2(pf6.G(lo0.b(), "BoostingReassignBoostTextPluralWithLink", chat == null ? "" : chat.title, "%3$s"));
                SpannableStringBuilder O2 = ol.O2(pf6.M0(2131753305, "BoostingReassignBoostTextLink"), xtb.Xc, 2, new xx0(sa9Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(T2, "%3$s");
                T2.replace(indexOf, indexOf + 4, (CharSequence) O2);
                na6Var.setText(T2, TextView.BufferType.EDITABLE);
                na6Var.post(new ni7(ra9Var, indexOf, (byte) 14));
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        sa9 sa9Var = this.c;
        if (i == 0) {
            ra9 ra9Var = new ra9(context);
            ra9Var.a(sa9Var.O1, sa9Var.Q1);
            view = ra9Var;
        } else if (i != 1) {
            view = i != 2 ? i != 3 ? new View(context) : new p8a(context, true, false, sa9Var.H0, true) : new gj5(context, 22);
        } else {
            int i2 = xtb.a7;
            view = new fia(context, xtb.w0(null, i2, false), 0);
            vub.h(i2, null, view);
        }
        return ny6.h(view, view, -1, -2);
    }
}
