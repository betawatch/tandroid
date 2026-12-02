// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class g34 extends FrameLayout implements ptb {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final /* synthetic */ r44 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g34(r44 r44Var, Context context) {
        super(context);
        this.d = r44Var;
        uub uubVar = vub.a;
        un unVar = new un(getContext(), false, false, false);
        unVar.b(0.3f, 250L, j63.h);
        unVar.setTextSize(ol.M(14.0f));
        unVar.setTypeface(ol.o());
        int i = xtb.Ji;
        stb stbVar = r44Var.a2;
        vub.U(unVar, i, stbVar);
        unVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(otb.e(r44Var.x(xtb.Fi), 8.0f));
        frameLayout.addView(unVar, tye.e(-1, -2, 17));
        addView(frameLayout, tye.c(-1.0f, -1));
        up8 up8Var = new up8(stbVar, getContext(), false);
        up8Var.setIcon(R.raw.unlock_icon);
        addView(up8Var, tye.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(ol.M(6.0f), ol.M(11.0f), ol.M(6.0f), ol.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + ol.M(44.0f), TLObject.FLAG_30));
    }

    @Override // ptb
    public final void updateColors() {
        try {
            int x = this.d.x(xtb.Fi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (x != this.a || this.b != xtb.I.o())) {
                this.b = xtb.I.o();
                this.a = x;
                xtb.F1(frameLayout.getBackground(), x, false);
                xtb.F1(frameLayout.getBackground(), otb.b(x), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
