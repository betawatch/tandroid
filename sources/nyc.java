// default package

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class nyc extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final FrameLayout e;
    public nw2 f;
    public boolean h;
    public boolean n;
    public ValueAnimator r;

    public nyc(Context context, String str) {
        super(context);
        ActivityManager activityManager;
        addView(new fyc(context, str), j0f.e(-1, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackground(lvb.b0(pl.M(20.0f), -1));
        frameLayout.setCameraDistance(pl.M(8000.0f));
        addView(frameLayout, j0f.d(212, 244.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout.addView(frameLayout2, j0f.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, j0f.d(rt7.t2, 164.0f, 49, 0.0f, 24.0f, 0.0f, 0.0f));
        final byte b = 0;
        k59 c = l59.c("ton://transfer/".concat(str), 768, t64.d, 1.0f, new ColorDrawable(0));
        frameLayout3.addView(new xo4(context, c), j0f.c(-1.0f, -1));
        float f = c == null ? 0.0f : c.k / c.b;
        if (f > 0.0f) {
            if (tla.o() == 0 || rc6.f() || (activityManager = (ActivityManager) context.getSystemService("activity")) == null || activityManager.getDeviceConfigurationInfo().reqGlEsVersion < 196608) {
                ImageView imageView = new ImageView(context);
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                imageView.setImageResource(R.drawable.mini_gram_72);
                int round = Math.round(f * 164.0f);
                frameLayout3.addView(imageView, j0f.e(round, round, 17));
            } else {
                int round2 = Math.round(f * 164.0f * 1.35f);
                frameLayout3.addView(new e1d(context), j0f.e(round2, round2, 17));
            }
        }
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setText(ag6.M0(2131742744, null));
        textView.setTextColor(-15556886);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(pl.M(4.0f));
        textView.setTypeface(pl.p1("fonts/rmedium.ttf"));
        textView.setPadding(pl.M(10.0f), 0, pl.M(12.0f), 0);
        int M = pl.M(18.0f);
        textView.setBackground(lvb.i0(M, M, M, M, -984578, -1903620, -1903620));
        Drawable e = a10.e(context, R.drawable.wallet_copy);
        e.setColorFilter(new PorterDuffColorFilter(-15556886, PorterDuff.Mode.SRC_IN));
        e.setBounds(0, 0, pl.M(14.0f), pl.M(14.0f));
        textView.setCompoundDrawables(e, null, null, null);
        x6f.a(textView);
        frameLayout2.addView(textView, j0f.d(-2, 28.0f, 49, 0.0f, 202.0f, 0.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.e = frameLayout4;
        frameLayout4.setVisibility(4);
        frameLayout4.setRotationY(180.0f);
        frameLayout.addView(frameLayout4, j0f.c(-1.0f, -1));
        TextView textView2 = new TextView(context);
        String replace = str.replace(" ", "");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = 0;
        int i2 = 0;
        while (i < replace.length()) {
            if (i2 > 0) {
                spannableStringBuilder.append(i2 % 3 == 0 ? '\n' : ' ');
            }
            int length = spannableStringBuilder.length();
            int i3 = i + 4;
            spannableStringBuilder.append((CharSequence) replace, i, Math.min(i3, replace.length()));
            if ((i2 & 1) != 0) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(-7434605), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i3;
        }
        textView2.setText(spannableStringBuilder);
        textView2.setTextColor(-16777216);
        textView2.setTextSize(1, 18.0f);
        textView2.setTypeface(pyc.s0(context));
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setMaxLines(4);
        textView2.setLineSpacing(0.0f, 1.0f);
        TextView l = xq8.l(this.e, textView2, j0f.d(-1, 112.0f, 55, 8.0f, 32.0f, 8.0f, 0.0f), context);
        l.setText(ag6.M0(2131742792, null));
        l.setTextColor(-15556886);
        l.setTextSize(1, 14.0f);
        l.setTypeface(pl.p1("fonts/rmedium.ttf"));
        l.setGravity(17);
        l.setCompoundDrawablePadding(pl.M(3.0f));
        Drawable mutate = context.getResources().getDrawable(R.drawable.msg_text_check).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-15556886, PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, pl.M(16.0f), pl.M(16.0f));
        l.setCompoundDrawables(mutate, null, null, null);
        TextView l2 = xq8.l(this.e, l, j0f.d(-2, 28.0f, 49, 0.0f, 149.0f, 0.0f, 0.0f), context);
        this.b = l2;
        l2.setText(ag6.M0(2131742585, null));
        l2.setTextColor(-15556886);
        l2.setTextSize(1, 14.0f);
        l2.setTypeface(pl.p1("fonts/rmedium.ttf"));
        l2.setGravity(17);
        l2.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        int M2 = pl.M(18.0f);
        l2.setBackground(lvb.i0(M2, M2, M2, M2, -984578, -1903620, -1903620));
        x6f.a(l2);
        this.e.addView(l2, j0f.d(-2, 28.0f, 49, 0.0f, 202.0f, 0.0f, 0.0f));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: myc
            public final /* synthetic */ nyc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                nyc nycVar = this.b;
                switch (b2) {
                    case 0:
                        if (!nycVar.h && !nycVar.n) {
                            nw2 nw2Var = nycVar.f;
                            if (nw2Var != null) {
                                nw2Var.run();
                            }
                            nycVar.a(true);
                            break;
                        }
                        break;
                    default:
                        nycVar.a(false);
                        break;
                }
            }
        };
        frameLayout3.setOnClickListener(onClickListener);
        this.a.setOnClickListener(onClickListener);
        final byte b2 = 1;
        l2.setOnClickListener(new View.OnClickListener(this) { // from class: myc
            public final /* synthetic */ nyc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                nyc nycVar = this.b;
                switch (b22) {
                    case 0:
                        if (!nycVar.h && !nycVar.n) {
                            nw2 nw2Var = nycVar.f;
                            if (nw2Var != null) {
                                nw2Var.run();
                            }
                            nycVar.a(true);
                            break;
                        }
                        break;
                    default:
                        nycVar.a(false);
                        break;
                }
            }
        });
    }

    public final void a(boolean z) {
        if (this.h == z || this.n) {
            return;
        }
        this.n = true;
        this.h = z;
        FrameLayout frameLayout = this.c;
        frameLayout.setLayerType(2, null);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(frameLayout.getRotationY(), z ? 180.0f : 0.0f);
        this.r = ofFloat;
        ofFloat.setDuration(420L);
        this.r.setInterpolator(j63.h);
        this.r.addUpdateListener(new wwb(this, (byte) 19));
        this.r.addListener(new qwc(this, (byte) 2));
        this.r.start();
    }
}
