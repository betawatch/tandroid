// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bj1 extends FrameLayout implements vxb {
    public final bc8 a;
    public final aj1 b;
    public final vva c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ ij1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj1(ij1 ij1Var, Activity activity) {
        super(activity);
        yxb yxbVar;
        int i;
        yxb yxbVar2;
        this.h = ij1Var;
        Context context = getContext();
        yxbVar = ((e) ij1Var).resourceProvider;
        bc8 bc8Var = new bc8(context, yxbVar);
        this.a = bc8Var;
        bc8Var.setProgressToGradient(1.0f);
        bc8Var.G = true;
        addView(bc8Var, h3f.e(-1, -1, rv7.D1));
        Context context2 = getContext();
        i = ((e) ij1Var).currentAccount;
        long j = ij1Var.a;
        yxbVar2 = ((e) ij1Var).resourceProvider;
        aj1 aj1Var = new aj1(this, context2, i, j, yxbVar2);
        this.b = aj1Var;
        boolean z = ij1Var.d;
        addView(aj1Var, h3f.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (ij1Var instanceof ni5) {
            vva vvaVar = new vva(getContext());
            this.c = vvaVar;
            vvaVar.setGravity(19);
            int i2 = cyb.u8;
            vvaVar.setTextColor(ij1Var.getThemedColor(i2));
            vvaVar.setTypeface(bm.o());
            vvaVar.l(hi6.M0(2131752526, null), false);
            vvaVar.setAlpha(0.0f);
            a();
            addView(vvaVar, h3f.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(cyb.d0(cyb.p1(0.065f, -16777216), -16777216));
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
            textView.setText(bm.V2(hi6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(hi6.M0(2131753340, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, h3f.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, h3f.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (bm.R1() || !z) ? 20 : 18;
        vva vvaVar = this.c;
        vvaVar.setTextSize(i);
        if (bm.R1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        vvaVar.setTranslationY(bm.M(f));
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.u8));
    }

    @Override // vxb
    public final void updateColors() {
        vva vvaVar = this.c;
        if (vvaVar != null) {
            ij1 ij1Var = this.h;
            int i = -1;
            vvaVar.setTextColor((!ij1Var.d || ij1Var.s == -1) ? ij1Var.getThemedColor(cyb.u8) : -1);
            if (ij1Var.d && ij1Var.s == -1) {
                i = ij1Var.getThemedColor(cyb.u8);
            }
            this.e.setTextColor(i);
        }
    }
}
