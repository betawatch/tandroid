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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class r15 extends kic {
    public final TextView c0;
    public final FrameLayout d0;
    public Drawable e0;
    public Drawable f0;
    public TL_stories.Boost g0;
    public final zz2 h0;

    public r15(Context context) {
        super(context, 0, 0, false);
        this.h0 = new zz2(getContext());
        this.d0 = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        this.c0 = textView;
        textView.setTextColor(lvb.v0(lvb.G6, this.E));
        this.c0.setTypeface(pl.o());
        this.c0.setTextSize(12.0f);
        this.c0.setGravity(17);
        this.d0.addView(this.c0, j0f.c(22.0f, -2));
        this.d0.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        FrameLayout frameLayout = this.d0;
        boolean z = ag6.a0;
        addView(frameLayout, j0f.d(-2, -2.0f, (z ? 3 : 5) | 48, z ? 9 : 0, 9.0f, z ? 0 : 9, 0.0f));
    }

    private void setAvatarColorByMonths(int i) {
        pc0 pc0Var = this.F;
        if (i == 12) {
            pc0Var.h(-31392, -2796986);
        } else if (i == 6) {
            pc0Var.h(-10703110, -12481584);
        } else {
            pc0Var.h(-6631068, -11945404);
        }
    }

    public TL_stories.Boost getBoost() {
        return this.g0;
    }

    @Override // kic, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(ag6.a0 ? 0.0f : pl.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ag6.a0 ? pl.M(70.0f) : 0), getMeasuredHeight() - 1, lvb.j0);
        }
    }

    public void setStatus(TL_stories.Boost boost) {
        this.g0 = boost;
        boolean z = boost.gift;
        FrameLayout frameLayout = this.d0;
        TextView textView = this.c0;
        gta gtaVar = this.b;
        if (z || boost.giveaway) {
            frameLayout.setVisibility(0);
            int i = ((boost.expires - boost.date) / 30) / 86400;
            long j = boost.stars;
            kc0 kc0Var = this.a;
            pc0 pc0Var = this.F;
            if (j > 0) {
                gtaVar.l(ag6.G((int) j, "BoostingBoostStars", new Object[0]), false);
                pc0Var.f(26);
                kc0Var.g(null, pc0Var);
                gtaVar.i(null);
            } else if (boost.unclaimed) {
                gtaVar.l(ag6.M0(2131753162, null), false);
                pc0Var.f(18);
                setAvatarColorByMonths(i);
                kc0Var.g(null, pc0Var);
                gtaVar.i(null);
            } else if (boost.user_id == -1) {
                gtaVar.l(ag6.M0(2131753163, null), false);
                pc0Var.f(19);
                setAvatarColorByMonths(i);
                kc0Var.g(null, pc0Var);
                gtaVar.i(null);
            }
            String format = ag6.D0().n0().format(new Date(boost.expires * 1000));
            long j2 = boost.stars;
            gta gtaVar2 = this.c;
            if (j2 > 0) {
                gtaVar2.l(ag6.a0(null, null, 2131753229, format), false);
            } else {
                gtaVar2.l(ag6.a0(null, null, 2131753509, format), false);
            }
            if (boost.gift) {
                if (this.f0 == null) {
                    Drawable drawable = getResources().getDrawable(R.drawable.mini_gift);
                    this.f0 = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-3240417, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-3240417);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.f0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(pl.M(4.0f));
                textView.setText(ag6.M0(2131753486, null));
                frameLayout.setBackground(lvb.c0(pl.M(12.0f), pl.M(12.0f), lvb.p1(0.2f, -3240417)));
            }
            if (boost.giveaway) {
                if (this.e0 == null) {
                    Drawable drawable2 = getResources().getDrawable(R.drawable.mini_giveaway);
                    this.e0 = drawable2;
                    drawable2.setColorFilter(new PorterDuffColorFilter(-13397548, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-13397548);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.e0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(pl.M(4.0f));
                textView.setText(ag6.M0(2131753477, null));
                frameLayout.setBackground(lvb.c0(pl.M(12.0f), pl.M(12.0f), lvb.p1(0.2f, -13397548)));
            }
        } else {
            frameLayout.setVisibility(8);
        }
        int i2 = boost.multiplier;
        if (i2 > 0) {
            String valueOf = String.valueOf(i2);
            zz2 zz2Var = this.h0;
            zz2Var.c = valueOf;
            zz2Var.e = zz2Var.b.measureText(valueOf);
            zz2Var.invalidateSelf();
            gtaVar.i(zz2Var);
        } else {
            gtaVar.i(null);
        }
        if (frameLayout.getVisibility() != 0) {
            gtaVar.setPadding(0, gtaVar.getPaddingTop(), 0, gtaVar.getPaddingBottom());
        } else {
            int M = pl.M(22.0f) + ((int) textView.getPaint().measureText(textView.getText().toString()));
            gtaVar.setPadding(ag6.a0 ? M : 0, gtaVar.getPaddingTop(), ag6.a0 ? 0 : M, gtaVar.getPaddingBottom());
        }
    }
}
