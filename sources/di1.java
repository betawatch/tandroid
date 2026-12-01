// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class di1 extends FrameLayout implements vsb {
    public final u78 a;
    public final ci1 b;
    public final dra c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ ki1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di1(ki1 ki1Var, Activity activity) {
        super(activity);
        ysb ysbVar;
        int i;
        ysb ysbVar2;
        this.h = ki1Var;
        Context context = getContext();
        ysbVar = ((e) ki1Var).resourceProvider;
        u78 u78Var = new u78(context, ysbVar);
        this.a = u78Var;
        u78Var.setProgressToGradient(1.0f);
        u78Var.G = true;
        addView(u78Var, uxe.e(-1, -1, nr7.D1));
        Context context2 = getContext();
        i = ((e) ki1Var).currentAccount;
        long j = ki1Var.a;
        ysbVar2 = ((e) ki1Var).resourceProvider;
        ci1 ci1Var = new ci1(this, context2, i, j, ysbVar2);
        this.b = ci1Var;
        boolean z = ki1Var.d;
        addView(ci1Var, uxe.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (ki1Var instanceof ef5) {
            dra draVar = new dra(getContext());
            this.c = draVar;
            draVar.setGravity(19);
            int i2 = ctb.A8;
            draVar.setTextColor(ki1Var.getThemedColor(i2));
            draVar.setTypeface(gl.o());
            draVar.l(ve6.M0(2131752524, null), false);
            draVar.setAlpha(0.0f);
            a();
            addView(draVar, uxe.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(ctb.g0(ctb.p1(0.065f, -16777216), -16777216));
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
            textView.setText(gl.T2(ve6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(ve6.M0(2131753338, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, uxe.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, uxe.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (gl.P1() || !z) ? 20 : 18;
        dra draVar = this.c;
        draVar.setTextSize(i);
        if (gl.P1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        draVar.setTranslationY(gl.M(f));
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.A8));
    }

    @Override // vsb
    public final void updateColors() {
        dra draVar = this.c;
        if (draVar != null) {
            ki1 ki1Var = this.h;
            int i = -1;
            draVar.setTextColor((!ki1Var.d || ki1Var.s == -1) ? ki1Var.getThemedColor(ctb.A8) : -1);
            if (ki1Var.d && ki1Var.s == -1) {
                i = ki1Var.getThemedColor(ctb.A8);
            }
            this.e.setTextColor(i);
        }
    }
}
