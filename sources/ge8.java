// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ge8 {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Drawable d;
    public final Drawable e;
    public final ColorDrawable f;
    public final dq g = new dq((byte) 1);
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
    public final ia9 t;
    public final ia9 u;

    public ge8(Context context) {
        this.m = context.getDrawable(R.drawable.media_share);
        this.o = context.getDrawable(R.drawable.media_like);
        this.n = context.getDrawable(R.drawable.media_repost);
        Drawable drawable = context.getDrawable(R.drawable.media_like_active);
        this.p = drawable;
        drawable.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
        this.q = context.getDrawable(R.drawable.media_more);
        this.r = context.getDrawable(R.drawable.menu_stream_pip);
        this.s = context.getDrawable(R.drawable.msg_delete);
        this.u = new ia9(R.raw.media_mute_unmute, bm.M(28.0f), bm.M(28.0f), true, null);
        ia9 ia9Var = new ia9(R.raw.media_mute_unmute, bm.M(28.0f), bm.M(28.0f), true, null);
        this.t = ia9Var;
        ia9Var.J(20, false, true);
        ia9Var.stop();
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(1442840575);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setColor(-1);
        int o = vo2.o(-16777216, dv7.m1);
        this.d = context.getDrawable(R.drawable.shadow_story_top);
        this.e = context.getDrawable(R.drawable.shadow_story_bottom);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setColor(o);
        this.f = new ColorDrawable(vo2.f(0.1f, -16777216, -1));
    }

    public final void a(boolean z, boolean z2) {
        ia9 ia9Var = this.u;
        if (!z2) {
            ia9Var.J(z ? 20 : 0, false, false);
            ia9Var.L(z ? 20 : 0);
            return;
        }
        if (z) {
            if (ia9Var.b0 > 20) {
                ia9Var.J(0, false, false);
            }
            ia9Var.L(20);
            ia9Var.start();
            return;
        }
        int i = ia9Var.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        ia9Var.L(43);
        ia9Var.start();
    }
}
