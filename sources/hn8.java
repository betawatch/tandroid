// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class hn8 {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Drawable d;
    public final Drawable e;
    public final ColorDrawable f;
    public final fr g = new fr((byte) 1);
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
    public final vj9 t;
    public final vj9 u;

    public hn8(Context context) {
        this.m = context.getDrawable(R.drawable.media_share);
        this.o = context.getDrawable(R.drawable.media_like);
        this.n = context.getDrawable(R.drawable.media_repost);
        Drawable drawable = context.getDrawable(R.drawable.media_like_active);
        this.p = drawable;
        drawable.setColorFilter(new PorterDuffColorFilter(-53704, PorterDuff.Mode.MULTIPLY));
        this.q = context.getDrawable(R.drawable.media_more);
        this.r = context.getDrawable(R.drawable.menu_stream_pip);
        this.s = context.getDrawable(R.drawable.msg_delete);
        this.u = new vj9(R.raw.media_mute_unmute, cn.M(28.0f), cn.M(28.0f), true, null);
        vj9 vj9Var = new vj9(R.raw.media_mute_unmute, cn.M(28.0f), cn.M(28.0f), true, null);
        this.t = vj9Var;
        vj9Var.J(20, false, true);
        vj9Var.stop();
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(1442840575);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setColor(-1);
        int p = or2.p(-16777216, j38.m1);
        this.d = context.getDrawable(R.drawable.shadow_story_top);
        this.e = context.getDrawable(R.drawable.shadow_story_bottom);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setColor(p);
        this.f = new ColorDrawable(or2.f(0.1f, -16777216, -1));
    }

    public final void a(boolean z, boolean z2) {
        vj9 vj9Var = this.u;
        if (!z2) {
            vj9Var.J(z ? 20 : 0, false, false);
            vj9Var.L(z ? 20 : 0);
            return;
        }
        if (z) {
            if (vj9Var.e0 > 20) {
                vj9Var.J(0, false, false);
            }
            vj9Var.L(20);
            vj9Var.start();
            return;
        }
        int i = vj9Var.e0;
        if (i == 0 || i >= 43) {
            return;
        }
        vj9Var.L(43);
        vj9Var.start();
    }
}
