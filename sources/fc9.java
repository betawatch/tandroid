// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fc9 extends be9 {
    public final /* synthetic */ jc9 c;

    public fc9(jc9 jc9Var) {
        this.c = jc9Var;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f == 3;
    }

    @Override // ie9
    public final int b() {
        return this.c.P1.size() + 3;
    }

    @Override // ie9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        jc9 jc9Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) jc9Var.P1.get(i - 3);
            haa haaVar = (haa) view;
            haaVar.setBoost(tL_myBoost);
            haaVar.c(jc9Var.O1.contains(tL_myBoost), false);
            return;
        }
        if (i2 == 2) {
            vj5 vj5Var = (vj5) view;
            vj5Var.setTextSize(15.0f);
            vj5Var.setPadding(0, 0, 0, ul.M(2.0f));
            vj5Var.setText(fg6.M0(2131753281, null));
            return;
        }
        if (i2 == 0) {
            ic9 ic9Var = (ic9) view;
            jc9Var.S1 = ic9Var;
            TLRPC.Chat chat = jc9Var.Q1;
            db6 db6Var = ic9Var.e;
            try {
                SpannableStringBuilder U2 = ul.U2(fg6.G(ro0.b(), "BoostingReassignBoostTextPluralWithLink", chat == null ? "" : chat.title, "%3$s"));
                SpannableStringBuilder P2 = ul.P2(fg6.M0(2131753306, "BoostingReassignBoostTextLink"), svb.Xc, 2, new dy0(jc9Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(U2, "%3$s");
                U2.replace(indexOf, indexOf + 4, (CharSequence) P2);
                db6Var.setText(U2, TextView.BufferType.EDITABLE);
                db6Var.post(new ej7(ic9Var, indexOf, (byte) 16));
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        jc9 jc9Var = this.c;
        if (i == 0) {
            ic9 ic9Var = new ic9(context);
            ic9Var.a(jc9Var.O1, jc9Var.Q1);
            view = ic9Var;
        } else if (i != 1) {
            view = i != 2 ? i != 3 ? new View(context) : new haa(context, true, false, jc9Var.H0, true) : new vj5(context, 22);
        } else {
            int i2 = svb.a7;
            view = new xja(context, svb.x0(null, i2, false), 0);
            qwb.h(i2, null, view);
        }
        return ez6.h(view, view, -1, -2);
    }
}
