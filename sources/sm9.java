// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sm9 extends no9 {
    public final /* synthetic */ wm9 c;

    public sm9(wm9 wm9Var) {
        this.c = wm9Var;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.f == 3;
    }

    @Override // to9
    public final int b() {
        return this.c.S1.size() + 3;
    }

    @Override // to9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i != 1) {
            return i != 2 ? 3 : 2;
        }
        return 1;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        wm9 wm9Var = this.c;
        if (i2 == 3) {
            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) wm9Var.S1.get(i - 3);
            jla jlaVar = (jla) view;
            jlaVar.setBoost(tL_myBoost);
            jlaVar.c(wm9Var.R1.contains(tL_myBoost), false);
            return;
        }
        if (i2 == 2) {
            or5 or5Var = (or5) view;
            or5Var.setTextSize(15.0f);
            or5Var.setPadding(0, 0, 0, an.M(2.0f));
            or5Var.setText(qo6.M0(2131753250, null));
            return;
        }
        if (i2 == 0) {
            vm9 vm9Var = (vm9) view;
            wm9Var.V1 = vm9Var;
            TLRPC.Chat chat = wm9Var.T1;
            pj6 pj6Var = vm9Var.e;
            try {
                SpannableStringBuilder X2 = an.X2(qo6.G(jq0.b(), "BoostingReassignBoostTextPluralWithLink", chat == null ? "" : chat.title, "%3$s"));
                SpannableStringBuilder S2 = an.S2(qo6.M0(2131753275, "BoostingReassignBoostTextLink"), ord.Rc, 2, new qz0(wm9Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(X2, "%3$s");
                X2.replace(indexOf, indexOf + 4, (CharSequence) S2);
                pj6Var.setText(X2, TextView.BufferType.EDITABLE);
                pj6Var.post(new xr7(vm9Var, indexOf, (byte) 17));
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        wm9 wm9Var = this.c;
        if (i == 0) {
            vm9 vm9Var = new vm9(context);
            vm9Var.a(wm9Var.R1, wm9Var.T1);
            view = vm9Var;
        } else if (i != 1) {
            view = i != 2 ? i != 3 ? new View(context) : new jla(context, true, false, wm9Var.K0, true) : new or5(context, 22);
        } else {
            int i2 = ord.U6;
            view = new iva(context, ord.v0(null, i2, false), 0);
            qsd.h(i2, null, view);
        }
        return qz6.h(view, view, -1, -2);
    }
}
