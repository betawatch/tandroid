// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class k88 {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Drawable d;
    public final Drawable e;
    public final ColorDrawable f;
    public final ep g = new ep((byte) 1);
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
    public final j49 t;
    public final j49 u;

    public k88(Context context) {
        this.m = context.getDrawable(R.drawable.media_share);
        this.o = context.getDrawable(R.drawable.media_like);
        this.n = context.getDrawable(R.drawable.media_repost);
        Drawable drawable = context.getDrawable(R.drawable.media_like_active);
        this.p = drawable;
        drawable.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
        this.q = context.getDrawable(R.drawable.media_more);
        this.r = context.getDrawable(R.drawable.menu_stream_pip);
        this.s = context.getDrawable(R.drawable.msg_delete);
        this.u = new j49(R.raw.media_mute_unmute, gl.M(28.0f), gl.M(28.0f), true, null);
        j49 j49Var = new j49(R.raw.media_mute_unmute, gl.M(28.0f), gl.M(28.0f), true, null);
        this.t = j49Var;
        j49Var.I(20, false, true);
        j49Var.stop();
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(1442840575);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setColor(-1);
        int o = en2.o(-16777216, ep7.m1);
        this.d = context.getDrawable(R.drawable.shadow_story_top);
        this.e = context.getDrawable(R.drawable.shadow_story_bottom);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setColor(o);
        this.f = new ColorDrawable(en2.f(0.1f, -16777216, -1));
    }

    public final void a(boolean z, boolean z2) {
        j49 j49Var = this.u;
        if (!z2) {
            j49Var.I(z ? 20 : 0, false, false);
            j49Var.K(z ? 20 : 0);
            return;
        }
        if (z) {
            if (j49Var.b0 > 20) {
                j49Var.I(0, false, false);
            }
            j49Var.K(20);
            j49Var.start();
            return;
        }
        int i = j49Var.b0;
        if (i == 0 || i >= 43) {
            return;
        }
        j49Var.K(43);
        j49Var.start();
    }
}
