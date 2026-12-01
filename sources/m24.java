// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class m24 extends FrameLayout implements vsb {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final /* synthetic */ x34 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m24(x34 x34Var, Context context) {
        super(context);
        this.d = x34Var;
        ztb ztbVar = aub.a;
        hn hnVar = new hn(getContext(), false, false, false);
        hnVar.b(0.3f, 250L, q53.h);
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setTypeface(gl.o());
        int i = ctb.Ji;
        ysb ysbVar = x34Var.a2;
        aub.U(hnVar, i, ysbVar);
        hnVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(usb.e(x34Var.y(ctb.Fi), 8.0f));
        frameLayout.addView(hnVar, uxe.e(-1, -2, 17));
        addView(frameLayout, uxe.c(-1.0f, -1));
        ep8 ep8Var = new ep8(ysbVar, getContext(), false);
        ep8Var.setIcon(R.raw.unlock_icon);
        addView(ep8Var, uxe.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(gl.M(6.0f), gl.M(11.0f), gl.M(6.0f), gl.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + gl.M(44.0f), TLObject.FLAG_30));
    }

    @Override // vsb
    public final void updateColors() {
        try {
            int y = this.d.y(ctb.Fi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (y != this.a || this.b != ctb.I.o())) {
                this.b = ctb.I.o();
                this.a = y;
                ctb.F1(frameLayout.getBackground(), y, false);
                ctb.F1(frameLayout.getBackground(), usb.b(y), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
