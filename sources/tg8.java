// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tg8 extends FrameLayout {
    public final hwb a;
    public final d51 b;
    public final yt3 c;
    public jjc d;
    public long e;
    public float f;
    public kv4 h;
    public ngc n;
    public Runnable r;

    public tg8(Context context, trb trbVar, tl0 tl0Var) {
        super(context);
        this.e = -1L;
        this.f = 1.39f;
        a aVar = new a(context, trbVar);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        aVar.setTitle(xd6.M0(2131751162, null));
        aVar.H(-1, false);
        aVar.G(587202559, false);
        aVar.setActionBarMenuOnItemClick(new co5(this, (byte) 23));
        addView(aVar, rwe.e(-1, -2, 55));
        hwb hwbVar = new hwb(context, null, null, trbVar, tl0Var);
        this.a = hwbVar;
        hwbVar.Y0 = true;
        addView(hwbVar, rwe.d(-1, 388.0f, 87, 0.0f, 0.0f, 0.0f, 74.0f));
        d51 d51Var = new d51(trbVar, context, true);
        this.b = d51Var;
        d51Var.i(xd6.M0(2131751163, null), false, true);
        d51Var.f();
        addView(d51Var, rwe.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 16.0f));
        yt3 yt3Var = new yt3(context, xd6.M0(2131751164, null));
        this.c = yt3Var;
        yt3Var.setOnClickListener(new dy4(this, context, trbVar, (byte) 16));
        addView(yt3Var, rwe.d(-1, 32.0f, 87, 60.0f, 0.0f, 60.0f, 134.0f));
        hwbVar.setDelegate(new wn4(this));
    }

    public final void a(uq6 uq6Var, jjc jjcVar, trb trbVar) {
        int i;
        d51 d51Var = this.b;
        d51Var.a = trbVar;
        d51Var.F = false;
        d51Var.updateColors();
        int i2 = uq6Var.F;
        if (i2 <= 0 || (i = uq6Var.G) <= 0) {
            this.f = 1.39f;
        } else {
            this.f = Utilities.i(i / i2, 1.39f, 0.85f);
        }
        this.d = jjcVar;
        long j = uq6Var.d;
        if (j >= 0) {
            this.e = j;
            jjcVar.p0(j, false);
        } else {
            this.e = jjcVar.S();
        }
        String path = jjcVar.G.getPath();
        long U = jjcVar.U();
        d74 d74Var = jjcVar.d;
        d74Var.y1();
        this.a.o(false, path, U, d74Var.b0);
        long U2 = jjcVar.U();
        float max = 2.8f / Math.max(60L, U2);
        float max2 = (1.0f - max) * (this.e / Math.max(1L, jjcVar.U()));
        hwb hwbVar = this.a;
        hwbVar.setVideoLeft(max2);
        hwbVar.setVideoRight(max2 + max);
        hwbVar.a1 = 0L;
        hwbVar.b1 = U2;
        cwb cwbVar = hwbVar.h;
        if (cwbVar != null) {
            cwbVar.a(true);
        }
        hwbVar.k();
    }

    public long getTime() {
        return this.e;
    }

    public void setOnClose(Runnable runnable) {
        this.r = runnable;
    }

    public void setOnGalleryImage(ngc ngcVar) {
        this.n = ngcVar;
    }
}
