// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class l24 extends FrameLayout implements xsb {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final /* synthetic */ w34 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l24(w34 w34Var, Context context) {
        super(context);
        this.d = w34Var;
        bub bubVar = cub.a;
        hn hnVar = new hn(getContext(), false, false, false);
        hnVar.b(0.3f, 250L, q53.h);
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setTypeface(gl.o());
        int i = etb.Ji;
        atb atbVar = w34Var.a2;
        cub.U(hnVar, i, atbVar);
        hnVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(wsb.e(w34Var.y(etb.Fi), 8.0f));
        frameLayout.addView(hnVar, vxe.e(-1, -2, 17));
        addView(frameLayout, vxe.c(-1.0f, -1));
        fp8 fp8Var = new fp8(atbVar, getContext(), false);
        fp8Var.setIcon(R.raw.unlock_icon);
        addView(fp8Var, vxe.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(gl.M(6.0f), gl.M(11.0f), gl.M(6.0f), gl.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + gl.M(44.0f), TLObject.FLAG_30));
    }

    @Override // xsb
    public final void updateColors() {
        try {
            int y = this.d.y(etb.Fi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (y != this.a || this.b != etb.I.o())) {
                this.b = etb.I.o();
                this.a = y;
                etb.F1(frameLayout.getBackground(), y, false);
                etb.F1(frameLayout.getBackground(), wsb.b(y), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
