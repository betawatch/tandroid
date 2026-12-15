// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bj1 extends FrameLayout implements zxb {
    public final ec8 a;
    public final aj1 b;
    public final yva c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ ij1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj1(ij1 ij1Var, Activity activity) {
        super(activity);
        cyb cybVar;
        int i;
        cyb cybVar2;
        this.h = ij1Var;
        Context context = getContext();
        cybVar = ((e) ij1Var).resourceProvider;
        ec8 ec8Var = new ec8(context, cybVar);
        this.a = ec8Var;
        ec8Var.setProgressToGradient(1.0f);
        ec8Var.G = true;
        addView(ec8Var, l3f.e(-1, -1, uv7.D1));
        Context context2 = getContext();
        i = ((e) ij1Var).currentAccount;
        long j = ij1Var.a;
        cybVar2 = ((e) ij1Var).resourceProvider;
        aj1 aj1Var = new aj1(this, context2, i, j, cybVar2);
        this.b = aj1Var;
        boolean z = ij1Var.d;
        addView(aj1Var, l3f.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (ij1Var instanceof qi5) {
            yva yvaVar = new yva(getContext());
            this.c = yvaVar;
            yvaVar.setGravity(19);
            int i2 = gyb.u8;
            yvaVar.setTextColor(ij1Var.getThemedColor(i2));
            yvaVar.setTypeface(bm.o());
            yvaVar.l(ki6.M0(2131752526, null), false);
            yvaVar.setAlpha(0.0f);
            a();
            addView(yvaVar, l3f.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(gyb.d0(gyb.p1(0.065f, -16777216), -16777216));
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
            textView.setText(bm.V2(ki6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(ki6.M0(2131753340, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, l3f.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, l3f.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (bm.R1() || !z) ? 20 : 18;
        yva yvaVar = this.c;
        yvaVar.setTextSize(i);
        if (bm.R1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        yvaVar.setTranslationY(bm.M(f));
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.u8));
    }

    @Override // zxb
    public final void updateColors() {
        yva yvaVar = this.c;
        if (yvaVar != null) {
            ij1 ij1Var = this.h;
            int i = -1;
            yvaVar.setTextColor((!ij1Var.d || ij1Var.s == -1) ? ij1Var.getThemedColor(gyb.u8) : -1);
            if (ij1Var.d && ij1Var.s == -1) {
                i = ij1Var.getThemedColor(gyb.u8);
            }
            this.e.setTextColor(i);
        }
    }
}
