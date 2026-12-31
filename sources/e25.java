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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class e25 extends whf {
    public final TextView f0;
    public final FrameLayout g0;
    public Drawable h0;
    public Drawable i0;
    public glb j0;
    public final ky2 k0;

    public e25(Context context) {
        super(context, 0, 0, false);
        this.k0 = new ky2(getContext());
        this.g0 = new FrameLayout(getContext());
        TextView textView = new TextView(getContext());
        this.f0 = textView;
        textView.setTextColor(ave.u0(ave.A6, this.H));
        this.f0.setTypeface(pm.o());
        this.f0.setTextSize(12.0f);
        this.f0.setGravity(17);
        this.g0.addView(this.f0, g2i.c(22.0f, -2));
        this.g0.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        FrameLayout frameLayout = this.g0;
        boolean z = rf6.a0;
        addView(frameLayout, g2i.d(-2, -2.0f, (z ? 3 : 5) | 48, z ? 9 : 0, 9.0f, z ? 0 : 9, 0.0f));
    }

    private void setAvatarColorByMonths(int i) {
        nd0 nd0Var = this.I;
        if (i == 12) {
            nd0Var.h(-31392, -2796986);
        } else if (i == 6) {
            nd0Var.h(-10703110, -12481584);
        } else {
            nd0Var.h(-6631068, -11945404);
        }
    }

    public glb getBoost() {
        return this.j0;
    }

    @Override // whf, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.W) {
            canvas.drawLine(rf6.a0 ? 0.0f : pm.M(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(70.0f) : 0), getMeasuredHeight() - 1, ave.h0);
        }
    }

    public void setStatus(glb glbVar) {
        this.j0 = glbVar;
        boolean z = glbVar.gift;
        FrameLayout frameLayout = this.g0;
        TextView textView = this.f0;
        kpa kpaVar = this.b;
        if (z || glbVar.giveaway) {
            frameLayout.setVisibility(0);
            int i = ((glbVar.expires - glbVar.date) / 30) / 86400;
            long j = glbVar.stars;
            jd0 jd0Var = this.a;
            nd0 nd0Var = this.I;
            if (j > 0) {
                kpaVar.l(rf6.G((int) j, "BoostingBoostStars", new Object[0]), false);
                nd0Var.f(26);
                jd0Var.g(null, nd0Var);
                kpaVar.i(null);
            } else if (glbVar.unclaimed) {
                kpaVar.l(rf6.M0(2131753132, null), false);
                nd0Var.f(18);
                setAvatarColorByMonths(i);
                jd0Var.g(null, nd0Var);
                kpaVar.i(null);
            } else if (glbVar.user_id == -1) {
                kpaVar.l(rf6.M0(2131753133, null), false);
                nd0Var.f(19);
                setAvatarColorByMonths(i);
                jd0Var.g(null, nd0Var);
                kpaVar.i(null);
            }
            String format = rf6.D0().n0().format(new Date(glbVar.expires * 1000));
            long j2 = glbVar.stars;
            kpa kpaVar2 = this.c;
            if (j2 > 0) {
                kpaVar2.l(rf6.a0(null, null, 2131753199, format), false);
            } else {
                kpaVar2.l(rf6.a0(null, null, 2131753479, format), false);
            }
            if (glbVar.gift) {
                if (this.i0 == null) {
                    Drawable drawable = getResources().getDrawable(R.drawable.mini_gift);
                    this.i0 = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-3240417, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-3240417);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.i0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(pm.M(4.0f));
                textView.setText(rf6.M0(2131753456, null));
                frameLayout.setBackground(ave.a0(pm.M(12.0f), pm.M(12.0f), ave.q1(0.2f, -3240417)));
            }
            if (glbVar.giveaway) {
                if (this.h0 == null) {
                    Drawable drawable2 = getResources().getDrawable(R.drawable.mini_giveaway);
                    this.h0 = drawable2;
                    drawable2.setColorFilter(new PorterDuffColorFilter(-13397548, PorterDuff.Mode.MULTIPLY));
                }
                textView.setTextColor(-13397548);
                textView.setCompoundDrawablesWithIntrinsicBounds(this.h0, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setCompoundDrawablePadding(pm.M(4.0f));
                textView.setText(rf6.M0(2131753447, null));
                frameLayout.setBackground(ave.a0(pm.M(12.0f), pm.M(12.0f), ave.q1(0.2f, -13397548)));
            }
        } else {
            frameLayout.setVisibility(8);
        }
        int i2 = glbVar.multiplier;
        if (i2 > 0) {
            String valueOf = String.valueOf(i2);
            ky2 ky2Var = this.k0;
            ky2Var.c = valueOf;
            ky2Var.e = ky2Var.b.measureText(valueOf);
            ky2Var.invalidateSelf();
            kpaVar.i(ky2Var);
        } else {
            kpaVar.i(null);
        }
        if (frameLayout.getVisibility() != 0) {
            kpaVar.setPadding(0, kpaVar.getPaddingTop(), 0, kpaVar.getPaddingBottom());
        } else {
            int M = pm.M(22.0f) + ((int) qp8.e(textView, textView.getPaint()));
            kpaVar.setPadding(rf6.a0 ? M : 0, kpaVar.getPaddingTop(), rf6.a0 ? 0 : M, kpaVar.getPaddingBottom());
        }
    }
}
