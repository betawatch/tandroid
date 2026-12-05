// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class uc8 {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Drawable d;
    public final Drawable e;
    public final ColorDrawable f;
    public final rp g = new rp((byte) 1);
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
    public final u89 t;
    public final u89 u;

    public uc8(Context context) {
        this.m = context.getDrawable(R.drawable.media_share);
        this.o = context.getDrawable(R.drawable.media_like);
        this.n = context.getDrawable(R.drawable.media_repost);
        Drawable drawable = context.getDrawable(R.drawable.media_like_active);
        this.p = drawable;
        drawable.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
        this.q = context.getDrawable(R.drawable.media_more);
        this.r = context.getDrawable(R.drawable.menu_stream_pip);
        this.s = context.getDrawable(R.drawable.msg_delete);
        this.u = new u89(R.raw.media_mute_unmute, pl.M(28.0f), pl.M(28.0f), true, null);
        u89 u89Var = new u89(R.raw.media_mute_unmute, pl.M(28.0f), pl.M(28.0f), true, null);
        this.t = u89Var;
        u89Var.J(20, false, true);
        u89Var.stop();
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(1442840575);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setColor(-1);
        int o = mo2.o(-16777216, rt7.m1);
        this.d = context.getDrawable(R.drawable.shadow_story_top);
        this.e = context.getDrawable(R.drawable.shadow_story_bottom);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setColor(o);
        this.f = new ColorDrawable(mo2.f(0.1f, -16777216, -1));
    }

    public final void a(boolean z, boolean z2) {
        u89 u89Var = this.u;
        if (!z2) {
            u89Var.J(z ? 20 : 0, false, false);
            u89Var.L(z ? 20 : 0);
            return;
        }
        if (z) {
            if (u89Var.b0 > 20) {
                u89Var.J(0, false, false);
            }
            u89Var.L(20);
            u89Var.start();
            return;
        }
        int i = u89Var.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        u89Var.L(43);
        u89Var.start();
    }
}
