// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class e84 extends FrameLayout implements e8c {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final /* synthetic */ p94 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e84(p94 p94Var, Context context) {
        super(context);
        this.d = p94Var;
        m9c m9cVar = n9c.a;
        kp kpVar = new kp(getContext(), false, false, false);
        kpVar.b(0.3f, 250L, m93.h);
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setTypeface(cn.o());
        int i = l8c.Bi;
        h8c h8cVar = p94Var.d2;
        n9c.U(kpVar, i, h8cVar);
        kpVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(d8c.e(p94Var.y(l8c.xi), 8.0f));
        frameLayout.addView(kpVar, mgf.e(-1, -2, 17));
        addView(frameLayout, mgf.c(-1.0f, -1));
        q19 q19Var = new q19(h8cVar, getContext(), false);
        q19Var.setIcon(R.raw.unlock_icon);
        addView(q19Var, mgf.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(cn.M(6.0f), cn.M(11.0f), cn.M(6.0f), cn.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + cn.M(44.0f), TLObject.FLAG_30));
    }

    @Override // e8c
    public final void updateColors() {
        try {
            int y = this.d.y(l8c.xi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (y != this.a || this.b != l8c.I.o())) {
                this.b = l8c.I.o();
                this.a = y;
                l8c.G1(frameLayout.getBackground(), y, false);
                l8c.G1(frameLayout.getBackground(), d8c.b(y), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
