// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class ho2 extends FrameLayout {
    public a a;
    public final xy1 b;
    public final FrameLayout c;
    public ogf d;
    public boolean e;
    public final /* synthetic */ jo2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ho2(jo2 jo2Var, Context context) {
        super(context);
        this.f = jo2Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, f2i.e(-1, -1, jq7.D1));
        xy1 xy1Var = new xy1(getContext());
        this.b = xy1Var;
        xy1Var.setupColorKey(eve.U6);
        xy1Var.setFadeZoneBottom(pm.M(72.0f) + pm.n);
        xy1Var.setFadeHeightBottom(pm.M(24.0f));
        xy1Var.setFadeZoneTop(pm.M(64.0f) + pm.m);
        xy1Var.a.b(-pm.M(20.0f), false);
        frameLayout.addView(xy1Var, f2i.g());
    }

    public final void a() {
        this.d.l(new un2(this, (byte) 2));
        go2 go2Var = new go2(this);
        go2Var.n(350L);
        go2Var.o(q33.h);
        go2Var.C = false;
        go2Var.m = false;
        this.d.setItemAnimator(go2Var);
    }

    public float b() {
        float f = pm.q.y;
        for (int i = 0; i < this.d.getChildCount(); i++) {
            View childAt = this.d.getChildAt(i);
            z89 W = this.d.W(childAt);
            if (W != null) {
                zef G = this.d.j3.G(W.b());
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
