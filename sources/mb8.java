// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class mb8 {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Drawable d;
    public final Drawable e;
    public final ColorDrawable f;
    public final qp g = new qp((byte) 1);
    public final RectF h = new RectF();
    public final RectF i = new RectF();
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public final Paint l = new Paint();
    public final Drawable m;
    public final Drawable n;
    public final Drawable o;
    public final Drawable p;
    public final Drawable q;
    public final Drawable r;
    public final Drawable s;
    public final l79 t;
    public final l79 u;

    public mb8(Context context) {
        this.m = context.getDrawable(R.drawable.media_share);
        this.o = context.getDrawable(R.drawable.media_like);
        this.n = context.getDrawable(R.drawable.media_repost);
        Drawable drawable = context.getDrawable(R.drawable.media_like_active);
        this.p = drawable;
        drawable.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
        this.q = context.getDrawable(R.drawable.media_more);
        this.r = context.getDrawable(R.drawable.menu_stream_pip);
        this.s = context.getDrawable(R.drawable.msg_delete);
        this.u = new l79(R.raw.media_mute_unmute, ol.M(28.0f), ol.M(28.0f), true, null);
        l79 l79Var = new l79(R.raw.media_mute_unmute, ol.M(28.0f), ol.M(28.0f), true, null);
        this.t = l79Var;
        l79Var.I(20, false, true);
        l79Var.stop();
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(1442840575);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setColor(-1);
        int o = lo2.o(-16777216, es7.m1);
        this.d = context.getDrawable(R.drawable.shadow_story_top);
        this.e = context.getDrawable(R.drawable.shadow_story_bottom);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setColor(o);
        this.f = new ColorDrawable(lo2.f(0.1f, -16777216, -1));
    }

    public final void a(boolean z, boolean z2) {
        l79 l79Var = this.u;
        if (!z2) {
            l79Var.I(z ? 20 : 0, false, false);
            l79Var.K(z ? 20 : 0);
            return;
        }
        if (z) {
            if (l79Var.b0 > 20) {
                l79Var.I(0, false, false);
            }
            l79Var.K(20);
            l79Var.start();
            return;
        }
        int i = l79Var.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        l79Var.K(43);
        l79Var.start();
    }
}
