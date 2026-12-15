// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ge9 extends cg9 {
    public final /* synthetic */ ke9 c;

    public ge9(ke9 ke9Var) {
        this.c = ke9Var;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return eh9Var.f == 3;
    }

    @Override // ig9
    public final int b() {
        return this.c.P1.size() + 3;
    }

    @Override // ig9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        ke9 ke9Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) ke9Var.P1.get(i - 3);
            cca ccaVar = (cca) view;
            ccaVar.setBoost(tL_myBoost);
            ccaVar.c(ke9Var.O1.contains(tL_myBoost), false);
            return;
        }
        if (i2 == 2) {
            vl5 vl5Var = (vl5) view;
            vl5Var.setTextSize(15.0f);
            vl5Var.setPadding(0, 0, 0, bm.M(2.0f));
            vl5Var.setText(hi6.M0(2131753282, null));
            return;
        }
        if (i2 == 0) {
            je9 je9Var = (je9) view;
            ke9Var.S1 = je9Var;
            TLRPC.Chat chat = ke9Var.Q1;
            fd6 fd6Var = je9Var.e;
            try {
                SpannableStringBuilder V2 = bm.V2(hi6.G(xo0.b(), "BoostingReassignBoostTextPluralWithLink", chat == null ? "" : chat.title, "%3$s"));
                SpannableStringBuilder Q2 = bm.Q2(hi6.M0(2131753307, "BoostingReassignBoostTextLink"), cyb.Rc, 2, new iy0(ke9Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(V2, "%3$s");
                V2.replace(indexOf, indexOf + 4, (CharSequence) Q2);
                fd6Var.setText(V2, TextView.BufferType.EDITABLE);
                fd6Var.post(new ji7(je9Var, indexOf, (byte) 17));
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        ke9 ke9Var = this.c;
        if (i == 0) {
            je9 je9Var = new je9(context);
            je9Var.a(ke9Var.O1, ke9Var.Q1);
            view = je9Var;
        } else if (i != 1) {
            view = i != 2 ? i != 3 ? new View(context) : new cca(context, true, false, ke9Var.H0, true) : new vl5(context, 22);
        } else {
            int i2 = cyb.U6;
            view = new zla(context, cyb.v0(null, i2, false), 0);
            ezb.h(i2, null, view);
        }
        return d37.h(view, view, -1, -2);
    }
}
