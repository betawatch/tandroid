// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class ft2 extends FrameLayout {
    public a a;
    public final h22 b;
    public final FrameLayout c;
    public qce d;
    public boolean e;
    public final /* synthetic */ ht2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ft2(ht2 ht2Var, Context context) {
        super(context);
        this.f = ht2Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, hyg.e(-1, -1, q28.D1));
        h22 h22Var = new h22(getContext());
        this.b = h22Var;
        h22Var.setupColorKey(fqd.U6);
        h22Var.setFadeZoneBottom(an.M(72.0f) + an.n);
        h22Var.setFadeHeightBottom(an.M(24.0f));
        h22Var.setFadeZoneTop(an.M(64.0f) + an.m);
        h22Var.a.b(-an.M(20.0f), false);
        frameLayout.addView(h22Var, hyg.g());
    }

    public final void a() {
        this.d.l(new ss2(this, (byte) 2));
        et2 et2Var = new et2(this);
        et2Var.n(350L);
        et2Var.o(c93.h);
        et2Var.C = false;
        et2Var.m = false;
        this.d.setItemAnimator(et2Var);
    }

    public float b() {
        float f = an.q.y;
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            qo9 W = this.d.W(childAt);
            if (W != null) {
                zae G = this.d.j3.G(W.b());
                if (G != null && G.d != 99) {
                    f = Math.min(childAt.getY() + this.c.getPaddingTop(), f);
                }
            }
        }
        return f;
    }

    public void c() {
        float b = b();
        a aVar = this.a;
        if (aVar != null) {
            aVar.setTranslationY(Math.max(an.m, b));
        }
    }
}
