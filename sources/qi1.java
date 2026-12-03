// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qi1 extends FrameLayout implements otb {
    public final k88 a;
    public final pi1 b;
    public final tra c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ xi1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi1(xi1 xi1Var, Activity activity) {
        super(activity);
        rtb rtbVar;
        int i;
        rtb rtbVar2;
        this.h = xi1Var;
        Context context = getContext();
        rtbVar = ((e) xi1Var).resourceProvider;
        k88 k88Var = new k88(context, rtbVar);
        this.a = k88Var;
        k88Var.setProgressToGradient(1.0f);
        k88Var.G = true;
        addView(k88Var, sye.e(-1, -1, ds7.D1));
        Context context2 = getContext();
        i = ((e) xi1Var).currentAccount;
        long j = xi1Var.a;
        rtbVar2 = ((e) xi1Var).resourceProvider;
        pi1 pi1Var = new pi1(this, context2, i, j, rtbVar2);
        this.b = pi1Var;
        boolean z = xi1Var.d;
        addView(pi1Var, sye.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (xi1Var instanceof xf5) {
            tra traVar = new tra(getContext());
            this.c = traVar;
            traVar.setGravity(19);
            int i2 = wtb.A8;
            traVar.setTextColor(xi1Var.getThemedColor(i2));
            traVar.setTypeface(ol.o());
            traVar.l(of6.M0(2131752524, null), false);
            traVar.setAlpha(0.0f);
            a();
            addView(traVar, sye.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(wtb.g0(wtb.p1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(pi1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor((xi1Var.d && xi1Var.s == -1) ? xi1Var.getThemedColor(i2) : -1);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = xi1Var.c;
            textView.setText(ol.T2(of6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(of6.M0(2131753338, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, sye.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, sye.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (ol.P1() || !z) ? 20 : 18;
        tra traVar = this.c;
        traVar.setTextSize(i);
        if (ol.P1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        traVar.setTranslationY(ol.M(f));
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.A8));
    }

    @Override // otb
    public final void updateColors() {
        tra traVar = this.c;
        if (traVar != null) {
            xi1 xi1Var = this.h;
            int i = -1;
            traVar.setTextColor((!xi1Var.d || xi1Var.s == -1) ? xi1Var.getThemedColor(wtb.A8) : -1);
            if (xi1Var.d && xi1Var.s == -1) {
                i = xi1Var.getThemedColor(wtb.A8);
            }
            this.e.setTextColor(i);
        }
    }
}
