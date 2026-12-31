// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class p24 extends FrameLayout implements tue {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final /* synthetic */ w34 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p24(w34 w34Var, Context context) {
        super(context);
        this.d = w34Var;
        awe aweVar = bwe.a;
        xo xoVar = new xo(getContext(), false, false, false);
        xoVar.b(0.3f, 250L, t43.h);
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setTypeface(pm.o());
        int i = ave.Bi;
        wue wueVar = w34Var.d2;
        bwe.U(xoVar, i, wueVar);
        xoVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(sue.e(w34Var.x(ave.xi), 8.0f));
        frameLayout.addView(xoVar, g2i.e(-1, -2, 17));
        addView(frameLayout, g2i.c(-1.0f, -1));
        xp8 xp8Var = new xp8(wueVar, getContext(), false);
        xp8Var.setIcon(R.raw.unlock_icon);
        addView(xp8Var, g2i.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(pm.M(6.0f), pm.M(11.0f), pm.M(6.0f), pm.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + pm.M(44.0f), TLObject.FLAG_30));
    }

    @Override // tue
    public final void updateColors() {
        try {
            int x = this.d.x(ave.xi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (x != this.a || this.b != ave.I.o())) {
                this.b = ave.I.o();
                this.a = x;
                ave.G1(frameLayout.getBackground(), x, false);
                ave.G1(frameLayout.getBackground(), sue.b(x), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
