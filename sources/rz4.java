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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rz4 extends tec {
    public final TextView c0;
    public final FrameLayout d0;
    public Drawable e0;
    public Drawable f0;
    public TL_stories.Boost g0;
    public final ny2 h0;

    public rz4(Context context) {
        super(context, 0, 0, false);
        this.h0 = new ny2(getContext());
        this.d0 = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        this.c0 = textView;
        textView.setTextColor(xrb.v0(xrb.G6, this.E));
        this.c0.setTypeface(hl.o());
        this.c0.setTextSize(12.0f);
        this.c0.setGravity(17);
        this.d0.addView(this.c0, rwe.c(22.0f, -2));
        this.d0.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        FrameLayout frameLayout = this.d0;
        boolean z = xd6.a0;
        addView(frameLayout, rwe.d(-2, -2.0f, (z ? 3 : 5) | 48, z ? 9 : 0, 9.0f, z ? 0 : 9, 0.0f));
    }

    private void setAvatarColorByMonths(int i) {
        rb0 rb0Var = this.F;
        if (i == 12) {
            rb0Var.h(-31392, -2796986);
        } else if (i == 6) {
            rb0Var.h(-10703110, -12481584);
        } else {
            rb0Var.h(-6631068, -11945404);
        }
    }

    public TL_stories.Boost getBoost() {
        return this.g0;
    }

    @Override // tec, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(xd6.a0 ? 0.0f : hl.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xd6.a0 ? hl.M(70.0f) : 0), getMeasuredHeight() - 1, xrb.j0);
        }
    }

    public void setStatus(TL_stories.Boost boost) {
        this.g0 = boost;
        boolean z = boost.gift;
        FrameLayout frameLayout = this.d0;
        TextView textView = this.c0;
        xpa xpaVar = this.b;
        if (z || boost.giveaway) {
            frameLayout.setVisibility(0);
            int i = ((boost.expires - boost.date) / 30) / 86400;
            long j = boost.stars;
            mb0 mb0Var = this.a;
            rb0 rb0Var = this.F;
            if (j > 0) {
                xpaVar.l(xd6.G((int) j, "BoostingBoostStars", new Object[0]), false);
                rb0Var.f(26);
                mb0Var.g(null, rb0Var);
                xpaVar.i(null);
            } else if (boost.unclaimed) {
                xpaVar.l(xd6.M0(2131753162, null), false);
                rb0Var.f(18);
                setAvatarColorByMonths(i);
                mb0Var.g(null, rb0Var);
                xpaVar.i(null);
            } else if (boost.user_id == -1) {
                xpaVar.l(xd6.M0(2131753163, null), false);
                rb0Var.f(19);
                setAvatarColorByMonths(i);
                mb0Var.g(null, rb0Var);
                xpaVar.i(null);
            }
            String format = xd6.D0().n0().format(new Date(boost.expires * 1000));
            long j2 = boost.stars;
            xpa xpaVar2 = this.c;
            if (j2 > 0) {
                xpaVar2.l(xd6.a0(null, null, 2131753229, format), false);
            } else {
                xpaVar2.l(xd6.a0(null, null, 2131753509, format), false);
            }
            if (boost.gift) {
                if (this.f0 == null) {
                    Drawable drawable = getResources().getDrawable(R.drawable.mini_gift);
                    this.f0 = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-3240417, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-3240417);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.f0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(hl.M(4.0f));
                textView.setText(xd6.M0(2131753486, null));
                frameLayout.setBackground(xrb.c0(hl.M(12.0f), hl.M(12.0f), xrb.p1(0.2f, -3240417)));
            }
            if (boost.giveaway) {
                if (this.e0 == null) {
                    Drawable drawable2 = getResources().getDrawable(R.drawable.mini_giveaway);
                    this.e0 = drawable2;
                    drawable2.setColorFilter(new PorterDuffColorFilter(-13397548, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-13397548);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.e0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(hl.M(4.0f));
                textView.setText(xd6.M0(2131753477, null));
                frameLayout.setBackground(xrb.c0(hl.M(12.0f), hl.M(12.0f), xrb.p1(0.2f, -13397548)));
            }
        } else {
            frameLayout.setVisibility(8);
        }
        int i2 = boost.multiplier;
        if (i2 > 0) {
            String valueOf = String.valueOf(i2);
            ny2 ny2Var = this.h0;
            ny2Var.c = valueOf;
            ny2Var.e = ny2Var.b.measureText(valueOf);
            ny2Var.invalidateSelf();
            xpaVar.i(ny2Var);
        } else {
            xpaVar.i(null);
        }
        if (frameLayout.getVisibility() != 0) {
            xpaVar.setPadding(0, xpaVar.getPaddingTop(), 0, xpaVar.getPaddingBottom());
        } else {
            int M = hl.M(22.0f) + ((int) textView.getPaint().measureText(textView.getText().toString()));
            xpaVar.setPadding(xd6.a0 ? M : 0, xpaVar.getPaddingTop(), xd6.a0 ? 0 : M, xpaVar.getPaddingBottom());
        }
    }
}
