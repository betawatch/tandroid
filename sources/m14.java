// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class m14 extends FrameLayout implements hqb {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final /* synthetic */ x24 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m14(x24 x24Var, Context context) {
        super(context);
        this.d = x24Var;
        mrb mrbVar = nrb.a;
        hn hnVar = new hn(getContext(), false, false, false);
        hnVar.b(0.3f, 250L, t43.h);
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setTypeface(gl.o());
        int i = pqb.Ji;
        kqb kqbVar = x24Var.a2;
        nrb.U(hnVar, i, kqbVar);
        hnVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(gqb.e(x24Var.y(pqb.Fi), 8.0f));
        frameLayout.addView(hnVar, que.e(-1, -2, 17));
        addView(frameLayout, que.c(-1.0f, -1));
        rm8 rm8Var = new rm8(kqbVar, getContext(), false);
        rm8Var.setIcon(R.raw.unlock_icon);
        addView(rm8Var, que.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(gl.M(6.0f), gl.M(11.0f), gl.M(6.0f), gl.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + gl.M(44.0f), TLObject.FLAG_30));
    }

    @Override // hqb
    public final void updateColors() {
        try {
            int y = this.d.y(pqb.Fi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (y != this.a || this.b != pqb.I.o())) {
                this.b = pqb.I.o();
                this.a = y;
                pqb.F1(frameLayout.getBackground(), y, false);
                pqb.F1(frameLayout.getBackground(), gqb.b(y), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
