// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p14 extends FrameLayout implements qrb {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final /* synthetic */ a34 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p14(a34 a34Var, Context context) {
        super(context);
        this.d = a34Var;
        usb usbVar = vsb.a;
        in inVar = new in(getContext(), false, false, false);
        inVar.b(0.3f, 250L, v43.h);
        inVar.setTextSize(hl.M(14.0f));
        inVar.setTypeface(hl.o());
        int i = xrb.Ji;
        trb trbVar = a34Var.a2;
        vsb.U(inVar, i, trbVar);
        inVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(prb.e(a34Var.x(xrb.Fi), 8.0f));
        frameLayout.addView(inVar, rwe.e(-1, -2, 17));
        addView(frameLayout, rwe.c(-1.0f, -1));
        zn8 zn8Var = new zn8(trbVar, getContext(), false);
        zn8Var.setIcon(R.raw.unlock_icon);
        addView(zn8Var, rwe.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(hl.M(6.0f), hl.M(11.0f), hl.M(6.0f), hl.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + hl.M(44.0f), TLObject.FLAG_30));
    }

    @Override // qrb
    public final void updateColors() {
        try {
            int x = this.d.x(xrb.Fi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (x != this.a || this.b != xrb.I.o())) {
                this.b = xrb.I.o();
                this.a = x;
                xrb.F1(frameLayout.getBackground(), x, false);
                xrb.F1(frameLayout.getBackground(), prb.b(x), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
