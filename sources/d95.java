// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Date;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class d95 extends ewc {
    public final TextView f0;
    public final FrameLayout g0;
    public Drawable h0;
    public Drawable i0;
    public TL_stories.Boost j0;
    public final a33 k0;

    public d95(Context context) {
        super(context, 0, 0, false);
        this.k0 = new a33(getContext());
        this.g0 = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        this.f0 = textView;
        textView.setTextColor(l8c.u0(l8c.A6, this.H));
        this.f0.setTypeface(cn.o());
        this.f0.setTextSize(12.0f);
        this.f0.setGravity(17);
        this.g0.addView(this.f0, mgf.c(22.0f, -2));
        this.g0.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        FrameLayout frameLayout = this.g0;
        boolean z = xo6.a0;
        addView(frameLayout, mgf.d(-2, -2.0f, (z ? 3 : 5) | 48, z ? 9 : 0, 9.0f, z ? 0 : 9, 0.0f));
    }

    private void setAvatarColorByMonths(int i) {
        le0 le0Var = this.I;
        if (i == 12) {
            le0Var.h(-31392, -2796986);
        } else if (i == 6) {
            le0Var.h(-10703110, -12481584);
        } else {
            le0Var.h(-6631068, -11945404);
        }
    }

    public TL_stories.Boost getBoost() {
        return this.j0;
    }

    @Override // ewc, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.W) {
            canvas.drawLine(xo6.a0 ? 0.0f : cn.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xo6.a0 ? cn.M(70.0f) : 0), getMeasuredHeight() - 1, l8c.h0);
        }
    }

    public void setStatus(TL_stories.Boost boost) {
        this.j0 = boost;
        boolean z = boost.gift;
        FrameLayout frameLayout = this.g0;
        TextView textView = this.f0;
        p5b p5bVar = this.b;
        if (z || boost.giveaway) {
            frameLayout.setVisibility(0);
            int i = ((boost.expires - boost.date) / 30) / 86400;
            long j = boost.stars;
            ge0 ge0Var = this.a;
            le0 le0Var = this.I;
            if (j > 0) {
                p5bVar.l(xo6.G((int) j, "BoostingBoostStars", new Object[0]), false);
                le0Var.f(26);
                ge0Var.g(null, le0Var);
                p5bVar.i(null);
            } else if (boost.unclaimed) {
                p5bVar.l(xo6.M0(2131753132, null), false);
                le0Var.f(18);
                setAvatarColorByMonths(i);
                ge0Var.g(null, le0Var);
                p5bVar.i(null);
            } else if (boost.user_id == -1) {
                p5bVar.l(xo6.M0(2131753133, null), false);
                le0Var.f(19);
                setAvatarColorByMonths(i);
                ge0Var.g(null, le0Var);
                p5bVar.i(null);
            }
            String format = xo6.D0().n0().format(new Date(boost.expires * 1000));
            long j2 = boost.stars;
            p5b p5bVar2 = this.c;
            if (j2 > 0) {
                p5bVar2.l(xo6.a0(null, null, 2131753199, format), false);
            } else {
                p5bVar2.l(xo6.a0(null, null, 2131753479, format), false);
            }
            if (boost.gift) {
                if (this.i0 == null) {
                    Drawable drawable = getResources().getDrawable(R.drawable.mini_gift);
                    this.i0 = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-3240417, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-3240417);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.i0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(cn.M(4.0f));
                textView.setText(xo6.M0(2131753456, null));
                frameLayout.setBackground(l8c.a0(cn.M(12.0f), cn.M(12.0f), l8c.q1(0.2f, -3240417)));
            }
            if (boost.giveaway) {
                if (this.h0 == null) {
                    Drawable drawable2 = getResources().getDrawable(R.drawable.mini_giveaway);
                    this.h0 = drawable2;
                    drawable2.setColorFilter(new PorterDuffColorFilter(-13397548, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-13397548);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.h0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(cn.M(4.0f));
                textView.setText(xo6.M0(2131753447, null));
                frameLayout.setBackground(l8c.a0(cn.M(12.0f), cn.M(12.0f), l8c.q1(0.2f, -13397548)));
            }
        } else {
            frameLayout.setVisibility(8);
        }
        int i2 = boost.multiplier;
        if (i2 > 0) {
            String valueOf = String.valueOf(i2);
            a33 a33Var = this.k0;
            a33Var.c = valueOf;
            a33Var.e = a33Var.b.measureText(valueOf);
            a33Var.invalidateSelf();
            p5bVar.i(a33Var);
        } else {
            p5bVar.i(null);
        }
        if (frameLayout.getVisibility() != 0) {
            p5bVar.setPadding(0, p5bVar.getPaddingTop(), 0, p5bVar.getPaddingBottom());
        } else {
            int M = cn.M(22.0f) + ((int) j19.e(textView, textView.getPaint()));
            p5bVar.setPadding(xo6.a0 ? M : 0, p5bVar.getPaddingTop(), xo6.a0 ? 0 : M, p5bVar.getPaddingBottom());
        }
    }
}
