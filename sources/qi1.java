// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qi1 extends FrameLayout implements evb {
    public final t98 a;
    public final pi1 b;
    public final gta c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ xi1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi1(xi1 xi1Var, Activity activity) {
        super(activity);
        hvb hvbVar;
        int i;
        hvb hvbVar2;
        this.h = xi1Var;
        Context context = getContext();
        hvbVar = ((e) xi1Var).resourceProvider;
        t98 t98Var = new t98(context, hvbVar);
        this.a = t98Var;
        t98Var.setProgressToGradient(1.0f);
        t98Var.G = true;
        addView(t98Var, j0f.e(-1, -1, rt7.D1));
        Context context2 = getContext();
        i = ((e) xi1Var).currentAccount;
        long j = xi1Var.a;
        hvbVar2 = ((e) xi1Var).resourceProvider;
        pi1 pi1Var = new pi1(this, context2, i, j, hvbVar2);
        this.b = pi1Var;
        boolean z = xi1Var.d;
        addView(pi1Var, j0f.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (xi1Var instanceof gg5) {
            gta gtaVar = new gta(getContext());
            this.c = gtaVar;
            gtaVar.setGravity(19);
            int i2 = lvb.A8;
            gtaVar.setTextColor(xi1Var.getThemedColor(i2));
            gtaVar.setTypeface(pl.o());
            gtaVar.l(ag6.M0(2131752524, null), false);
            gtaVar.setAlpha(0.0f);
            a();
            addView(gtaVar, j0f.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(lvb.g0(lvb.p1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(pi1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor((xi1Var.d && xi1Var.s == -1) ? xi1Var.getThemedColor(i2) : -1);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = xi1Var.c;
            textView.setText(pl.U2(ag6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(ag6.M0(2131753338, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, j0f.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, j0f.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (pl.Q1() || !z) ? 20 : 18;
        gta gtaVar = this.c;
        gtaVar.setTextSize(i);
        if (pl.Q1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        gtaVar.setTranslationY(pl.M(f));
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.A8));
    }

    @Override // evb
    public final void updateColors() {
        gta gtaVar = this.c;
        if (gtaVar != null) {
            xi1 xi1Var = this.h;
            int i = -1;
            gtaVar.setTextColor((!xi1Var.d || xi1Var.s == -1) ? xi1Var.getThemedColor(lvb.A8) : -1);
            if (xi1Var.d && xi1Var.s == -1) {
                i = xi1Var.getThemedColor(lvb.A8);
            }
            this.e.setTextColor(i);
        }
    }
}
