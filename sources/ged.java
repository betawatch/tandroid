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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ged extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final FrameLayout c;
    public final FrameLayout d;
    public final FrameLayout e;
    public pz2 f;
    public boolean h;
    public boolean n;
    public ValueAnimator r;

    public ged(Context context, String str) {
        super(context);
        ActivityManager activityManager;
        addView(new ydd(context, str), mgf.e(-1, -1, 17));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackground(l8c.Z(cn.M(20.0f), -1));
        frameLayout.setCameraDistance(cn.M(8000.0f));
        addView(frameLayout, mgf.d(j38.p3, 244.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout.addView(frameLayout2, mgf.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout2.addView(frameLayout3, mgf.d(j38.t2, 164.0f, 49, 0.0f, 24.0f, 0.0f, 0.0f));
        final byte b = 0;
        kg9 c = lg9.c("ton://transfer/".concat(str), 768, tb4.d, 1.0f, new ColorDrawable(0));
        frameLayout3.addView(new dd(context, c), mgf.c(-1.0f, -1));
        float f = c == null ? 0.0f : c.k / c.b;
        if (f > 0.0f) {
            if (yxa.o() == 0 || ol6.f() || (activityManager = (ActivityManager) context.getSystemService("activity")) == null || activityManager.getDeviceConfigurationInfo().reqGlEsVersion < 196608) {
                ImageView imageView = new ImageView(context);
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                imageView.setImageResource(R.drawable.mini_gram_72);
                int round = Math.round(f * 164.0f);
                frameLayout3.addView(imageView, mgf.e(round, round, 17));
            } else {
                int round2 = Math.round(f * 164.0f * 1.35f);
                frameLayout3.addView(new ygd(context), mgf.e(round2, round2, 17));
            }
        }
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setText(xo6.M0(2131742592, null));
        textView.setTextColor(-15556886);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(cn.M(4.0f));
        textView.setTypeface(cn.r1("fonts/rmedium.ttf"));
        textView.setPadding(cn.M(10.0f), 0, cn.M(12.0f), 0);
        int M = cn.M(18.0f);
        textView.setBackground(l8c.h0(M, M, M, M, -984578, -1903620, -1903620));
        Drawable e = y50.e(context, R.drawable.wallet_copy);
        e.setColorFilter(new PorterDuffColorFilter(-15556886, PorterDuff.Mode.SRC_IN));
        e.setBounds(0, 0, cn.M(14.0f), cn.M(14.0f));
        textView.setCompoundDrawables(e, null, null, null);
        anf.a(textView);
        frameLayout2.addView(textView, mgf.d(-2, 28.0f, 49, 0.0f, 202.0f, 0.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.e = frameLayout4;
        frameLayout4.setVisibility(4);
        frameLayout4.setRotationY(180.0f);
        frameLayout.addView(frameLayout4, mgf.c(-1.0f, -1));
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
        textView2.setTypeface(ied.A0(context));
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setMaxLines(4);
        textView2.setLineSpacing(0.0f, 1.0f);
        TextView m = j19.m(this.e, textView2, mgf.d(-1, 112.0f, 55, 8.0f, 32.0f, 8.0f, 0.0f), context);
        m.setText(xo6.M0(2131742641, null));
        m.setTextColor(-15556886);
        m.setTextSize(1, 14.0f);
        m.setTypeface(cn.r1("fonts/rmedium.ttf"));
        m.setGravity(17);
        m.setCompoundDrawablePadding(cn.M(3.0f));
        Drawable mutate = context.getResources().getDrawable(R.drawable.msg_text_check).mutate();
        mutate.setColorFilter(new PorterDuffColorFilter(-15556886, PorterDuff.Mode.SRC_IN));
        mutate.setBounds(0, 0, cn.M(16.0f), cn.M(16.0f));
        m.setCompoundDrawables(mutate, null, null, null);
        TextView m2 = j19.m(this.e, m, mgf.d(-2, 28.0f, 49, 0.0f, 149.0f, 0.0f, 0.0f), context);
        this.b = m2;
        m2.setText(xo6.M0(2131742432, null));
        m2.setTextColor(-15556886);
        m2.setTextSize(1, 14.0f);
        m2.setTypeface(cn.r1("fonts/rmedium.ttf"));
        m2.setGravity(17);
        m2.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        int M2 = cn.M(18.0f);
        m2.setBackground(l8c.h0(M2, M2, M2, M2, -984578, -1903620, -1903620));
        anf.a(m2);
        this.e.addView(m2, mgf.d(-2, 28.0f, 49, 0.0f, 202.0f, 0.0f, 0.0f));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: fed
            public final /* synthetic */ ged b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                ged gedVar = this.b;
                switch (b2) {
                    case 0:
                        if (!gedVar.h && !gedVar.n) {
                            pz2 pz2Var = gedVar.f;
                            if (pz2Var != null) {
                                pz2Var.run();
                            }
                            gedVar.a(true);
                            break;
                        }
                        break;
                    default:
                        gedVar.a(false);
                        break;
                }
            }
        };
        frameLayout3.setOnClickListener(onClickListener);
        this.a.setOnClickListener(onClickListener);
        final byte b2 = 1;
        m2.setOnClickListener(new View.OnClickListener(this) { // from class: fed
            public final /* synthetic */ ged b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                ged gedVar = this.b;
                switch (b22) {
                    case 0:
                        if (!gedVar.h && !gedVar.n) {
                            pz2 pz2Var = gedVar.f;
                            if (pz2Var != null) {
                                pz2Var.run();
                            }
                            gedVar.a(true);
                            break;
                        }
                        break;
                    default:
                        gedVar.a(false);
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
        this.r.setInterpolator(m93.h);
        this.r.addUpdateListener(new usb(this, (byte) 26));
        this.r.addListener(new q9d(this, (byte) 7));
        this.r.start();
    }
}
