// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class i24 extends FrameLayout implements tqb {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final /* synthetic */ t34 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i24(t34 t34Var, Context context) {
        super(context);
        this.d = t34Var;
        zrb zrbVar = asb.a;
        jo joVar = new jo(getContext(), false, false, false);
        joVar.b(0.3f, 250L, r53.h);
        joVar.setTextSize(hm.L(14.0f));
        joVar.setTypeface(hm.o());
        int i = brb.Ji;
        wqb wqbVar = t34Var.a2;
        asb.U(joVar, i, wqbVar);
        joVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(sqb.e(t34Var.x(brb.Fi), 8.0f));
        frameLayout.addView(joVar, dve.e(-1, -2, 17));
        addView(frameLayout, dve.c(-1.0f, -1));
        an8 an8Var = new an8(wqbVar, getContext(), false);
        an8Var.setIcon(R.raw.unlock_icon);
        addView(an8Var, dve.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(hm.L(6.0f), hm.L(11.0f), hm.L(6.0f), hm.L(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + hm.L(44.0f), TLObject.FLAG_30));
    }

    @Override // tqb
    public final void updateColors() {
        try {
            int x = this.d.x(brb.Fi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (x != this.a || this.b != brb.I.o())) {
                this.b = brb.I.o();
                this.a = x;
                brb.F1(frameLayout.getBackground(), x, false);
                brb.F1(frameLayout.getBackground(), sqb.b(x), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
