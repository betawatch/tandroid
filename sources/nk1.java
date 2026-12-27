// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nk1 extends FrameLayout implements hrd {
    public final dk8 a;
    public final mk1 b;
    public final i5b c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ uk1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk1(uk1 uk1Var, Activity activity) {
        super(activity);
        krd krdVar;
        int i;
        krd krdVar2;
        this.h = uk1Var;
        Context context = getContext();
        krdVar = ((e) uk1Var).resourceProvider;
        dk8 dk8Var = new dk8(context, krdVar);
        this.a = dk8Var;
        dk8Var.setProgressToGradient(1.0f);
        dk8Var.J = true;
        addView(dk8Var, tzg.e(-1, -1, e38.D1));
        Context context2 = getContext();
        i = ((e) uk1Var).currentAccount;
        long j = uk1Var.a;
        krdVar2 = ((e) uk1Var).resourceProvider;
        mk1 mk1Var = new mk1(this, context2, i, j, krdVar2);
        this.b = mk1Var;
        boolean z = uk1Var.d;
        addView(mk1Var, tzg.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (uk1Var instanceof ho5) {
            i5b i5bVar = new i5b(getContext());
            this.c = i5bVar;
            i5bVar.setGravity(19);
            int i2 = ord.u8;
            i5bVar.setTextColor(uk1Var.getThemedColor(i2));
            i5bVar.setTypeface(an.o());
            i5bVar.l(qo6.M0(2131752494, null), false);
            i5bVar.setAlpha(0.0f);
            a();
            addView(i5bVar, tzg.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(ord.e0(ord.q1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(mk1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor((uk1Var.d && uk1Var.s == -1) ? uk1Var.getThemedColor(i2) : -1);
            opc opcVar = uk1Var.c;
            textView.setText(an.X2(qo6.G(opcVar != null ? opcVar.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(qo6.M0(2131753308, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, tzg.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, tzg.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (an.S1() || !z) ? 20 : 18;
        i5b i5bVar = this.c;
        i5bVar.setTextSize(i);
        if (an.S1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        i5bVar.setTranslationY(an.M(f));
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.u8));
    }

    @Override // hrd
    public final void updateColors() {
        i5b i5bVar = this.c;
        if (i5bVar != null) {
            uk1 uk1Var = this.h;
            int i = -1;
            i5bVar.setTextColor((!uk1Var.d || uk1Var.s == -1) ? uk1Var.getThemedColor(ord.u8) : -1);
            if (uk1Var.d && uk1Var.s == -1) {
                i = uk1Var.getThemedColor(ord.u8);
            }
            this.e.setTextColor(i);
        }
    }
}
