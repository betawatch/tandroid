// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gi1 extends FrameLayout implements xue {
    public final l68 a;
    public final fi1 b;
    public final nka c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ mi1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi1(mi1 mi1Var, Activity activity) {
        super(activity);
        ave aveVar;
        int i;
        ave aveVar2;
        this.h = mi1Var;
        Context context = getContext();
        aveVar = ((e) mi1Var).resourceProvider;
        l68 l68Var = new l68(context, aveVar);
        this.a = l68Var;
        l68Var.setProgressToGradient(1.0f);
        l68Var.J = true;
        addView(l68Var, f2i.e(-1, -1, jq7.D1));
        Context context2 = getContext();
        i = ((e) mi1Var).currentAccount;
        long j = mi1Var.a;
        aveVar2 = ((e) mi1Var).resourceProvider;
        fi1 fi1Var = new fi1(this, context2, i, j, aveVar2);
        this.b = fi1Var;
        boolean z = mi1Var.d;
        addView(fi1Var, f2i.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (mi1Var instanceof de5) {
            nka nkaVar = new nka(getContext());
            this.c = nkaVar;
            nkaVar.setGravity(19);
            int i2 = eve.u8;
            nkaVar.setTextColor(mi1Var.getThemedColor(i2));
            nkaVar.setTypeface(pm.o());
            nkaVar.l(md6.M0(2131752494, null), false);
            nkaVar.setAlpha(0.0f);
            a();
            addView(nkaVar, f2i.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(eve.e0(eve.q1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(fi1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor((mi1Var.d && mi1Var.s == -1) ? mi1Var.getThemedColor(i2) : -1);
            usd usdVar = mi1Var.c;
            textView.setText(pm.X2(md6.G(usdVar != null ? usdVar.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(md6.M0(2131753308, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, f2i.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, f2i.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (pm.S1() || !z) ? 20 : 18;
        nka nkaVar = this.c;
        nkaVar.setTextSize(i);
        if (pm.S1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        nkaVar.setTranslationY(pm.M(f));
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.u8));
    }

    @Override // xue
    public final void updateColors() {
        nka nkaVar = this.c;
        if (nkaVar != null) {
            mi1 mi1Var = this.h;
            int i = -1;
            nkaVar.setTextColor((!mi1Var.d || mi1Var.s == -1) ? mi1Var.getThemedColor(eve.u8) : -1);
            if (mi1Var.d && mi1Var.s == -1) {
                i = mi1Var.getThemedColor(eve.u8);
            }
            this.e.setTextColor(i);
        }
    }
}
