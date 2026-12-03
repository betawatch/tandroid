// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class lb8 {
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
    public final k79 t;
    public final k79 u;

    public lb8(Context context) {
        this.m = context.getDrawable(R.drawable.media_share);
        this.o = context.getDrawable(R.drawable.media_like);
        this.n = context.getDrawable(R.drawable.media_repost);
        Drawable drawable = context.getDrawable(R.drawable.media_like_active);
        this.p = drawable;
        drawable.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
        this.q = context.getDrawable(R.drawable.media_more);
        this.r = context.getDrawable(R.drawable.menu_stream_pip);
        this.s = context.getDrawable(R.drawable.msg_delete);
        this.u = new k79(R.raw.media_mute_unmute, ol.M(28.0f), ol.M(28.0f), true, null);
        k79 k79Var = new k79(R.raw.media_mute_unmute, ol.M(28.0f), ol.M(28.0f), true, null);
        this.t = k79Var;
        k79Var.J(20, false, true);
        k79Var.stop();
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(1442840575);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setColor(-1);
        int o = lo2.o(-16777216, ds7.m1);
        this.d = context.getDrawable(R.drawable.shadow_story_top);
        this.e = context.getDrawable(R.drawable.shadow_story_bottom);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setColor(o);
        this.f = new ColorDrawable(lo2.f(0.1f, -16777216, -1));
    }

    public final void a(boolean z, boolean z2) {
        k79 k79Var = this.u;
        if (!z2) {
            k79Var.J(z ? 20 : 0, false, false);
            k79Var.L(z ? 20 : 0);
            return;
        }
        if (z) {
            if (k79Var.b0 > 20) {
                k79Var.J(0, false, false);
            }
            k79Var.L(20);
            k79Var.start();
            return;
        }
        int i = k79Var.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        k79Var.L(43);
        k79Var.start();
    }
}
