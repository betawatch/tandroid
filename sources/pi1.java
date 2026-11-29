// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pi1 extends FrameLayout implements tqb {
    public final t58 a;
    public final oi1 b;
    public final yoa c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ wi1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi1(wi1 wi1Var, Activity activity) {
        super(activity);
        wqb wqbVar;
        int i;
        wqb wqbVar2;
        this.h = wi1Var;
        Context context = getContext();
        wqbVar = ((e) wi1Var).resourceProvider;
        t58 t58Var = new t58(context, wqbVar);
        this.a = t58Var;
        t58Var.setProgressToGradient(1.0f);
        t58Var.G = true;
        addView(t58Var, dve.e(-1, -1, op7.D1));
        Context context2 = getContext();
        i = ((e) wi1Var).currentAccount;
        long j = wi1Var.a;
        wqbVar2 = ((e) wi1Var).resourceProvider;
        oi1 oi1Var = new oi1(this, context2, i, j, wqbVar2);
        this.b = oi1Var;
        boolean z = wi1Var.d;
        addView(oi1Var, dve.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (wi1Var instanceof xd5) {
            yoa yoaVar = new yoa(getContext());
            this.c = yoaVar;
            yoaVar.setGravity(19);
            int i2 = brb.A8;
            yoaVar.setTextColor(wi1Var.getThemedColor(i2));
            yoaVar.setTypeface(hm.o());
            yoaVar.l(nd6.M0(2131752500, null), false);
            yoaVar.setAlpha(0.0f);
            a();
            addView(yoaVar, dve.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(brb.g0(brb.p1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(oi1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor((wi1Var.d && wi1Var.s == -1) ? wi1Var.getThemedColor(i2) : -1);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = wi1Var.c;
            textView.setText(hm.S2(nd6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(nd6.M0(2131753314, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, dve.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, dve.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (hm.O1() || !z) ? 20 : 18;
        yoa yoaVar = this.c;
        yoaVar.setTextSize(i);
        if (hm.O1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        yoaVar.setTranslationY(hm.L(f));
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.A8));
    }

    @Override // tqb
    public final void updateColors() {
        yoa yoaVar = this.c;
        if (yoaVar != null) {
            wi1 wi1Var = this.h;
            int i = -1;
            yoaVar.setTextColor((!wi1Var.d || wi1Var.s == -1) ? wi1Var.getThemedColor(brb.A8) : -1);
            if (wi1Var.d && wi1Var.s == -1) {
                i = wi1Var.getThemedColor(brb.A8);
            }
            this.e.setTextColor(i);
        }
    }
}
