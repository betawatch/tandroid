// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pr0 extends FrameLayout {
    public final hxa a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final /* synthetic */ rr0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pr0(rr0 rr0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = rr0Var;
        this.c = keyboardButton;
        hxa hxaVar = new hxa(context);
        this.a = hxaVar;
        hxaVar.r = false;
        hxaVar.setTextSize(1, 14.0f);
        hxaVar.setTypeface(ul.o());
        yt7.i(hxaVar);
        addView(hxaVar, n0f.e(-2, -2, 17));
        yt7.i(hxaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new um(keyboardButton.style.icon, hxaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(yx3.m(keyboardButton.text, hxaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        qwb.s(imageView, svb.Pf, rr0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (vob.b(keyboardButton)) {
            imageView.setImageResource(R.drawable.bot_webview);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, n0f.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        hxaVar.setText(spannableStringBuilder);
    }

    public final void a() {
        int i;
        int i2;
        int r1;
        int k;
        int M = ul.M(21.0f);
        int M2 = ul.M(11.0f);
        int i3 = svb.Qf;
        nvb nvbVar = this.n.a;
        int w0 = svb.w0(i3, nvbVar);
        int w02 = svb.w0(svb.Rf, nvbVar);
        int w03 = svb.w0(svb.Pf, nvbVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                r1 = svb.r1(0.8f, svb.w0(svb.Sl, nvbVar));
                k = qo2.k(svb.w0(svb.i6, nvbVar), r1);
            } else if (keyboardButtonStyle.bg_danger) {
                r1 = svb.r1(0.8f, svb.w0(svb.Tl, nvbVar));
                k = qo2.k(svb.w0(svb.i6, nvbVar), r1);
            } else if (keyboardButtonStyle.bg_success) {
                r1 = svb.r1(0.8f, svb.w0(svb.Ul, nvbVar));
                k = qo2.k(svb.w0(svb.i6, nvbVar), r1);
            }
            i = r1;
            i2 = k;
            w03 = -1;
            this.b.setColorFilter(w03);
            this.a.setTextColor(w03);
            boolean z = this.d;
            int i4 = (z || !this.e) ? M2 : M;
            boolean z2 = this.f;
            setBackground(svb.i0(i4, (z2 || !this.e) ? M2 : M, (z2 || !this.h) ? M2 : M, (z || !this.h) ? M2 : M, i, i2, i2));
        }
        i = w0;
        i2 = w02;
        this.b.setColorFilter(w03);
        this.a.setTextColor(w03);
        boolean z3 = this.d;
        if (z3) {
        }
        boolean z22 = this.f;
        setBackground(svb.i0(i4, (z22 || !this.e) ? M2 : M, (z22 || !this.h) ? M2 : M, (z3 || !this.h) ? M2 : M, i, i2, i2));
    }
}
