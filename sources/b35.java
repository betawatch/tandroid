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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class b35 extends ajc {
    public final TextView c0;
    public final FrameLayout d0;
    public Drawable e0;
    public Drawable f0;
    public TL_stories.Boost g0;
    public final g03 h0;

    public b35(Context context) {
        super(context, 0, 0, false);
        this.h0 = new g03(getContext());
        this.d0 = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        this.c0 = textView;
        textView.setTextColor(jwb.w0(jwb.G6, this.E));
        this.c0.setTypeface(am.o());
        this.c0.setTextSize(12.0f);
        this.c0.setGravity(17);
        this.d0.addView(this.c0, b1f.c(22.0f, -2));
        this.d0.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        FrameLayout frameLayout = this.d0;
        boolean z = jh6.a0;
        addView(frameLayout, b1f.d(-2, -2.0f, (z ? 3 : 5) | 48, z ? 9 : 0, 9.0f, z ? 0 : 9, 0.0f));
    }

    private void setAvatarColorByMonths(int i) {
        zc0 zc0Var = this.F;
        if (i == 12) {
            zc0Var.h(-31392, -2796986);
        } else if (i == 6) {
            zc0Var.h(-10703110, -12481584);
        } else {
            zc0Var.h(-6631068, -11945404);
        }
    }

    public TL_stories.Boost getBoost() {
        return this.g0;
    }

    @Override // ajc, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(jh6.a0 ? 0.0f : am.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (jh6.a0 ? am.M(70.0f) : 0), getMeasuredHeight() - 1, jwb.j0);
        }
    }

    public void setStatus(TL_stories.Boost boost) {
        this.g0 = boost;
        boolean z = boost.gift;
        FrameLayout frameLayout = this.d0;
        TextView textView = this.c0;
        kua kuaVar = this.b;
        if (z || boost.giveaway) {
            frameLayout.setVisibility(0);
            int i = ((boost.expires - boost.date) / 30) / 86400;
            long j = boost.stars;
            uc0 uc0Var = this.a;
            zc0 zc0Var = this.F;
            if (j > 0) {
                kuaVar.l(jh6.G((int) j, "BoostingBoostStars", new Object[0]), false);
                zc0Var.f(26);
                uc0Var.g(null, zc0Var);
                kuaVar.i(null);
            } else if (boost.unclaimed) {
                kuaVar.l(jh6.M0(2131753164, null), false);
                zc0Var.f(18);
                setAvatarColorByMonths(i);
                uc0Var.g(null, zc0Var);
                kuaVar.i(null);
            } else if (boost.user_id == -1) {
                kuaVar.l(jh6.M0(2131753165, null), false);
                zc0Var.f(19);
                setAvatarColorByMonths(i);
                uc0Var.g(null, zc0Var);
                kuaVar.i(null);
            }
            String format = jh6.D0().n0().format(new Date(boost.expires * 1000));
            long j2 = boost.stars;
            kua kuaVar2 = this.c;
            if (j2 > 0) {
                kuaVar2.l(jh6.a0(null, null, 2131753231, format), false);
            } else {
                kuaVar2.l(jh6.a0(null, null, 2131753511, format), false);
            }
            if (boost.gift) {
                if (this.f0 == null) {
                    Drawable drawable = getResources().getDrawable(R.drawable.mini_gift);
                    this.f0 = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-3240417, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-3240417);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.f0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(am.M(4.0f));
                textView.setText(jh6.M0(2131753488, null));
                frameLayout.setBackground(jwb.c0(am.M(12.0f), am.M(12.0f), jwb.r1(0.2f, -3240417)));
            }
            if (boost.giveaway) {
                if (this.e0 == null) {
                    Drawable drawable2 = getResources().getDrawable(R.drawable.mini_giveaway);
                    this.e0 = drawable2;
                    drawable2.setColorFilter(new PorterDuffColorFilter(-13397548, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-13397548);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.e0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(am.M(4.0f));
                textView.setText(jh6.M0(2131753479, null));
                frameLayout.setBackground(jwb.c0(am.M(12.0f), am.M(12.0f), jwb.r1(0.2f, -13397548)));
            }
        } else {
            frameLayout.setVisibility(8);
        }
        int i2 = boost.multiplier;
        if (i2 > 0) {
            String valueOf = String.valueOf(i2);
            g03 g03Var = this.h0;
            g03Var.c = valueOf;
            g03Var.e = g03Var.b.measureText(valueOf);
            g03Var.invalidateSelf();
            kuaVar.i(g03Var);
        } else {
            kuaVar.i(null);
        }
        if (frameLayout.getVisibility() != 0) {
            kuaVar.setPadding(0, kuaVar.getPaddingTop(), 0, kuaVar.getPaddingBottom());
        } else {
            int M = am.M(22.0f) + ((int) textView.getPaint().measureText(textView.getText().toString()));
            kuaVar.setPadding(jh6.a0 ? M : 0, kuaVar.getPaddingTop(), jh6.a0 ? 0 : M, kuaVar.getPaddingBottom());
        }
    }
}
