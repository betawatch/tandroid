// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tk1 extends FrameLayout implements e8c {
    public final ik8 a;
    public final sk1 b;
    public final p5b c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ al1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk1(al1 al1Var, Activity activity) {
        super(activity);
        h8c h8cVar;
        int i;
        h8c h8cVar2;
        this.h = al1Var;
        Context context = getContext();
        h8cVar = ((e) al1Var).resourceProvider;
        ik8 ik8Var = new ik8(context, h8cVar);
        this.a = ik8Var;
        ik8Var.setProgressToGradient(1.0f);
        ik8Var.J = true;
        addView(ik8Var, mgf.e(-1, -1, j38.D1));
        Context context2 = getContext();
        i = ((e) al1Var).currentAccount;
        long j = al1Var.a;
        h8cVar2 = ((e) al1Var).resourceProvider;
        sk1 sk1Var = new sk1(this, context2, i, j, h8cVar2);
        this.b = sk1Var;
        boolean z = al1Var.d;
        addView(sk1Var, mgf.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (al1Var instanceof qo5) {
            p5b p5bVar = new p5b(getContext());
            this.c = p5bVar;
            p5bVar.setGravity(19);
            int i2 = l8c.u8;
            p5bVar.setTextColor(al1Var.getThemedColor(i2));
            p5bVar.setTypeface(cn.o());
            p5bVar.l(xo6.M0(2131752494, null), false);
            p5bVar.setAlpha(0.0f);
            a();
            addView(p5bVar, mgf.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(l8c.e0(l8c.q1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(sk1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor((al1Var.d && al1Var.s == -1) ? al1Var.getThemedColor(i2) : -1);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = al1Var.c;
            textView.setText(cn.W2(xo6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(xo6.M0(2131753308, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, mgf.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, mgf.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (cn.S1() || !z) ? 20 : 18;
        p5b p5bVar = this.c;
        p5bVar.setTextSize(i);
        if (cn.S1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        p5bVar.setTranslationY(cn.M(f));
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.u8));
    }

    @Override // e8c
    public final void updateColors() {
        p5b p5bVar = this.c;
        if (p5bVar != null) {
            al1 al1Var = this.h;
            int i = -1;
            p5bVar.setTextColor((!al1Var.d || al1Var.s == -1) ? al1Var.getThemedColor(l8c.u8) : -1);
            if (al1Var.d && al1Var.s == -1) {
                i = al1Var.getThemedColor(l8c.u8);
            }
            this.e.setTextColor(i);
        }
    }
}
