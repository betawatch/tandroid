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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class sz4 extends xdc {
    public final TextView c0;
    public final FrameLayout d0;
    public Drawable e0;
    public Drawable f0;
    public TL_stories.Boost g0;
    public final iz2 h0;

    public sz4(Context context) {
        super(context, 0, 0, false);
        this.h0 = new iz2(getContext());
        this.d0 = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        this.c0 = textView;
        textView.setTextColor(brb.v0(brb.G6, this.E));
        this.c0.setTypeface(hm.o());
        this.c0.setTextSize(12.0f);
        this.c0.setGravity(17);
        this.d0.addView(this.c0, dve.c(22.0f, -2));
        this.d0.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        FrameLayout frameLayout = this.d0;
        boolean z = nd6.a0;
        addView(frameLayout, dve.d(-2, -2.0f, (z ? 3 : 5) | 48, z ? 9 : 0, 9.0f, z ? 0 : 9, 0.0f));
    }

    private void setAvatarColorByMonths(int i) {
        rc0 rc0Var = this.F;
        if (i == 12) {
            rc0Var.h(-31392, -2796986);
        } else if (i == 6) {
            rc0Var.h(-10703110, -12481584);
        } else {
            rc0Var.h(-6631068, -11945404);
        }
    }

    public TL_stories.Boost getBoost() {
        return this.g0;
    }

    @Override // xdc, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(nd6.a0 ? 0.0f : hm.L(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(70.0f) : 0), getMeasuredHeight() - 1, brb.j0);
        }
    }

    public void setStatus(TL_stories.Boost boost) {
        this.g0 = boost;
        boolean z = boost.gift;
        FrameLayout frameLayout = this.d0;
        TextView textView = this.c0;
        yoa yoaVar = this.b;
        if (z || boost.giveaway) {
            frameLayout.setVisibility(0);
            int i = ((boost.expires - boost.date) / 30) / 86400;
            long j = boost.stars;
            mc0 mc0Var = this.a;
            rc0 rc0Var = this.F;
            if (j > 0) {
                yoaVar.l(nd6.G((int) j, "BoostingBoostStars", new Object[0]), false);
                rc0Var.f(26);
                mc0Var.g(null, rc0Var);
                yoaVar.i(null);
            } else if (boost.unclaimed) {
                yoaVar.l(nd6.M0(2131753138, null), false);
                rc0Var.f(18);
                setAvatarColorByMonths(i);
                mc0Var.g(null, rc0Var);
                yoaVar.i(null);
            } else if (boost.user_id == -1) {
                yoaVar.l(nd6.M0(2131753139, null), false);
                rc0Var.f(19);
                setAvatarColorByMonths(i);
                mc0Var.g(null, rc0Var);
                yoaVar.i(null);
            }
            String format = nd6.D0().n0().format(new Date(boost.expires * 1000));
            long j2 = boost.stars;
            yoa yoaVar2 = this.c;
            if (j2 > 0) {
                yoaVar2.l(nd6.a0(null, null, 2131753205, format), false);
            } else {
                yoaVar2.l(nd6.a0(null, null, 2131753485, format), false);
            }
            if (boost.gift) {
                if (this.f0 == null) {
                    Drawable drawable = getResources().getDrawable(R.drawable.mini_gift);
                    this.f0 = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-3240417, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-3240417);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.f0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(hm.L(4.0f));
                textView.setText(nd6.M0(2131753462, null));
                frameLayout.setBackground(brb.c0(hm.L(12.0f), hm.L(12.0f), brb.p1(0.2f, -3240417)));
            }
            if (boost.giveaway) {
                if (this.e0 == null) {
                    Drawable drawable2 = getResources().getDrawable(R.drawable.mini_giveaway);
                    this.e0 = drawable2;
                    drawable2.setColorFilter(new PorterDuffColorFilter(-13397548, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-13397548);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.e0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(hm.L(4.0f));
                textView.setText(nd6.M0(2131753453, null));
                frameLayout.setBackground(brb.c0(hm.L(12.0f), hm.L(12.0f), brb.p1(0.2f, -13397548)));
            }
        } else {
            frameLayout.setVisibility(8);
        }
        int i2 = boost.multiplier;
        if (i2 > 0) {
            String valueOf = String.valueOf(i2);
            iz2 iz2Var = this.h0;
            iz2Var.c = valueOf;
            iz2Var.e = iz2Var.b.measureText(valueOf);
            iz2Var.invalidateSelf();
            yoaVar.i(iz2Var);
        } else {
            yoaVar.i(null);
        }
        if (frameLayout.getVisibility() != 0) {
            yoaVar.setPadding(0, yoaVar.getPaddingTop(), 0, yoaVar.getPaddingBottom());
        } else {
            int L = hm.L(22.0f) + ((int) textView.getPaint().measureText(textView.getText().toString()));
            yoaVar.setPadding(nd6.a0 ? L : 0, yoaVar.getPaddingTop(), nd6.a0 ? 0 : L, yoaVar.getPaddingBottom());
        }
    }
}
