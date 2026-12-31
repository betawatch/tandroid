// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class dp2 extends FrameLayout {
    public a a;
    public final kz1 b;
    public final FrameLayout c;
    public pgf d;
    public boolean e;
    public final /* synthetic */ fp2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dp2(fp2 fp2Var, Context context) {
        super(context);
        this.f = fp2Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, g2i.e(-1, -1, ws7.D1));
        kz1 kz1Var = new kz1(getContext());
        this.b = kz1Var;
        kz1Var.setupColorKey(ave.U6);
        kz1Var.setFadeZoneBottom(pm.M(72.0f) + pm.n);
        kz1Var.setFadeHeightBottom(pm.M(24.0f));
        kz1Var.setFadeZoneTop(pm.M(64.0f) + pm.m);
        kz1Var.a.b(-pm.M(20.0f), false);
        frameLayout.addView(kz1Var, g2i.g());
    }

    public final void a() {
        this.d.l(new qo2(this, (byte) 2));
        cp2 cp2Var = new cp2(this);
        cp2Var.n(350L);
        cp2Var.o(t43.h);
        cp2Var.C = false;
        cp2Var.m = false;
        this.d.setItemAnimator(cp2Var);
    }

    public float b() {
        float f = pm.q.y;
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            rc9 W = this.d.W(childAt);
            if (W != null) {
                aff G = this.d.j3.G(W.b());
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
            aVar.setTranslationY(Math.max(pm.m, b));
        }
    }
}
