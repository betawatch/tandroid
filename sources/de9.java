// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class de9 extends zf9 {
    public final /* synthetic */ he9 c;

    public de9(he9 he9Var) {
        this.c = he9Var;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return bh9Var.f == 3;
    }

    @Override // fg9
    public final int b() {
        return this.c.P1.size() + 3;
    }

    @Override // fg9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        he9 he9Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) he9Var.P1.get(i - 3);
            zba zbaVar = (zba) view;
            zbaVar.setBoost(tL_myBoost);
            zbaVar.c(he9Var.O1.contains(tL_myBoost), false);
            return;
        }
        if (i2 == 2) {
            tl5 tl5Var = (tl5) view;
            tl5Var.setTextSize(15.0f);
            tl5Var.setPadding(0, 0, 0, bm.M(2.0f));
            tl5Var.setText(fi6.M0(2131753282, null));
            return;
        }
        if (i2 == 0) {
            ge9 ge9Var = (ge9) view;
            he9Var.S1 = ge9Var;
            TLRPC.Chat chat = he9Var.Q1;
            dd6 dd6Var = ge9Var.e;
            try {
                SpannableStringBuilder V2 = bm.V2(fi6.G(xo0.b(), "BoostingReassignBoostTextPluralWithLink", chat == null ? "" : chat.title, "%3$s"));
                SpannableStringBuilder Q2 = bm.Q2(fi6.M0(2131753307, "BoostingReassignBoostTextLink"), vxb.Rc, 2, new iy0(he9Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(V2, "%3$s");
                V2.replace(indexOf, indexOf + 4, (CharSequence) Q2);
                dd6Var.setText(V2, TextView.BufferType.EDITABLE);
                dd6Var.post(new gi7(ge9Var, indexOf, (byte) 17));
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        he9 he9Var = this.c;
        if (i == 0) {
            ge9 ge9Var = new ge9(context);
            ge9Var.a(he9Var.O1, he9Var.Q1);
            view = ge9Var;
        } else if (i != 1) {
            view = i != 2 ? i != 3 ? new View(context) : new zba(context, true, false, he9Var.H0, true) : new tl5(context, 22);
        } else {
            int i2 = vxb.U6;
            view = new wla(context, vxb.v0(null, i2, false), 0);
            xyb.h(i2, null, view);
        }
        return a37.h(view, view, -1, -2);
    }
}
