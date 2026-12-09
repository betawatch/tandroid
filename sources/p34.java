// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class p34 extends FrameLayout implements fwb {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final /* synthetic */ a54 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p34(a54 a54Var, Context context) {
        super(context);
        this.d = a54Var;
        kxb kxbVar = lxb.a;
        io ioVar = new io(getContext(), false, false, false);
        ioVar.b(0.3f, 250L, t63.h);
        ioVar.setTextSize(bm.M(14.0f));
        ioVar.setTypeface(bm.o());
        int i = nwb.Hi;
        iwb iwbVar = a54Var.a2;
        lxb.U(ioVar, i, iwbVar);
        ioVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(ewb.e(a54Var.y(nwb.Di), 8.0f));
        frameLayout.addView(ioVar, k1f.e(-1, -2, 17));
        addView(frameLayout, k1f.c(-1.0f, -1));
        ps8 ps8Var = new ps8(iwbVar, getContext(), false);
        ps8Var.setIcon(R.raw.unlock_icon);
        addView(ps8Var, k1f.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(bm.M(6.0f), bm.M(11.0f), bm.M(6.0f), bm.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + bm.M(44.0f), TLObject.FLAG_30));
    }

    @Override // fwb
    public final void updateColors() {
        try {
            int y = this.d.y(nwb.Di);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (y != this.a || this.b != nwb.I.o())) {
                this.b = nwb.I.o();
                this.a = y;
                nwb.H1(frameLayout.getBackground(), y, false);
                nwb.H1(frameLayout.getBackground(), ewb.b(y), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
