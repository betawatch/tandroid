// default package

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class eba extends kaa {
    public final /* synthetic */ dkb O;
    public final /* synthetic */ kba P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eba(kba kbaVar, dkb dkbVar, Context context) {
        super(context);
        this.P = kbaVar;
        this.O = dkbVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new iaa(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, qo2.o(-16777216, yt7.p2)});
    }

    @Override // kaa
    public final void b(int i) {
        zjb zjbVar;
        kba kbaVar = this.P;
        fba fbaVar = kbaVar.F;
        if (kbaVar.x) {
            return;
        }
        if (fbaVar.getCurrentItem() != i) {
            try {
                fbaVar.x(i, false);
            } catch (Throwable th) {
                if4.g(th, true);
                fbaVar.getAdapter().g();
                fbaVar.x(i, false);
            }
        }
        dkb dkbVar = this.O;
        if (dkbVar.O0 == null || (zjbVar = dkbVar.u0) == null) {
            return;
        }
        if (i < 10) {
            zjbVar.h(false);
        } else if (i >= this.F.size() - 10) {
            dkbVar.u0.h(true);
        }
    }
}
