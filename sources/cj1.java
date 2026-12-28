// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cj1 extends FrameLayout implements tie {
    public final xb8 a;
    public final bj1 b;
    public final hua c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ jj1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj1(jj1 jj1Var, Activity activity) {
        super(activity);
        wie wieVar;
        int i;
        wie wieVar2;
        this.h = jj1Var;
        Context context = getContext();
        wieVar = ((e) jj1Var).resourceProvider;
        xb8 xb8Var = new xb8(context, wieVar);
        this.a = xb8Var;
        xb8Var.setProgressToGradient(1.0f);
        xb8Var.J = true;
        addView(xb8Var, nqh.e(-1, -1, yv7.D1));
        Context context2 = getContext();
        i = ((e) jj1Var).currentAccount;
        long j = jj1Var.a;
        wieVar2 = ((e) jj1Var).resourceProvider;
        bj1 bj1Var = new bj1(this, context2, i, j, wieVar2);
        this.b = bj1Var;
        boolean z = jj1Var.d;
        addView(bj1Var, nqh.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (jj1Var instanceof wi5) {
            hua huaVar = new hua(getContext());
            this.c = huaVar;
            huaVar.setGravity(19);
            int i2 = aje.u8;
            huaVar.setTextColor(jj1Var.getThemedColor(i2));
            huaVar.setTypeface(nm.o());
            huaVar.l(ki6.M0(2131752494, null), false);
            huaVar.setAlpha(0.0f);
            a();
            addView(huaVar, nqh.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(aje.e0(aje.q1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(bj1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor((jj1Var.d && jj1Var.s == -1) ? jj1Var.getThemedColor(i2) : -1);
            ahd ahdVar = jj1Var.c;
            textView.setText(nm.X2(ki6.G(ahdVar != null ? ahdVar.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(ki6.M0(2131753308, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, nqh.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, nqh.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (nm.S1() || !z) ? 20 : 18;
        hua huaVar = this.c;
        huaVar.setTextSize(i);
        if (nm.S1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        huaVar.setTranslationY(nm.M(f));
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.u8));
    }

    @Override // tie
    public final void updateColors() {
        hua huaVar = this.c;
        if (huaVar != null) {
            jj1 jj1Var = this.h;
            int i = -1;
            huaVar.setTextColor((!jj1Var.d || jj1Var.s == -1) ? jj1Var.getThemedColor(aje.u8) : -1);
            if (jj1Var.d && jj1Var.s == -1) {
                i = jj1Var.getThemedColor(aje.u8);
            }
            this.e.setTextColor(i);
        }
    }
}
