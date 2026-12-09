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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class mzc extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final FrameLayout e;
    public xw2 f;
    public boolean h;
    public boolean n;
    public ValueAnimator r;

    public mzc(Context context, String str) {
        super(context);
        ActivityManager activityManager;
        addView(new ezc(context, str), k1f.e(-1, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackground(nwb.b0(bm.M(20.0f), -1));
        frameLayout.setCameraDistance(bm.M(8000.0f));
        addView(frameLayout, k1f.d(212, 244.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout.addView(frameLayout2, k1f.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, k1f.d(dv7.t2, 164.0f, 49, 0.0f, 24.0f, 0.0f, 0.0f));
        final byte b = 0;
        a79 c = b79.c("ton://transfer/".concat(str), 768, b74.d, 1.0f, new ColorDrawable(0));
        frameLayout3.addView(new ep4(context, c), k1f.c(-1.0f, -1));
        float f = c == null ? 0.0f : c.k / c.b;
        if (f > 0.0f) {
            if (bna.o() == 0 || be6.f() || (activityManager = (ActivityManager) context.getSystemService("activity")) == null || activityManager.getDeviceConfigurationInfo().reqGlEsVersion < 196608) {
                ImageView imageView = new ImageView(context);
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                imageView.setImageResource(R.drawable.mini_gram_72);
                int round = Math.round(f * 164.0f);
                frameLayout3.addView(imageView, k1f.e(round, round, 17));
            } else {
                int round2 = Math.round(f * 164.0f * 1.35f);
                frameLayout3.addView(new f2d(context), k1f.e(round2, round2, 17));
            }
        }
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setText(kh6.M0(2131742736, null));
        textView.setTextColor(-15556886);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(bm.M(4.0f));
        textView.setTypeface(bm.q1("fonts/rmedium.ttf"));
        textView.setPadding(bm.M(10.0f), 0, bm.M(12.0f), 0);
        int M = bm.M(18.0f);
        textView.setBackground(nwb.i0(M, M, M, M, -984578, -1903620, -1903620));
        Drawable e = k10.e(context, R.drawable.wallet_copy);
        e.setColorFilter(new PorterDuffColorFilter(-15556886, PorterDuff.Mode.SRC_IN));
        e.setBounds(0, 0, bm.M(14.0f), bm.M(14.0f));
        textView.setCompoundDrawables(e, null, null, null);
        w7f.a(textView);
        frameLayout2.addView(textView, k1f.d(-2, 28.0f, 49, 0.0f, 202.0f, 0.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.e = frameLayout4;
        frameLayout4.setVisibility(4);
        frameLayout4.setRotationY(180.0f);
        frameLayout.addView(frameLayout4, k1f.c(-1.0f, -1));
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
        textView2.setTypeface(ozc.s0(context));
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setMaxLines(4);
        textView2.setLineSpacing(0.0f, 1.0f);
        TextView l = js8.l(this.e, textView2, k1f.d(-1, 112.0f, 55, 8.0f, 32.0f, 8.0f, 0.0f), context);
        l.setText(kh6.M0(2131742784, null));
        l.setTextColor(-15556886);
        l.setTextSize(1, 14.0f);
        l.setTypeface(bm.q1("fonts/rmedium.ttf"));
        l.setGravity(17);
        l.setCompoundDrawablePadding(bm.M(3.0f));
        Drawable mutate = context.getResources().getDrawable(R.drawable.msg_text_check).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-15556886, PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, bm.M(16.0f), bm.M(16.0f));
        l.setCompoundDrawables(mutate, null, null, null);
        TextView l2 = js8.l(this.e, l, k1f.d(-2, 28.0f, 49, 0.0f, 149.0f, 0.0f, 0.0f), context);
        this.b = l2;
        l2.setText(kh6.M0(2131742577, null));
        l2.setTextColor(-15556886);
        l2.setTextSize(1, 14.0f);
        l2.setTypeface(bm.q1("fonts/rmedium.ttf"));
        l2.setGravity(17);
        l2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        int M2 = bm.M(18.0f);
        l2.setBackground(nwb.i0(M2, M2, M2, M2, -984578, -1903620, -1903620));
        w7f.a(l2);
        this.e.addView(l2, k1f.d(-2, 28.0f, 49, 0.0f, 202.0f, 0.0f, 0.0f));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: lzc
            public final /* synthetic */ mzc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                mzc mzcVar = this.b;
                switch (b2) {
                    case 0:
                        if (!mzcVar.h && !mzcVar.n) {
                            xw2 xw2Var = mzcVar.f;
                            if (xw2Var != null) {
                                xw2Var.run();
                            }
                            mzcVar.a(true);
                            break;
                        }
                        break;
                    default:
                        mzcVar.a(false);
                        break;
                }
            }
        };
        frameLayout3.setOnClickListener(onClickListener);
        this.a.setOnClickListener(onClickListener);
        final byte b2 = 1;
        l2.setOnClickListener(new View.OnClickListener(this) { // from class: lzc
            public final /* synthetic */ mzc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                mzc mzcVar = this.b;
                switch (b22) {
                    case 0:
                        if (!mzcVar.h && !mzcVar.n) {
                            xw2 xw2Var = mzcVar.f;
                            if (xw2Var != null) {
                                xw2Var.run();
                            }
                            mzcVar.a(true);
                            break;
                        }
                        break;
                    default:
                        mzcVar.a(false);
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
        this.r.setInterpolator(t63.h);
        this.r.addUpdateListener(new whb(this, (byte) 23));
        this.r.addListener(new mvc(this, (byte) 4));
        this.r.start();
    }
}
