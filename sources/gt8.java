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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class gt8 extends FrameLayout {
    public final int a;
    public int b;
    public final g91 c;
    public final FrameLayout d;
    public final zeb e;
    public boolean f;
    public boolean h;

    public gt8(Activity activity, int i, b83 b83Var) {
        super(activity);
        this.b = 1;
        this.f = false;
        this.h = false;
        this.a = i;
        TLRPC.User f = uic.h(i).f();
        g91 g91Var = new g91(this, getContext());
        this.c = g91Var;
        ad8 ad8Var = new ad8(getContext(), null);
        pc0 pc0Var = ad8Var.a;
        pc0Var.getAvatarDrawable().q(f);
        pc0Var.g(f, pc0Var.getAvatarDrawable());
        String r = ijc.r(f);
        ig0 ig0Var = ad8Var.b;
        ig0Var.l(yx3.m(r, ig0Var.getPaint().getFontMetricsInt(), false, null, 0), false);
        ad8Var.b(fg6.M0(2131745670, null), false);
        g91Var.addView(ad8Var, n0f.d(-1, -2.0f, 55, 0.0f, 17.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageDrawable(getContext().getResources().getDrawable(R.drawable.ic_close_white).mutate());
        imageView.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        g91Var.addView(imageView, n0f.d(40, 40.0f, 53, 12.0f, 15.0f, 12.0f, 0.0f));
        addView(g91Var, n0f.c(-2.0f, -1));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.d = frameLayout;
        zeb zebVar = new zeb(getContext(), b83Var);
        this.e = zebVar;
        zebVar.s0 = true;
        zebVar.setTranslationY(ul.M(8.0f));
        frameLayout.addView(zebVar, n0f.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.msg_share);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        frameLayout.addView(imageView2, n0f.d(28, 28.0f, 85, 0.0f, 0.0f, 12.0f, 16.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        frameLayout2.setBackground(svb.b0(ul.M(22.0f), qo2.o(-16777216, yt7.G1)));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 18.0f);
        textView.setTextColor(1694498815);
        textView.setText(fg6.M0(2131745928, null));
        frameLayout2.addView(textView, n0f.d(-2, -2.0f, 19, 24.0f, 0.0f, 24.0f, 0.0f));
        ImageView imageView3 = new ImageView(activity);
        imageView3.setImageResource(R.drawable.input_attach);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        frameLayout2.addView(imageView3, n0f.d(28, 28.0f, 21, 0.0f, 0.0f, 9.0f, 0.0f));
        frameLayout.addView(frameLayout2, n0f.d(-1, 44.0f, 87, 9.0f, 8.0f, 55.0f, 8.0f));
        addView(frameLayout, n0f.c(-1.0f, -1));
        g91Var.setAlpha(0.0f);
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
        this.e.b0.b(um.cloneSpans(new SpannableString(charSequence)), null, null, false, false);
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
