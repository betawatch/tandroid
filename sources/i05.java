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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i05 extends vhf {
    public final TextView f0;
    public final FrameLayout g0;
    public Drawable h0;
    public Drawable i0;
    public yfb j0;
    public final kx2 k0;

    public i05(Context context) {
        super(context, 0, 0, false);
        this.k0 = new kx2(getContext());
        this.g0 = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        this.f0 = textView;
        textView.setTextColor(eve.u0(eve.A6, this.H));
        this.f0.setTypeface(pm.o());
        this.f0.setTextSize(12.0f);
        this.f0.setGravity(17);
        this.g0.addView(this.f0, f2i.c(22.0f, -2));
        this.g0.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        FrameLayout frameLayout = this.g0;
        boolean z = md6.a0;
        addView(frameLayout, f2i.d(-2, -2.0f, (z ? 3 : 5) | 48, z ? 9 : 0, 9.0f, z ? 0 : 9, 0.0f));
    }

    private void setAvatarColorByMonths(int i) {
        md0 md0Var = this.I;
        if (i == 12) {
            md0Var.h(-31392, -2796986);
        } else if (i == 6) {
            md0Var.h(-10703110, -12481584);
        } else {
            md0Var.h(-6631068, -11945404);
        }
    }

    public yfb getBoost() {
        return this.j0;
    }

    @Override // vhf, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.W) {
            canvas.drawLine(md6.a0 ? 0.0f : pm.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (md6.a0 ? pm.M(70.0f) : 0), getMeasuredHeight() - 1, eve.h0);
        }
    }

    public void setStatus(yfb yfbVar) {
        this.j0 = yfbVar;
        boolean z = yfbVar.gift;
        FrameLayout frameLayout = this.g0;
        TextView textView = this.f0;
        nka nkaVar = this.b;
        if (z || yfbVar.giveaway) {
            frameLayout.setVisibility(0);
            int i = ((yfbVar.expires - yfbVar.date) / 30) / 86400;
            long j = yfbVar.stars;
            id0 id0Var = this.a;
            md0 md0Var = this.I;
            if (j > 0) {
                nkaVar.l(md6.G((int) j, "BoostingBoostStars", new Object[0]), false);
                md0Var.f(26);
                id0Var.h(null, md0Var);
                nkaVar.i(null);
            } else if (yfbVar.unclaimed) {
                nkaVar.l(md6.M0(2131753132, null), false);
                md0Var.f(18);
                setAvatarColorByMonths(i);
                id0Var.h(null, md0Var);
                nkaVar.i(null);
            } else if (yfbVar.user_id == -1) {
                nkaVar.l(md6.M0(2131753133, null), false);
                md0Var.f(19);
                setAvatarColorByMonths(i);
                id0Var.h(null, md0Var);
                nkaVar.i(null);
            }
            String format = md6.D0().n0().format(new Date(yfbVar.expires * 1000));
            long j2 = yfbVar.stars;
            nka nkaVar2 = this.c;
            if (j2 > 0) {
                nkaVar2.l(md6.a0(null, null, 2131753199, format), false);
            } else {
                nkaVar2.l(md6.a0(null, null, 2131753479, format), false);
            }
            if (yfbVar.gift) {
                if (this.i0 == null) {
                    Drawable drawable = getResources().getDrawable(R.drawable.mini_gift);
                    this.i0 = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-3240417, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-3240417);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.i0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(pm.M(4.0f));
                textView.setText(md6.M0(2131753456, null));
                frameLayout.setBackground(eve.a0(pm.M(12.0f), pm.M(12.0f), eve.q1(0.2f, -3240417)));
            }
            if (yfbVar.giveaway) {
                if (this.h0 == null) {
                    Drawable drawable2 = getResources().getDrawable(R.drawable.mini_giveaway);
                    this.h0 = drawable2;
                    drawable2.setColorFilter(new PorterDuffColorFilter(-13397548, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-13397548);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.h0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(pm.M(4.0f));
                textView.setText(md6.M0(2131753447, null));
                frameLayout.setBackground(eve.a0(pm.M(12.0f), pm.M(12.0f), eve.q1(0.2f, -13397548)));
            }
        } else {
            frameLayout.setVisibility(8);
        }
        int i2 = yfbVar.multiplier;
        if (i2 > 0) {
            String valueOf = String.valueOf(i2);
            kx2 kx2Var = this.k0;
            kx2Var.c = valueOf;
            kx2Var.e = kx2Var.b.measureText(valueOf);
            kx2Var.invalidateSelf();
            nkaVar.i(kx2Var);
        } else {
            nkaVar.i(null);
        }
        if (frameLayout.getVisibility() != 0) {
            nkaVar.setPadding(0, nkaVar.getPaddingTop(), 0, nkaVar.getPaddingBottom());
        } else {
            int M = pm.M(22.0f) + ((int) qm8.e(textView, textView.getPaint()));
            nkaVar.setPadding(md6.a0 ? M : 0, nkaVar.getPaddingTop(), md6.a0 ? 0 : M, nkaVar.getPaddingBottom());
        }
    }
}
