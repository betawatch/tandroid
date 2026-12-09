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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class b35 extends kjc {
    public final TextView c0;
    public final FrameLayout d0;
    public Drawable e0;
    public Drawable f0;
    public TL_stories.Boost g0;
    public final j03 h0;

    public b35(Context context) {
        super(context, 0, 0, false);
        this.h0 = new j03(getContext());
        this.d0 = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        this.c0 = textView;
        textView.setTextColor(nwb.w0(nwb.G6, this.E));
        this.c0.setTypeface(bm.o());
        this.c0.setTextSize(12.0f);
        this.c0.setGravity(17);
        this.d0.addView(this.c0, k1f.c(22.0f, -2));
        this.d0.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        FrameLayout frameLayout = this.d0;
        boolean z = kh6.a0;
        addView(frameLayout, k1f.d(-2, -2.0f, (z ? 3 : 5) | 48, z ? 9 : 0, 9.0f, z ? 0 : 9, 0.0f));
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

    @Override // kjc, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(kh6.a0 ? 0.0f : bm.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (kh6.a0 ? bm.M(70.0f) : 0), getMeasuredHeight() - 1, nwb.j0);
        }
    }

    public void setStatus(TL_stories.Boost boost) {
        this.g0 = boost;
        boolean z = boost.gift;
        FrameLayout frameLayout = this.d0;
        TextView textView = this.c0;
        qua quaVar = this.b;
        if (z || boost.giveaway) {
            frameLayout.setVisibility(0);
            int i = ((boost.expires - boost.date) / 30) / 86400;
            long j = boost.stars;
            uc0 uc0Var = this.a;
            zc0 zc0Var = this.F;
            if (j > 0) {
                quaVar.l(kh6.G((int) j, "BoostingBoostStars", new Object[0]), false);
                zc0Var.f(26);
                uc0Var.g(null, zc0Var);
                quaVar.i(null);
            } else if (boost.unclaimed) {
                quaVar.l(kh6.M0(2131753163, null), false);
                zc0Var.f(18);
                setAvatarColorByMonths(i);
                uc0Var.g(null, zc0Var);
                quaVar.i(null);
            } else if (boost.user_id == -1) {
                quaVar.l(kh6.M0(2131753164, null), false);
                zc0Var.f(19);
                setAvatarColorByMonths(i);
                uc0Var.g(null, zc0Var);
                quaVar.i(null);
            }
            String format = kh6.D0().n0().format(new Date(boost.expires * 1000));
            long j2 = boost.stars;
            qua quaVar2 = this.c;
            if (j2 > 0) {
                quaVar2.l(kh6.a0(null, null, 2131753230, format), false);
            } else {
                quaVar2.l(kh6.a0(null, null, 2131753510, format), false);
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
                textView.setText(kh6.M0(2131753487, null));
                frameLayout.setBackground(nwb.c0(bm.M(12.0f), bm.M(12.0f), nwb.r1(0.2f, -3240417)));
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
                textView.setText(kh6.M0(2131753478, null));
                frameLayout.setBackground(nwb.c0(bm.M(12.0f), bm.M(12.0f), nwb.r1(0.2f, -13397548)));
            }
        } else {
            frameLayout.setVisibility(8);
        }
        int i2 = boost.multiplier;
        if (i2 > 0) {
            String valueOf = String.valueOf(i2);
            j03 j03Var = this.h0;
            j03Var.c = valueOf;
            j03Var.e = j03Var.b.measureText(valueOf);
            j03Var.invalidateSelf();
            quaVar.i(j03Var);
        } else {
            quaVar.i(null);
        }
        if (frameLayout.getVisibility() != 0) {
            quaVar.setPadding(0, quaVar.getPaddingTop(), 0, quaVar.getPaddingBottom());
        } else {
            int M = bm.M(22.0f) + ((int) textView.getPaint().measureText(textView.getText().toString()));
            quaVar.setPadding(kh6.a0 ? M : 0, quaVar.getPaddingTop(), kh6.a0 ? 0 : M, quaVar.getPaddingBottom());
        }
    }
}
