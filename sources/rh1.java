// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rh1 extends FrameLayout implements qrb {
    public final r68 a;
    public final qh1 b;
    public final xpa c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ yh1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh1(yh1 yh1Var, Activity activity) {
        super(activity);
        trb trbVar;
        int i;
        trb trbVar2;
        this.h = yh1Var;
        Context context = getContext();
        trbVar = ((e) yh1Var).resourceProvider;
        r68 r68Var = new r68(context, trbVar);
        this.a = r68Var;
        r68Var.setProgressToGradient(1.0f);
        r68Var.G = true;
        addView(r68Var, rwe.e(-1, -1, lq7.D1));
        Context context2 = getContext();
        i = ((e) yh1Var).currentAccount;
        long j = yh1Var.a;
        trbVar2 = ((e) yh1Var).resourceProvider;
        qh1 qh1Var = new qh1(this, context2, i, j, trbVar2);
        this.b = qh1Var;
        boolean z = yh1Var.d;
        addView(qh1Var, rwe.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (yh1Var instanceof fe5) {
            xpa xpaVar = new xpa(getContext());
            this.c = xpaVar;
            xpaVar.setGravity(19);
            int i2 = xrb.A8;
            xpaVar.setTextColor(yh1Var.getThemedColor(i2));
            xpaVar.setTypeface(hl.o());
            xpaVar.l(xd6.M0(2131752524, null), false);
            xpaVar.setAlpha(0.0f);
            a();
            addView(xpaVar, rwe.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(xrb.g0(xrb.p1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(qh1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor((yh1Var.d && yh1Var.s == -1) ? yh1Var.getThemedColor(i2) : -1);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = yh1Var.c;
            textView.setText(hl.T2(xd6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(xd6.M0(2131753338, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, rwe.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, rwe.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (hl.P1() || !z) ? 20 : 18;
        xpa xpaVar = this.c;
        xpaVar.setTextSize(i);
        if (hl.P1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        xpaVar.setTranslationY(hl.M(f));
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.A8));
    }

    @Override // qrb
    public final void updateColors() {
        xpa xpaVar = this.c;
        if (xpaVar != null) {
            yh1 yh1Var = this.h;
            int i = -1;
            xpaVar.setTextColor((!yh1Var.d || yh1Var.s == -1) ? yh1Var.getThemedColor(xrb.A8) : -1);
            if (yh1Var.d && yh1Var.s == -1) {
                i = yh1Var.getThemedColor(xrb.A8);
            }
            this.e.setTextColor(i);
        }
    }
}
