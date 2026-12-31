// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ni1 extends FrameLayout implements tue {
    public final c98 a;
    public final mi1 b;
    public final kpa c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ ti1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni1(ti1 ti1Var, Activity activity) {
        super(activity);
        wue wueVar;
        int i;
        wue wueVar2;
        this.h = ti1Var;
        Context context = getContext();
        wueVar = ((e) ti1Var).resourceProvider;
        c98 c98Var = new c98(context, wueVar);
        this.a = c98Var;
        c98Var.setProgressToGradient(1.0f);
        c98Var.J = true;
        addView(c98Var, g2i.e(-1, -1, ws7.D1));
        Context context2 = getContext();
        i = ((e) ti1Var).currentAccount;
        long j = ti1Var.a;
        wueVar2 = ((e) ti1Var).resourceProvider;
        mi1 mi1Var = new mi1(this, context2, i, j, wueVar2);
        this.b = mi1Var;
        boolean z = ti1Var.d;
        addView(mi1Var, g2i.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (ti1Var instanceof zf5) {
            kpa kpaVar = new kpa(getContext());
            this.c = kpaVar;
            kpaVar.setGravity(19);
            int i2 = ave.u8;
            kpaVar.setTextColor(ti1Var.getThemedColor(i2));
            kpaVar.setTypeface(pm.o());
            kpaVar.l(rf6.M0(2131752494, null), false);
            kpaVar.setAlpha(0.0f);
            a();
            addView(kpaVar, g2i.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(ave.e0(ave.q1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(mi1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor((ti1Var.d && ti1Var.s == -1) ? ti1Var.getThemedColor(i2) : -1);
            osd osdVar = ti1Var.c;
            textView.setText(pm.X2(rf6.G(osdVar != null ? osdVar.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(rf6.M0(2131753308, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, g2i.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, g2i.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (pm.S1() || !z) ? 20 : 18;
        kpa kpaVar = this.c;
        kpaVar.setTextSize(i);
        if (pm.S1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        kpaVar.setTranslationY(pm.M(f));
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.u8));
    }

    @Override // tue
    public final void updateColors() {
        kpa kpaVar = this.c;
        if (kpaVar != null) {
            ti1 ti1Var = this.h;
            int i = -1;
            kpaVar.setTextColor((!ti1Var.d || ti1Var.s == -1) ? ti1Var.getThemedColor(ave.u8) : -1);
            if (ti1Var.d && ti1Var.s == -1) {
                i = ti1Var.getThemedColor(ave.u8);
            }
            this.e.setTextColor(i);
        }
    }
}
