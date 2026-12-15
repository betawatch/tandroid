// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class d44 extends FrameLayout implements vxb {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final /* synthetic */ o54 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d44(o54 o54Var, Context context) {
        super(context);
        this.d = o54Var;
        dzb dzbVar = ezb.a;
        jo joVar = new jo(getContext(), false, false, false);
        joVar.b(0.3f, 250L, f73.h);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setTypeface(bm.o());
        int i = cyb.Bi;
        yxb yxbVar = o54Var.a2;
        ezb.U(joVar, i, yxbVar);
        joVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(uxb.e(o54Var.y(cyb.xi), 8.0f));
        frameLayout.addView(joVar, h3f.e(-1, -2, 17));
        addView(frameLayout, h3f.c(-1.0f, -1));
        it8 it8Var = new it8(yxbVar, getContext(), false);
        it8Var.setIcon(R.raw.unlock_icon);
        addView(it8Var, h3f.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(bm.M(6.0f), bm.M(11.0f), bm.M(6.0f), bm.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + bm.M(44.0f), TLObject.FLAG_30));
    }

    @Override // vxb
    public final void updateColors() {
        try {
            int y = this.d.y(cyb.xi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (y != this.a || this.b != cyb.I.o())) {
                this.b = cyb.I.o();
                this.a = y;
                cyb.F1(frameLayout.getBackground(), y, false);
                cyb.F1(frameLayout.getBackground(), uxb.b(y), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
