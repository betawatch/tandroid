// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class k44 extends FrameLayout implements rle {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final /* synthetic */ u54 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k44(u54 u54Var, Context context) {
        super(context);
        this.d = u54Var;
        zme zmeVar = ane.a;
        vo voVar = new vo(getContext(), false, false, false);
        voVar.b(0.3f, 250L, i63.h);
        voVar.setTextSize(nm.M(14.0f));
        voVar.setTypeface(nm.o());
        int i = yle.Bi;
        ule uleVar = u54Var.d2;
        ane.U(voVar, i, uleVar);
        voVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(qle.e(u54Var.x(yle.xi), 8.0f));
        frameLayout.addView(voVar, euh.e(-1, -2, 17));
        addView(frameLayout, euh.c(-1.0f, -1));
        uu8 uu8Var = new uu8(uleVar, getContext(), false);
        uu8Var.setIcon(R.raw.unlock_icon);
        addView(uu8Var, euh.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(nm.M(6.0f), nm.M(11.0f), nm.M(6.0f), nm.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + nm.M(44.0f), TLObject.FLAG_30));
    }

    @Override // rle
    public final void updateColors() {
        try {
            int x = this.d.x(yle.xi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (x != this.a || this.b != yle.I.o())) {
                this.b = yle.I.o();
                this.a = x;
                yle.G1(frameLayout.getBackground(), x, false);
                yle.G1(frameLayout.getBackground(), qle.b(x), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
