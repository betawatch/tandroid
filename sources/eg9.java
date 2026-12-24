// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class eg9 extends ai9 {
    public final /* synthetic */ ig9 c;

    public eg9(ig9 ig9Var) {
        this.c = ig9Var;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.f == 3;
    }

    @Override // gi9
    public final int b() {
        return this.c.P1.size() + 3;
    }

    @Override // gi9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        ig9 ig9Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) ig9Var.P1.get(i - 3);
            aea aeaVar = (aea) view;
            aeaVar.setBoost(tL_myBoost);
            aeaVar.c(ig9Var.O1.contains(tL_myBoost), false);
            return;
        }
        if (i2 == 2) {
            jm5 jm5Var = (jm5) view;
            jm5Var.setTextSize(15.0f);
            jm5Var.setPadding(0, 0, 0, bm.M(2.0f));
            jm5Var.setText(wi6.M0(2131753282, null));
            return;
        }
        if (i2 == 0) {
            hg9 hg9Var = (hg9) view;
            ig9Var.S1 = hg9Var;
            TLRPC.Chat chat = ig9Var.Q1;
            ud6 ud6Var = hg9Var.e;
            try {
                SpannableStringBuilder W2 = bm.W2(wi6.G(vo0.b(), "BoostingReassignBoostTextPluralWithLink", chat == null ? "" : chat.title, "%3$s"));
                SpannableStringBuilder R2 = bm.R2(wi6.M0(2131753307, "BoostingReassignBoostTextLink"), p0c.Rc, 2, new ey0(ig9Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(W2, "%3$s");
                W2.replace(indexOf, indexOf + 4, (CharSequence) R2);
                ud6Var.setText(W2, TextView.BufferType.EDITABLE);
                ud6Var.post(new cm7(hg9Var, indexOf, (byte) 17));
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        ig9 ig9Var = this.c;
        if (i == 0) {
            hg9 hg9Var = new hg9(context);
            hg9Var.a(ig9Var.O1, ig9Var.Q1);
            view = hg9Var;
        } else if (i != 1) {
            view = i != 2 ? i != 3 ? new View(context) : new aea(context, true, false, ig9Var.H0, true) : new jm5(context, 22);
        } else {
            int i2 = p0c.U6;
            view = new aoa(context, p0c.v0(null, i2, false), 0);
            r1c.h(i2, null, view);
        }
        return j47.h(view, view, -1, -2);
    }
}
