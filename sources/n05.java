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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class n05 extends agc {
    public final TextView c0;
    public final FrameLayout d0;
    public Drawable e0;
    public Drawable f0;
    public TL_stories.Boost g0;
    public final gz2 h0;

    public n05(Context context) {
        super(context, 0, 0, false);
        this.h0 = new gz2(getContext());
        this.d0 = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        this.c0 = textView;
        textView.setTextColor(etb.v0(etb.G6, this.E));
        this.c0.setTypeface(gl.o());
        this.c0.setTextSize(12.0f);
        this.c0.setGravity(17);
        this.d0.addView(this.c0, vxe.c(22.0f, -2));
        this.d0.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        FrameLayout frameLayout = this.d0;
        boolean z = ue6.a0;
        addView(frameLayout, vxe.d(-2, -2.0f, (z ? 3 : 5) | 48, z ? 9 : 0, 9.0f, z ? 0 : 9, 0.0f));
    }

    private void setAvatarColorByMonths(int i) {
        bc0 bc0Var = this.F;
        if (i == 12) {
            bc0Var.h(-31392, -2796986);
        } else if (i == 6) {
            bc0Var.h(-10703110, -12481584);
        } else {
            bc0Var.h(-6631068, -11945404);
        }
    }

    public TL_stories.Boost getBoost() {
        return this.g0;
    }

    @Override // agc, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.T) {
            canvas.drawLine(ue6.a0 ? 0.0f : gl.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ue6.a0 ? gl.M(70.0f) : 0), getMeasuredHeight() - 1, etb.j0);
        }
    }

    public void setStatus(TL_stories.Boost boost) {
        this.g0 = boost;
        boolean z = boost.gift;
        FrameLayout frameLayout = this.d0;
        TextView textView = this.c0;
        era eraVar = this.b;
        if (z || boost.giveaway) {
            frameLayout.setVisibility(0);
            int i = ((boost.expires - boost.date) / 30) / 86400;
            long j = boost.stars;
            wb0 wb0Var = this.a;
            bc0 bc0Var = this.F;
            if (j > 0) {
                eraVar.l(ue6.G((int) j, "BoostingBoostStars", new Object[0]), false);
                bc0Var.f(26);
                wb0Var.g(null, bc0Var);
                eraVar.i(null);
            } else if (boost.unclaimed) {
                eraVar.l(ue6.M0(2131753162, null), false);
                bc0Var.f(18);
                setAvatarColorByMonths(i);
                wb0Var.g(null, bc0Var);
                eraVar.i(null);
            } else if (boost.user_id == -1) {
                eraVar.l(ue6.M0(2131753163, null), false);
                bc0Var.f(19);
                setAvatarColorByMonths(i);
                wb0Var.g(null, bc0Var);
                eraVar.i(null);
            }
            String format = ue6.D0().n0().format(new Date(boost.expires * 1000));
            long j2 = boost.stars;
            era eraVar2 = this.c;
            if (j2 > 0) {
                eraVar2.l(ue6.a0(null, null, 2131753229, format), false);
            } else {
                eraVar2.l(ue6.a0(null, null, 2131753509, format), false);
            }
            if (boost.gift) {
                if (this.f0 == null) {
                    Drawable drawable = getResources().getDrawable(R.drawable.mini_gift);
                    this.f0 = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-3240417, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-3240417);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.f0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(gl.M(4.0f));
                textView.setText(ue6.M0(2131753486, null));
                frameLayout.setBackground(etb.c0(gl.M(12.0f), gl.M(12.0f), etb.p1(0.2f, -3240417)));
            }
            if (boost.giveaway) {
                if (this.e0 == null) {
                    Drawable drawable2 = getResources().getDrawable(R.drawable.mini_giveaway);
                    this.e0 = drawable2;
                    drawable2.setColorFilter(new PorterDuffColorFilter(-13397548, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-13397548);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.e0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(gl.M(4.0f));
                textView.setText(ue6.M0(2131753477, null));
                frameLayout.setBackground(etb.c0(gl.M(12.0f), gl.M(12.0f), etb.p1(0.2f, -13397548)));
            }
        } else {
            frameLayout.setVisibility(8);
        }
        int i2 = boost.multiplier;
        if (i2 > 0) {
            String valueOf = String.valueOf(i2);
            gz2 gz2Var = this.h0;
            gz2Var.c = valueOf;
            gz2Var.e = gz2Var.b.measureText(valueOf);
            gz2Var.invalidateSelf();
            eraVar.i(gz2Var);
        } else {
            eraVar.i(null);
        }
        if (frameLayout.getVisibility() != 0) {
            eraVar.setPadding(0, eraVar.getPaddingTop(), 0, eraVar.getPaddingBottom());
        } else {
            int M = gl.M(22.0f) + ((int) textView.getPaint().measureText(textView.getText().toString()));
            eraVar.setPadding(ue6.a0 ? M : 0, eraVar.getPaddingTop(), ue6.a0 ? 0 : M, eraVar.getPaddingBottom());
        }
    }
}
