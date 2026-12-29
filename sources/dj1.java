// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dj1 extends FrameLayout implements rle {
    public final rd8 a;
    public final cj1 b;
    public final bwa c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ kj1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj1(kj1 kj1Var, Activity activity) {
        super(activity);
        ule uleVar;
        int i;
        ule uleVar2;
        this.h = kj1Var;
        Context context = getContext();
        uleVar = ((e) kj1Var).resourceProvider;
        rd8 rd8Var = new rd8(context, uleVar);
        this.a = rd8Var;
        rd8Var.setProgressToGradient(1.0f);
        rd8Var.J = true;
        addView(rd8Var, euh.e(-1, -1, ex7.D1));
        Context context2 = getContext();
        i = ((e) kj1Var).currentAccount;
        long j = kj1Var.a;
        uleVar2 = ((e) kj1Var).resourceProvider;
        cj1 cj1Var = new cj1(this, context2, i, j, uleVar2);
        this.b = cj1Var;
        boolean z = kj1Var.d;
        addView(cj1Var, euh.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (kj1Var instanceof yi5) {
            bwa bwaVar = new bwa(getContext());
            this.c = bwaVar;
            bwaVar.setGravity(19);
            int i2 = yle.u8;
            bwaVar.setTextColor(kj1Var.getThemedColor(i2));
            bwaVar.setTypeface(nm.o());
            bwaVar.l(fj6.M0(2131752494, null), false);
            bwaVar.setAlpha(0.0f);
            a();
            addView(bwaVar, euh.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(yle.e0(yle.q1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(cj1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor((kj1Var.d && kj1Var.s == -1) ? kj1Var.getThemedColor(i2) : -1);
            ujd ujdVar = kj1Var.c;
            textView.setText(nm.X2(fj6.G(ujdVar != null ? ujdVar.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(fj6.M0(2131753308, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, euh.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, euh.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (nm.S1() || !z) ? 20 : 18;
        bwa bwaVar = this.c;
        bwaVar.setTextSize(i);
        if (nm.S1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        bwaVar.setTranslationY(nm.M(f));
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.u8));
    }

    @Override // rle
    public final void updateColors() {
        bwa bwaVar = this.c;
        if (bwaVar != null) {
            kj1 kj1Var = this.h;
            int i = -1;
            bwaVar.setTextColor((!kj1Var.d || kj1Var.s == -1) ? kj1Var.getThemedColor(yle.u8) : -1);
            if (kj1Var.d && kj1Var.s == -1) {
                i = kj1Var.getThemedColor(yle.u8);
            }
            this.e.setTextColor(i);
        }
    }
}
