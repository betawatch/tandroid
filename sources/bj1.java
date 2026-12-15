// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bj1 extends FrameLayout implements oxb {
    public final yb8 a;
    public final aj1 b;
    public final sva c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ ij1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj1(ij1 ij1Var, Activity activity) {
        super(activity);
        rxb rxbVar;
        int i;
        rxb rxbVar2;
        this.h = ij1Var;
        Context context = getContext();
        rxbVar = ((e) ij1Var).resourceProvider;
        yb8 yb8Var = new yb8(context, rxbVar);
        this.a = yb8Var;
        yb8Var.setProgressToGradient(1.0f);
        yb8Var.G = true;
        addView(yb8Var, x2f.e(-1, -1, ov7.D1));
        Context context2 = getContext();
        i = ((e) ij1Var).currentAccount;
        long j = ij1Var.a;
        rxbVar2 = ((e) ij1Var).resourceProvider;
        aj1 aj1Var = new aj1(this, context2, i, j, rxbVar2);
        this.b = aj1Var;
        boolean z = ij1Var.d;
        addView(aj1Var, x2f.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (ij1Var instanceof li5) {
            sva svaVar = new sva(getContext());
            this.c = svaVar;
            svaVar.setGravity(19);
            int i2 = vxb.u8;
            svaVar.setTextColor(ij1Var.getThemedColor(i2));
            svaVar.setTypeface(bm.o());
            svaVar.l(fi6.M0(2131752526, null), false);
            svaVar.setAlpha(0.0f);
            a();
            addView(svaVar, x2f.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(vxb.d0(vxb.p1(0.065f, -16777216), -16777216));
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
            textView.setText(bm.V2(fi6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(fi6.M0(2131753340, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, x2f.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, x2f.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (bm.R1() || !z) ? 20 : 18;
        sva svaVar = this.c;
        svaVar.setTextSize(i);
        if (bm.R1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        svaVar.setTranslationY(bm.M(f));
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.u8));
    }

    @Override // oxb
    public final void updateColors() {
        sva svaVar = this.c;
        if (svaVar != null) {
            ij1 ij1Var = this.h;
            int i = -1;
            svaVar.setTextColor((!ij1Var.d || ij1Var.s == -1) ? ij1Var.getThemedColor(vxb.u8) : -1);
            if (ij1Var.d && ij1Var.s == -1) {
                i = ij1Var.getThemedColor(vxb.u8);
            }
            this.e.setTextColor(i);
        }
    }
}
