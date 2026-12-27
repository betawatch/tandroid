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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class k29 extends FrameLayout {
    public final int a;
    public int b;
    public final ya1 c;
    public final FrameLayout d;
    public final rpb e;
    public boolean f;
    public boolean h;

    public k29(Activity activity, int i, ta3 ta3Var) {
        super(activity);
        this.b = 1;
        this.f = false;
        this.h = false;
        this.a = i;
        TLRPC.User f = aee.h(i).f();
        ya1 ya1Var = new ya1(this, getContext());
        this.c = ya1Var;
        cm8 cm8Var = new cm8(getContext(), null);
        ee0 ee0Var = cm8Var.a;
        ee0Var.getAvatarDrawable().q(f);
        ee0Var.g(f, ee0Var.getAvatarDrawable());
        String r = nee.r(f);
        xh0 xh0Var = cm8Var.b;
        xh0Var.l(o24.m(r, xh0Var.getPaint().getFontMetricsInt(), false, null, 0), false);
        cm8Var.b(oo6.M0(2131745559, null), false);
        ya1Var.addView(cm8Var, hyg.d(-1, -2.0f, 55, 0.0f, 17.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageDrawable(getContext().getResources().getDrawable(R.drawable.ic_close_white).mutate());
        imageView.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        ya1Var.addView(imageView, hyg.d(40, 40.0f, 53, 12.0f, 15.0f, 12.0f, 0.0f));
        addView(ya1Var, hyg.c(-2.0f, -1));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.d = frameLayout;
        rpb rpbVar = new rpb(getContext(), ta3Var);
        this.e = rpbVar;
        rpbVar.v0 = true;
        rpbVar.setTranslationY(an.M(8.0f));
        frameLayout.addView(rpbVar, hyg.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 64.0f));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.msg_share);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView2.setColorFilter(new PorterDuffColorFilter(-1, mode));
        frameLayout.addView(imageView2, hyg.d(28, 28.0f, 85, 0.0f, 0.0f, 12.0f, 16.0f));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        frameLayout2.setBackground(fqd.Z(an.M(22.0f), fr2.p(-16777216, q28.G1)));
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 18.0f);
        textView.setTextColor(1694498815);
        textView.setText(oo6.M0(2131745817, null));
        frameLayout2.addView(textView, hyg.d(-2, -2.0f, 19, 24.0f, 0.0f, 24.0f, 0.0f));
        ImageView imageView3 = new ImageView(activity);
        imageView3.setImageResource(R.drawable.input_attach);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        frameLayout2.addView(imageView3, hyg.d(28, 28.0f, 21, 0.0f, 0.0f, 9.0f, 0.0f));
        frameLayout.addView(frameLayout2, hyg.d(-1, 44.0f, 87, 9.0f, 8.0f, 55.0f, 8.0f));
        addView(frameLayout, hyg.c(-1.0f, -1));
        ya1Var.setAlpha(0.0f);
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
        this.e.e0.b(ao.cloneSpans(new SpannableString(charSequence)), null, null, false, false);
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
