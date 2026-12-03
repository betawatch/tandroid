// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jr0 extends FrameLayout {
    public final kva a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final /* synthetic */ lr0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr0(lr0 lr0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = lr0Var;
        this.c = keyboardButton;
        kva kvaVar = new kva(context);
        this.a = kvaVar;
        kvaVar.r = false;
        kvaVar.setTextSize(1, 14.0f);
        kvaVar.setTypeface(ol.o());
        ds7.i(kvaVar);
        addView(kvaVar, sye.e(-2, -2, 17));
        ds7.i(kvaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new om(keyboardButton.style.icon, kvaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(sx3.m(keyboardButton.text, kvaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        uub.s(imageView, wtb.Pf, lr0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (zmb.b(keyboardButton)) {
            imageView.setImageResource(R.drawable.bot_webview);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, sye.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        kvaVar.setText(spannableStringBuilder);
    }

    public final void a() {
        int i;
        int i2;
        int p1;
        int k;
        int M = ol.M(21.0f);
        int M2 = ol.M(11.0f);
        int i3 = wtb.Qf;
        rtb rtbVar = this.n.a;
        int v0 = wtb.v0(i3, rtbVar);
        int v02 = wtb.v0(wtb.Rf, rtbVar);
        int v03 = wtb.v0(wtb.Pf, rtbVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                p1 = wtb.p1(0.8f, wtb.v0(wtb.Ul, rtbVar));
                k = lo2.k(wtb.v0(wtb.i6, rtbVar), p1);
            } else if (keyboardButtonStyle.bg_danger) {
                p1 = wtb.p1(0.8f, wtb.v0(wtb.Vl, rtbVar));
                k = lo2.k(wtb.v0(wtb.i6, rtbVar), p1);
            } else if (keyboardButtonStyle.bg_success) {
                p1 = wtb.p1(0.8f, wtb.v0(wtb.Wl, rtbVar));
                k = lo2.k(wtb.v0(wtb.i6, rtbVar), p1);
            }
            i = p1;
            i2 = k;
            v03 = -1;
            this.b.setColorFilter(v03);
            this.a.setTextColor(v03);
            boolean z = this.d;
            int i4 = (z || !this.e) ? M2 : M;
            boolean z2 = this.f;
            setBackground(wtb.i0(i4, (z2 || !this.e) ? M2 : M, (z2 || !this.h) ? M2 : M, (z || !this.h) ? M2 : M, i, i2, i2));
        }
        i = v0;
        i2 = v02;
        this.b.setColorFilter(v03);
        this.a.setTextColor(v03);
        boolean z3 = this.d;
        if (z3) {
        }
        boolean z22 = this.f;
        setBackground(wtb.i0(i4, (z22 || !this.e) ? M2 : M, (z22 || !this.h) ? M2 : M, (z3 || !this.h) ? M2 : M, i, i2, i2));
    }
}
