// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class qi1 extends FrameLayout implements ptb {
    public final l88 a;
    public final pi1 b;
    public final ura c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ xi1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi1(xi1 xi1Var, Activity activity) {
        super(activity);
        stb stbVar;
        int i;
        stb stbVar2;
        this.h = xi1Var;
        Context context = getContext();
        stbVar = ((e) xi1Var).resourceProvider;
        l88 l88Var = new l88(context, stbVar);
        this.a = l88Var;
        l88Var.setProgressToGradient(1.0f);
        l88Var.G = true;
        addView(l88Var, tye.e(-1, -1, es7.D1));
        Context context2 = getContext();
        i = ((e) xi1Var).currentAccount;
        long j = xi1Var.a;
        stbVar2 = ((e) xi1Var).resourceProvider;
        pi1 pi1Var = new pi1(this, context2, i, j, stbVar2);
        this.b = pi1Var;
        boolean z = xi1Var.d;
        addView(pi1Var, tye.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (xi1Var instanceof yf5) {
            ura uraVar = new ura(getContext());
            this.c = uraVar;
            uraVar.setGravity(19);
            int i2 = xtb.A8;
            uraVar.setTextColor(xi1Var.getThemedColor(i2));
            uraVar.setTypeface(ol.o());
            uraVar.l(pf6.M0(2131752524, null), false);
            uraVar.setAlpha(0.0f);
            a();
            addView(uraVar, tye.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(xtb.g0(xtb.p1(0.065f, -16777216), -16777216));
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
            textView.setText(ol.T2(pf6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(pf6.M0(2131753338, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, tye.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, tye.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (ol.P1() || !z) ? 20 : 18;
        ura uraVar = this.c;
        uraVar.setTextSize(i);
        if (ol.P1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        uraVar.setTranslationY(ol.M(f));
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.A8));
    }

    @Override // ptb
    public final void updateColors() {
        ura uraVar = this.c;
        if (uraVar != null) {
            xi1 xi1Var = this.h;
            int i = -1;
            uraVar.setTextColor((!xi1Var.d || xi1Var.s == -1) ? xi1Var.getThemedColor(xtb.A8) : -1);
            if (xi1Var.d && xi1Var.s == -1) {
                i = xi1Var.getThemedColor(xtb.A8);
            }
            this.e.setTextColor(i);
        }
    }
}
