// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bj1 extends FrameLayout implements xxb {
    public final cc8 a;
    public final aj1 b;
    public final wva c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ ij1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj1(ij1 ij1Var, Activity activity) {
        super(activity);
        ayb aybVar;
        int i;
        ayb aybVar2;
        this.h = ij1Var;
        Context context = getContext();
        aybVar = ((e) ij1Var).resourceProvider;
        cc8 cc8Var = new cc8(context, aybVar);
        this.a = cc8Var;
        cc8Var.setProgressToGradient(1.0f);
        cc8Var.G = true;
        addView(cc8Var, j3f.e(-1, -1, sv7.D1));
        Context context2 = getContext();
        i = ((e) ij1Var).currentAccount;
        long j = ij1Var.a;
        aybVar2 = ((e) ij1Var).resourceProvider;
        aj1 aj1Var = new aj1(this, context2, i, j, aybVar2);
        this.b = aj1Var;
        boolean z = ij1Var.d;
        addView(aj1Var, j3f.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (ij1Var instanceof oi5) {
            wva wvaVar = new wva(getContext());
            this.c = wvaVar;
            wvaVar.setGravity(19);
            int i2 = eyb.u8;
            wvaVar.setTextColor(ij1Var.getThemedColor(i2));
            wvaVar.setTypeface(bm.o());
            wvaVar.l(ii6.M0(2131752526, null), false);
            wvaVar.setAlpha(0.0f);
            a();
            addView(wvaVar, j3f.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(eyb.d0(eyb.p1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(aj1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor((ij1Var.d && ij1Var.s == -1) ? ij1Var.getThemedColor(i2) : -1);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ij1Var.c;
            textView.setText(bm.V2(ii6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(ii6.M0(2131753340, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, j3f.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, j3f.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (bm.R1() || !z) ? 20 : 18;
        wva wvaVar = this.c;
        wvaVar.setTextSize(i);
        if (bm.R1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        wvaVar.setTranslationY(bm.M(f));
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.u8));
    }

    @Override // xxb
    public final void updateColors() {
        wva wvaVar = this.c;
        if (wvaVar != null) {
            ij1 ij1Var = this.h;
            int i = -1;
            wvaVar.setTextColor((!ij1Var.d || ij1Var.s == -1) ? ij1Var.getThemedColor(eyb.u8) : -1);
            if (ij1Var.d && ij1Var.s == -1) {
                i = ij1Var.getThemedColor(eyb.u8);
            }
            this.e.setTextColor(i);
        }
    }
}
