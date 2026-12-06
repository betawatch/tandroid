// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class bd8 {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Drawable d;
    public final Drawable e;
    public final ColorDrawable f;
    public final wp g = new wp((byte) 1);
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
    public final d99 t;
    public final d99 u;

    public bd8(Context context) {
        this.m = context.getDrawable(R.drawable.media_share);
        this.o = context.getDrawable(R.drawable.media_like);
        this.n = context.getDrawable(R.drawable.media_repost);
        Drawable drawable = context.getDrawable(R.drawable.media_like_active);
        this.p = drawable;
        drawable.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
        this.q = context.getDrawable(R.drawable.media_more);
        this.r = context.getDrawable(R.drawable.menu_stream_pip);
        this.s = context.getDrawable(R.drawable.msg_delete);
        this.u = new d99(R.raw.media_mute_unmute, ul.M(28.0f), ul.M(28.0f), true, null);
        d99 d99Var = new d99(R.raw.media_mute_unmute, ul.M(28.0f), ul.M(28.0f), true, null);
        this.t = d99Var;
        d99Var.J(20, false, true);
        d99Var.stop();
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(1442840575);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setColor(-1);
        int o = qo2.o(-16777216, yt7.m1);
        this.d = context.getDrawable(R.drawable.shadow_story_top);
        this.e = context.getDrawable(R.drawable.shadow_story_bottom);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setColor(o);
        this.f = new ColorDrawable(qo2.f(0.1f, -16777216, -1));
    }

    public final void a(boolean z, boolean z2) {
        d99 d99Var = this.u;
        if (!z2) {
            d99Var.J(z ? 20 : 0, false, false);
            d99Var.L(z ? 20 : 0);
            return;
        }
        if (z) {
            if (d99Var.b0 > 20) {
                d99Var.J(0, false, false);
            }
            d99Var.L(20);
            d99Var.start();
            return;
        }
        int i = d99Var.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        d99Var.L(43);
        d99Var.start();
    }
}
