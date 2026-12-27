// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tl9 extends on9 {
    public final /* synthetic */ xl9 c;

    public tl9(xl9 xl9Var) {
        this.c = xl9Var;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f == 3;
    }

    @Override // un9
    public final int b() {
        return this.c.S1.size() + 3;
    }

    @Override // un9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        xl9 xl9Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) xl9Var.S1.get(i - 3);
            jka jkaVar = (jka) view;
            jkaVar.setBoost(tL_myBoost);
            jkaVar.c(xl9Var.R1.contains(tL_myBoost), false);
            return;
        }
        if (i2 == 2) {
            mr5 mr5Var = (mr5) view;
            mr5Var.setTextSize(15.0f);
            mr5Var.setPadding(0, 0, 0, an.M(2.0f));
            mr5Var.setText(oo6.M0(2131753250, null));
            return;
        }
        if (i2 == 0) {
            wl9 wl9Var = (wl9) view;
            xl9Var.V1 = wl9Var;
            TLRPC.Chat chat = xl9Var.T1;
            nj6 nj6Var = wl9Var.e;
            try {
                SpannableStringBuilder X2 = an.X2(oo6.G(jq0.b(), "BoostingReassignBoostTextPluralWithLink", chat == null ? "" : chat.title, "%3$s"));
                SpannableStringBuilder S2 = an.S2(oo6.M0(2131753275, "BoostingReassignBoostTextLink"), fqd.Rc, 2, new qz0(xl9Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(X2, "%3$s");
                X2.replace(indexOf, indexOf + 4, (CharSequence) S2);
                nj6Var.setText(X2, TextView.BufferType.EDITABLE);
                nj6Var.post(new jr7(wl9Var, indexOf, (byte) 17));
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        xl9 xl9Var = this.c;
        if (i == 0) {
            wl9 wl9Var = new wl9(context);
            wl9Var.a(xl9Var.R1, xl9Var.T1);
            view = wl9Var;
        } else if (i != 1) {
            view = i != 2 ? i != 3 ? new View(context) : new jka(context, true, false, xl9Var.K0, true) : new mr5(context, 22);
        } else {
            int i2 = fqd.U6;
            view = new iua(context, fqd.v0(null, i2, false), 0);
            hrd.h(i2, null, view);
        }
        return cz6.h(view, view, -1, -2);
    }
}
