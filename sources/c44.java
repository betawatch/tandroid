// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class c44 extends FrameLayout implements h0c {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final /* synthetic */ n54 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c44(n54 n54Var, Context context) {
        super(context);
        this.d = n54Var;
        q1c q1cVar = r1c.a;
        jo joVar = new jo(getContext(), false, false, false);
        joVar.b(0.3f, 250L, a73.h);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setTypeface(bm.o());
        int i = p0c.Bi;
        k0c k0cVar = n54Var.a2;
        r1c.U(joVar, i, k0cVar);
        joVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(g0c.e(n54Var.x(p0c.xi), 8.0f));
        frameLayout.addView(joVar, n6f.e(-1, -2, 17));
        addView(frameLayout, n6f.c(-1.0f, -1));
        cv8 cv8Var = new cv8(k0cVar, getContext(), false);
        cv8Var.setIcon(R.raw.unlock_icon);
        addView(cv8Var, n6f.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(bm.M(6.0f), bm.M(11.0f), bm.M(6.0f), bm.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + bm.M(44.0f), TLObject.FLAG_30));
    }

    @Override // h0c
    public final void updateColors() {
        try {
            int x = this.d.x(p0c.xi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (x != this.a || this.b != p0c.I.o())) {
                this.b = p0c.I.o();
                this.a = x;
                p0c.F1(frameLayout.getBackground(), x, false);
                p0c.F1(frameLayout.getBackground(), g0c.b(x), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
