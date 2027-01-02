// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class d98 {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Drawable d;
    public final Drawable e;
    public final ColorDrawable f;
    public final sq g = new sq((byte) 1);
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
    public final n39 t;
    public final n39 u;

    public d98(Context context) {
        this.m = context.getDrawable(R.drawable.media_share);
        this.o = context.getDrawable(R.drawable.media_like);
        this.n = context.getDrawable(R.drawable.media_repost);
        Drawable drawable = context.getDrawable(R.drawable.media_like_active);
        this.p = drawable;
        drawable.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
        this.q = context.getDrawable(R.drawable.media_more);
        this.r = context.getDrawable(R.drawable.menu_stream_pip);
        this.s = context.getDrawable(R.drawable.msg_delete);
        this.u = new n39(R.raw.media_mute_unmute, pm.M(28.0f), pm.M(28.0f), true, null);
        n39 n39Var = new n39(R.raw.media_mute_unmute, pm.M(28.0f), pm.M(28.0f), true, null);
        this.t = n39Var;
        n39Var.J(20, false, true);
        n39Var.stop();
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(1442840575);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setColor(-1);
        int p = im2.p(-16777216, jq7.m1);
        this.d = context.getDrawable(R.drawable.shadow_story_top);
        this.e = context.getDrawable(R.drawable.shadow_story_bottom);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setColor(p);
        this.f = new ColorDrawable(im2.f(0.1f, -16777216, -1));
    }

    public final void a(boolean z, boolean z2) {
        n39 n39Var = this.u;
        if (!z2) {
            n39Var.J(z ? 20 : 0, false, false);
            n39Var.L(z ? 20 : 0);
            return;
        }
        if (z) {
            if (n39Var.e0 > 20) {
                n39Var.J(0, false, false);
            }
            n39Var.L(20);
            n39Var.start();
            return;
        }
        int i = n39Var.e0;
        if (i == 0 || i >= 43) {
            return;
        }
        n39Var.L(43);
        n39Var.start();
    }
}
