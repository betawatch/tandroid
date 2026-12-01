// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class di1 extends FrameLayout implements xsb {
    public final v78 a;
    public final ci1 b;
    public final era c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ ki1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di1(ki1 ki1Var, Activity activity) {
        super(activity);
        atb atbVar;
        int i;
        atb atbVar2;
        this.h = ki1Var;
        Context context = getContext();
        atbVar = ((e) ki1Var).resourceProvider;
        v78 v78Var = new v78(context, atbVar);
        this.a = v78Var;
        v78Var.setProgressToGradient(1.0f);
        v78Var.G = true;
        addView(v78Var, vxe.e(-1, -1, or7.D1));
        Context context2 = getContext();
        i = ((e) ki1Var).currentAccount;
        long j = ki1Var.a;
        atbVar2 = ((e) ki1Var).resourceProvider;
        ci1 ci1Var = new ci1(this, context2, i, j, atbVar2);
        this.b = ci1Var;
        boolean z = ki1Var.d;
        addView(ci1Var, vxe.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (ki1Var instanceof df5) {
            era eraVar = new era(getContext());
            this.c = eraVar;
            eraVar.setGravity(19);
            int i2 = etb.A8;
            eraVar.setTextColor(ki1Var.getThemedColor(i2));
            eraVar.setTypeface(gl.o());
            eraVar.l(ue6.M0(2131752524, null), false);
            eraVar.setAlpha(0.0f);
            a();
            addView(eraVar, vxe.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(etb.g0(etb.p1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(ci1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor((ki1Var.d && ki1Var.s == -1) ? ki1Var.getThemedColor(i2) : -1);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ki1Var.c;
            textView.setText(gl.T2(ue6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(ue6.M0(2131753338, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, vxe.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, vxe.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (gl.P1() || !z) ? 20 : 18;
        era eraVar = this.c;
        eraVar.setTextSize(i);
        if (gl.P1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        eraVar.setTranslationY(gl.M(f));
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.A8));
    }

    @Override // xsb
    public final void updateColors() {
        era eraVar = this.c;
        if (eraVar != null) {
            ki1 ki1Var = this.h;
            int i = -1;
            eraVar.setTextColor((!ki1Var.d || ki1Var.s == -1) ? ki1Var.getThemedColor(etb.A8) : -1);
            if (ki1Var.d && ki1Var.s == -1) {
                i = ki1Var.getThemedColor(etb.A8);
            }
            this.e.setTextColor(i);
        }
    }
}
