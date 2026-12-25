// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rk1 extends FrameLayout implements w6c {
    public final gj8 a;
    public final qk1 b;
    public final q4b c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ yk1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk1(yk1 yk1Var, Activity activity) {
        super(activity);
        z6c z6cVar;
        int i;
        z6c z6cVar2;
        this.h = yk1Var;
        Context context = getContext();
        z6cVar = ((e) yk1Var).resourceProvider;
        gj8 gj8Var = new gj8(context, z6cVar);
        this.a = gj8Var;
        gj8Var.setProgressToGradient(1.0f);
        gj8Var.J = true;
        addView(gj8Var, eff.e(-1, -1, v28.D1));
        Context context2 = getContext();
        i = ((e) yk1Var).currentAccount;
        long j = yk1Var.a;
        z6cVar2 = ((e) yk1Var).resourceProvider;
        qk1 qk1Var = new qk1(this, context2, i, j, z6cVar2);
        this.b = qk1Var;
        boolean z = yk1Var.d;
        addView(qk1Var, eff.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (yk1Var instanceof mo5) {
            q4b q4bVar = new q4b(getContext());
            this.c = q4bVar;
            q4bVar.setGravity(19);
            int i2 = d7c.u8;
            q4bVar.setTextColor(yk1Var.getThemedColor(i2));
            q4bVar.setTypeface(cn.o());
            q4bVar.l(uo6.M0(2131752494, null), false);
            q4bVar.setAlpha(0.0f);
            a();
            addView(q4bVar, eff.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(d7c.e0(d7c.q1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(qk1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor((yk1Var.d && yk1Var.s == -1) ? yk1Var.getThemedColor(i2) : -1);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = yk1Var.c;
            textView.setText(cn.W2(uo6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(uo6.M0(2131753308, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, eff.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, eff.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (cn.S1() || !z) ? 20 : 18;
        q4b q4bVar = this.c;
        q4bVar.setTextSize(i);
        if (cn.S1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        q4bVar.setTranslationY(cn.M(f));
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.u8));
    }

    @Override // w6c
    public final void updateColors() {
        q4b q4bVar = this.c;
        if (q4bVar != null) {
            yk1 yk1Var = this.h;
            int i = -1;
            q4bVar.setTextColor((!yk1Var.d || yk1Var.s == -1) ? yk1Var.getThemedColor(d7c.u8) : -1);
            if (yk1Var.d && yk1Var.s == -1) {
                i = yk1Var.getThemedColor(d7c.u8);
            }
            this.e.setTextColor(i);
        }
    }
}
