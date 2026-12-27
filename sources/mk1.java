// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mk1 extends FrameLayout implements ypd {
    public final bj8 a;
    public final lk1 b;
    public final j4b c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ tk1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk1(tk1 tk1Var, Activity activity) {
        super(activity);
        bqd bqdVar;
        int i;
        bqd bqdVar2;
        this.h = tk1Var;
        Context context = getContext();
        bqdVar = ((e) tk1Var).resourceProvider;
        bj8 bj8Var = new bj8(context, bqdVar);
        this.a = bj8Var;
        bj8Var.setProgressToGradient(1.0f);
        bj8Var.J = true;
        addView(bj8Var, hyg.e(-1, -1, q28.D1));
        Context context2 = getContext();
        i = ((e) tk1Var).currentAccount;
        long j = tk1Var.a;
        bqdVar2 = ((e) tk1Var).resourceProvider;
        lk1 lk1Var = new lk1(this, context2, i, j, bqdVar2);
        this.b = lk1Var;
        boolean z = tk1Var.d;
        addView(lk1Var, hyg.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (tk1Var instanceof fo5) {
            j4b j4bVar = new j4b(getContext());
            this.c = j4bVar;
            j4bVar.setGravity(19);
            int i2 = fqd.u8;
            j4bVar.setTextColor(tk1Var.getThemedColor(i2));
            j4bVar.setTypeface(an.o());
            j4bVar.l(oo6.M0(2131752494, null), false);
            j4bVar.setAlpha(0.0f);
            a();
            addView(j4bVar, hyg.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(fqd.e0(fqd.q1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(lk1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor((tk1Var.d && tk1Var.s == -1) ? tk1Var.getThemedColor(i2) : -1);
            goc gocVar = tk1Var.c;
            textView.setText(an.X2(oo6.G(gocVar != null ? gocVar.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(oo6.M0(2131753308, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, hyg.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, hyg.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (an.S1() || !z) ? 20 : 18;
        j4b j4bVar = this.c;
        j4bVar.setTextSize(i);
        if (an.S1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        j4bVar.setTranslationY(an.M(f));
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.u8));
    }

    @Override // ypd
    public final void updateColors() {
        j4b j4bVar = this.c;
        if (j4bVar != null) {
            tk1 tk1Var = this.h;
            int i = -1;
            j4bVar.setTextColor((!tk1Var.d || tk1Var.s == -1) ? tk1Var.getThemedColor(fqd.u8) : -1);
            if (tk1Var.d && tk1Var.s == -1) {
                i = tk1Var.getThemedColor(fqd.u8);
            }
            this.e.setTextColor(i);
        }
    }
}
