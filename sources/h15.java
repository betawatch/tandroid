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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class h15 extends ugc {
    public final TextView c0;
    public final FrameLayout d0;
    public Drawable e0;
    public Drawable f0;
    public TL_stories.Boost g0;
    public final zz2 h0;

    public h15(Context context) {
        super(context, 0, 0, false);
        this.h0 = new zz2(getContext());
        this.d0 = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        this.c0 = textView;
        textView.setTextColor(wtb.v0(wtb.G6, this.E));
        this.c0.setTypeface(ol.o());
        this.c0.setTextSize(12.0f);
        this.c0.setGravity(17);
        this.d0.addView(this.c0, sye.c(22.0f, -2));
        this.d0.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        FrameLayout frameLayout = this.d0;
        boolean z = of6.a0;
        addView(frameLayout, sye.d(-2, -2.0f, (z ? 3 : 5) | 48, z ? 9 : 0, 9.0f, z ? 0 : 9, 0.0f));
    }

    private void setAvatarColorByMonths(int i) {
        oc0 oc0Var = this.F;
        if (i == 12) {
            oc0Var.h(-31392, -2796986);
        } else if (i == 6) {
            oc0Var.h(-10703110, -12481584);
        } else {
            oc0Var.h(-6631068, -11945404);
        }
    }

    public TL_stories.Boost getBoost() {
        return this.g0;
    }

    @Override // ugc, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(of6.a0 ? 0.0f : ol.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (of6.a0 ? ol.M(70.0f) : 0), getMeasuredHeight() - 1, wtb.j0);
        }
    }

    public void setStatus(TL_stories.Boost boost) {
        this.g0 = boost;
        boolean z = boost.gift;
        FrameLayout frameLayout = this.d0;
        TextView textView = this.c0;
        tra traVar = this.b;
        if (z || boost.giveaway) {
            frameLayout.setVisibility(0);
            int i = ((boost.expires - boost.date) / 30) / 86400;
            long j = boost.stars;
            jc0 jc0Var = this.a;
            oc0 oc0Var = this.F;
            if (j > 0) {
                traVar.l(of6.G((int) j, "BoostingBoostStars", new Object[0]), false);
                oc0Var.f(26);
                jc0Var.g(null, oc0Var);
                traVar.i(null);
            } else if (boost.unclaimed) {
                traVar.l(of6.M0(2131753162, null), false);
                oc0Var.f(18);
                setAvatarColorByMonths(i);
                jc0Var.g(null, oc0Var);
                traVar.i(null);
            } else if (boost.user_id == -1) {
                traVar.l(of6.M0(2131753163, null), false);
                oc0Var.f(19);
                setAvatarColorByMonths(i);
                jc0Var.g(null, oc0Var);
                traVar.i(null);
            }
            String format = of6.D0().n0().format(new Date(boost.expires * 1000));
            long j2 = boost.stars;
            tra traVar2 = this.c;
            if (j2 > 0) {
                traVar2.l(of6.a0(null, null, 2131753229, format), false);
            } else {
                traVar2.l(of6.a0(null, null, 2131753509, format), false);
            }
            if (boost.gift) {
                if (this.f0 == null) {
                    Drawable drawable = getResources().getDrawable(R.drawable.mini_gift);
                    this.f0 = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-3240417, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-3240417);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.f0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(ol.M(4.0f));
                textView.setText(of6.M0(2131753486, null));
                frameLayout.setBackground(wtb.c0(ol.M(12.0f), ol.M(12.0f), wtb.p1(0.2f, -3240417)));
            }
            if (boost.giveaway) {
                if (this.e0 == null) {
                    Drawable drawable2 = getResources().getDrawable(R.drawable.mini_giveaway);
                    this.e0 = drawable2;
                    drawable2.setColorFilter(new PorterDuffColorFilter(-13397548, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-13397548);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.e0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(ol.M(4.0f));
                textView.setText(of6.M0(2131753477, null));
                frameLayout.setBackground(wtb.c0(ol.M(12.0f), ol.M(12.0f), wtb.p1(0.2f, -13397548)));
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
            traVar.i(zz2Var);
        } else {
            traVar.i(null);
        }
        if (frameLayout.getVisibility() != 0) {
            traVar.setPadding(0, traVar.getPaddingTop(), 0, traVar.getPaddingBottom());
        } else {
            int M = ol.M(22.0f) + ((int) textView.getPaint().measureText(textView.getText().toString()));
            traVar.setPadding(of6.a0 ? M : 0, traVar.getPaddingTop(), of6.a0 ? 0 : M, traVar.getPaddingBottom());
        }
    }
}
