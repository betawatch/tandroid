// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.SpannableString;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class o29 extends FrameLayout {
    public final int a;
    public int b;
    public final db1 c;
    public final FrameLayout d;
    public final ypb e;
    public boolean f;
    public boolean h;

    public o29(Activity activity, int i, ab3 ab3Var) {
        super(activity);
        this.b = 1;
        this.f = false;
        this.h = false;
        this.a = i;
        TLRPC.User f = yuc.h(i).f();
        db1 db1Var = new db1(this, getContext());
        this.c = db1Var;
        gm8 gm8Var = new gm8(getContext(), null);
        ge0 ge0Var = gm8Var.a;
        ge0Var.getAvatarDrawable().q(f);
        ge0Var.g(f, ge0Var.getAvatarDrawable());
        String r = lvc.r(f);
        ai0 ai0Var = gm8Var.b;
        ai0Var.l(s24.m(r, ai0Var.getPaint().getFontMetricsInt(), false, null, 0), false);
        gm8Var.b(uo6.M0(2131745559, null), false);
        db1Var.addView(gm8Var, eff.d(-1, -2.0f, 55, 0.0f, 17.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageDrawable(getContext().getResources().getDrawable(R.drawable.ic_close_white).mutate());
        imageView.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        db1Var.addView(imageView, eff.d(40, 40.0f, 53, 12.0f, 15.0f, 12.0f, 0.0f));
        addView(db1Var, eff.c(-2.0f, -1));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.d = frameLayout;
        ypb ypbVar = new ypb(getContext(), ab3Var);
        this.e = ypbVar;
        ypbVar.v0 = true;
        ypbVar.setTranslationY(cn.M(8.0f));
        frameLayout.addView(ypbVar, eff.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.msg_share);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        frameLayout.addView(imageView2, eff.d(28, 28.0f, 85, 0.0f, 0.0f, 12.0f, 16.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        frameLayout2.setBackground(d7c.Z(cn.M(22.0f), mr2.p(-16777216, v28.G1)));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 18.0f);
        textView.setTextColor(1694498815);
        textView.setText(uo6.M0(2131745817, null));
        frameLayout2.addView(textView, eff.d(-2, -2.0f, 19, 24.0f, 0.0f, 24.0f, 0.0f));
        ImageView imageView3 = new ImageView(activity);
        imageView3.setImageResource(R.drawable.input_attach);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        frameLayout2.addView(imageView3, eff.d(28, 28.0f, 21, 0.0f, 0.0f, 9.0f, 0.0f));
        frameLayout.addView(frameLayout2, eff.d(-1, 44.0f, 87, 9.0f, 8.0f, 55.0f, 8.0f));
        addView(frameLayout, eff.c(-1.0f, -1));
        db1Var.setAlpha(0.0f);
        frameLayout.setAlpha(0.0f);
        setImportantForAccessibility(4);
    }

    public final void a(boolean z, boolean z2, FrameLayout frameLayout) {
        View view;
        if (z) {
            if (this.f == z2) {
                return;
            }
            this.f = z2;
            view = this.c;
        } else {
            if (this.h == z2) {
                return;
            }
            this.h = z2;
            view = this.d;
        }
        view.clearAnimation();
        view.animate().alpha(z2 ? z ? 0.5f : 0.2f : 0.0f).start();
        if (frameLayout != null) {
            frameLayout.clearAnimation();
            frameLayout.animate().alpha(z2 ? 0.0f : 1.0f).start();
        }
    }

    public final void b(CharSequence charSequence) {
        this.e.e0.b(co.cloneSpans(new SpannableString(charSequence)), null, null, false, false);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}
