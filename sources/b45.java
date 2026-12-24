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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class b45 extends wnc {
    public final TextView c0;
    public final FrameLayout d0;
    public Drawable e0;
    public Drawable f0;
    public TL_stories.Boost g0;
    public final q03 h0;

    public b45(Context context) {
        super(context, 0, 0, false);
        this.h0 = new q03(getContext());
        this.d0 = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        this.c0 = textView;
        textView.setTextColor(p0c.u0(p0c.A6, this.E));
        this.c0.setTypeface(bm.o());
        this.c0.setTextSize(12.0f);
        this.c0.setGravity(17);
        this.d0.addView(this.c0, o6f.c(22.0f, -2));
        this.d0.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        FrameLayout frameLayout = this.d0;
        boolean z = wi6.a0;
        addView(frameLayout, o6f.d(-2, -2.0f, (z ? 3 : 5) | 48, z ? 9 : 0, 9.0f, z ? 0 : 9, 0.0f));
    }

    private void setAvatarColorByMonths(int i) {
        ad0 ad0Var = this.F;
        if (i == 12) {
            ad0Var.h(-31392, -2796986);
        } else if (i == 6) {
            ad0Var.h(-10703110, -12481584);
        } else {
            ad0Var.h(-6631068, -11945404);
        }
    }

    public TL_stories.Boost getBoost() {
        return this.g0;
    }

    @Override // wnc, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(wi6.a0 ? 0.0f : bm.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (wi6.a0 ? bm.M(70.0f) : 0), getMeasuredHeight() - 1, p0c.h0);
        }
    }

    public void setStatus(TL_stories.Boost boost) {
        this.g0 = boost;
        boolean z = boost.gift;
        FrameLayout frameLayout = this.d0;
        TextView textView = this.c0;
        xxa xxaVar = this.b;
        if (z || boost.giveaway) {
            frameLayout.setVisibility(0);
            int i = ((boost.expires - boost.date) / 30) / 86400;
            long j = boost.stars;
            vc0 vc0Var = this.a;
            ad0 ad0Var = this.F;
            if (j > 0) {
                xxaVar.l(wi6.G((int) j, "BoostingBoostStars", new Object[0]), false);
                ad0Var.f(26);
                vc0Var.g(null, ad0Var);
                xxaVar.i(null);
            } else if (boost.unclaimed) {
                xxaVar.l(wi6.M0(2131753164, null), false);
                ad0Var.f(18);
                setAvatarColorByMonths(i);
                vc0Var.g(null, ad0Var);
                xxaVar.i(null);
            } else if (boost.user_id == -1) {
                xxaVar.l(wi6.M0(2131753165, null), false);
                ad0Var.f(19);
                setAvatarColorByMonths(i);
                vc0Var.g(null, ad0Var);
                xxaVar.i(null);
            }
            String format = wi6.D0().n0().format(new Date(boost.expires * 1000));
            long j2 = boost.stars;
            xxa xxaVar2 = this.c;
            if (j2 > 0) {
                xxaVar2.l(wi6.a0(null, null, 2131753231, format), false);
            } else {
                xxaVar2.l(wi6.a0(null, null, 2131753511, format), false);
            }
            if (boost.gift) {
                if (this.f0 == null) {
                    Drawable drawable = getResources().getDrawable(R.drawable.mini_gift);
                    this.f0 = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-3240417, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-3240417);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.f0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(bm.M(4.0f));
                textView.setText(wi6.M0(2131753488, null));
                frameLayout.setBackground(p0c.a0(bm.M(12.0f), bm.M(12.0f), p0c.p1(0.2f, -3240417)));
            }
            if (boost.giveaway) {
                if (this.e0 == null) {
                    Drawable drawable2 = getResources().getDrawable(R.drawable.mini_giveaway);
                    this.e0 = drawable2;
                    drawable2.setColorFilter(new PorterDuffColorFilter(-13397548, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-13397548);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.e0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(bm.M(4.0f));
                textView.setText(wi6.M0(2131753479, null));
                frameLayout.setBackground(p0c.a0(bm.M(12.0f), bm.M(12.0f), p0c.p1(0.2f, -13397548)));
            }
        } else {
            frameLayout.setVisibility(8);
        }
        int i2 = boost.multiplier;
        if (i2 > 0) {
            String valueOf = String.valueOf(i2);
            q03 q03Var = this.h0;
            q03Var.c = valueOf;
            q03Var.e = q03Var.b.measureText(valueOf);
            q03Var.invalidateSelf();
            xxaVar.i(q03Var);
        } else {
            xxaVar.i(null);
        }
        if (frameLayout.getVisibility() != 0) {
            xxaVar.setPadding(0, xxaVar.getPaddingTop(), 0, xxaVar.getPaddingBottom());
        } else {
            int M = bm.M(22.0f) + ((int) vu8.e(textView, textView.getPaint()));
            xxaVar.setPadding(wi6.a0 ? M : 0, xxaVar.getPaddingTop(), wi6.a0 ? 0 : M, xxaVar.getPaddingBottom());
        }
    }
}
