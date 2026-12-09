// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class aj1 extends FrameLayout implements fwb {
    public final fb8 a;
    public final zi1 b;
    public final qua c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ hj1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj1(hj1 hj1Var, Activity activity) {
        super(activity);
        iwb iwbVar;
        int i;
        iwb iwbVar2;
        this.h = hj1Var;
        Context context = getContext();
        iwbVar = ((e) hj1Var).resourceProvider;
        fb8 fb8Var = new fb8(context, iwbVar);
        this.a = fb8Var;
        fb8Var.setProgressToGradient(1.0f);
        fb8Var.G = true;
        addView(fb8Var, k1f.e(-1, -1, dv7.D1));
        Context context2 = getContext();
        i = ((e) hj1Var).currentAccount;
        long j = hj1Var.a;
        iwbVar2 = ((e) hj1Var).resourceProvider;
        zi1 zi1Var = new zi1(this, context2, i, j, iwbVar2);
        this.b = zi1Var;
        boolean z = hj1Var.d;
        addView(zi1Var, k1f.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (hj1Var instanceof qh5) {
            qua quaVar = new qua(getContext());
            this.c = quaVar;
            quaVar.setGravity(19);
            int i2 = nwb.A8;
            quaVar.setTextColor(hj1Var.getThemedColor(i2));
            quaVar.setTypeface(bm.o());
            quaVar.l(kh6.M0(2131752525, null), false);
            quaVar.setAlpha(0.0f);
            a();
            addView(quaVar, k1f.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(nwb.g0(nwb.r1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(zi1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor((hj1Var.d && hj1Var.s == -1) ? hj1Var.getThemedColor(i2) : -1);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = hj1Var.c;
            textView.setText(bm.V2(kh6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(kh6.M0(2131753339, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, k1f.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, k1f.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (bm.R1() || !z) ? 20 : 18;
        qua quaVar = this.c;
        quaVar.setTextSize(i);
        if (bm.R1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        quaVar.setTranslationY(bm.M(f));
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.A8));
    }

    @Override // fwb
    public final void updateColors() {
        qua quaVar = this.c;
        if (quaVar != null) {
            hj1 hj1Var = this.h;
            int i = -1;
            quaVar.setTextColor((!hj1Var.d || hj1Var.s == -1) ? hj1Var.getThemedColor(nwb.A8) : -1);
            if (hj1Var.d && hj1Var.s == -1) {
                i = hj1Var.getThemedColor(nwb.A8);
            }
            this.e.setTextColor(i);
        }
    }
}
