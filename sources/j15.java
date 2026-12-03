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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class j15 extends vgc {
    public final TextView c0;
    public final FrameLayout d0;
    public Drawable e0;
    public Drawable f0;
    public TL_stories.Boost g0;
    public final a03 h0;

    public j15(Context context) {
        super(context, 0, 0, false);
        this.h0 = new a03(getContext());
        this.d0 = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        this.c0 = textView;
        textView.setTextColor(wtb.v0(wtb.G6, this.E));
        this.c0.setTypeface(pl.o());
        this.c0.setTextSize(12.0f);
        this.c0.setGravity(17);
        this.d0.addView(this.c0, sye.c(22.0f, -2));
        this.d0.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        FrameLayout frameLayout = this.d0;
        boolean z = qf6.a0;
        addView(frameLayout, sye.d(-2, -2.0f, (z ? 3 : 5) | 48, z ? 9 : 0, 9.0f, z ? 0 : 9, 0.0f));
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

    @Override // vgc, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(qf6.a0 ? 0.0f : pl.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qf6.a0 ? pl.M(70.0f) : 0), getMeasuredHeight() - 1, wtb.j0);
        }
    }

    public void setStatus(TL_stories.Boost boost) {
        this.g0 = boost;
        boolean z = boost.gift;
        FrameLayout frameLayout = this.d0;
        TextView textView = this.c0;
        ura uraVar = this.b;
        if (z || boost.giveaway) {
            frameLayout.setVisibility(0);
            int i = ((boost.expires - boost.date) / 30) / 86400;
            long j = boost.stars;
            kc0 kc0Var = this.a;
            pc0 pc0Var = this.F;
            if (j > 0) {
                uraVar.l(qf6.G((int) j, "BoostingBoostStars", new Object[0]), false);
                pc0Var.f(26);
                kc0Var.g(null, pc0Var);
                uraVar.i(null);
            } else if (boost.unclaimed) {
                uraVar.l(qf6.M0(2131753162, null), false);
                pc0Var.f(18);
                setAvatarColorByMonths(i);
                kc0Var.g(null, pc0Var);
                uraVar.i(null);
            } else if (boost.user_id == -1) {
                uraVar.l(qf6.M0(2131753163, null), false);
                pc0Var.f(19);
                setAvatarColorByMonths(i);
                kc0Var.g(null, pc0Var);
                uraVar.i(null);
            }
            String format = qf6.D0().n0().format(new Date(boost.expires * 1000));
            long j2 = boost.stars;
            ura uraVar2 = this.c;
            if (j2 > 0) {
                uraVar2.l(qf6.a0(null, null, 2131753229, format), false);
            } else {
                uraVar2.l(qf6.a0(null, null, 2131753509, format), false);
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
                textView.setText(qf6.M0(2131753486, null));
                frameLayout.setBackground(wtb.c0(pl.M(12.0f), pl.M(12.0f), wtb.p1(0.2f, -3240417)));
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
                textView.setText(qf6.M0(2131753477, null));
                frameLayout.setBackground(wtb.c0(pl.M(12.0f), pl.M(12.0f), wtb.p1(0.2f, -13397548)));
            }
        } else {
            frameLayout.setVisibility(8);
        }
        int i2 = boost.multiplier;
        if (i2 > 0) {
            String valueOf = String.valueOf(i2);
            a03 a03Var = this.h0;
            a03Var.c = valueOf;
            a03Var.e = a03Var.b.measureText(valueOf);
            a03Var.invalidateSelf();
            uraVar.i(a03Var);
        } else {
            uraVar.i(null);
        }
        if (frameLayout.getVisibility() != 0) {
            uraVar.setPadding(0, uraVar.getPaddingTop(), 0, uraVar.getPaddingBottom());
        } else {
            int M = pl.M(22.0f) + ((int) textView.getPaint().measureText(textView.getText().toString()));
            uraVar.setPadding(qf6.a0 ? M : 0, uraVar.getPaddingTop(), qf6.a0 ? 0 : M, uraVar.getPaddingBottom());
        }
    }
}
