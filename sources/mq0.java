// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mq0 extends FrameLayout {
    public final nta a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final /* synthetic */ oq0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mq0(oq0 oq0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = oq0Var;
        this.c = keyboardButton;
        nta ntaVar = new nta(context);
        this.a = ntaVar;
        ntaVar.r = false;
        ntaVar.setTextSize(1, 14.0f);
        ntaVar.setTypeface(hl.o());
        lq7.i(ntaVar);
        addView(ntaVar, rwe.e(-2, -2, 17));
        lq7.i(ntaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new hm(keyboardButton.style.icon, ntaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(bw3.m(keyboardButton.text, ntaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        vsb.s(imageView, xrb.Pf, oq0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (blb.b(keyboardButton)) {
            imageView.setImageResource(R.drawable.bot_webview);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, rwe.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        ntaVar.setText(spannableStringBuilder);
    }

    public final void a() {
        int i;
        int i2;
        int p1;
        int k;
        int M = hl.M(21.0f);
        int M2 = hl.M(11.0f);
        int i3 = xrb.Qf;
        trb trbVar = this.n.a;
        int v0 = xrb.v0(i3, trbVar);
        int v02 = xrb.v0(xrb.Rf, trbVar);
        int v03 = xrb.v0(xrb.Pf, trbVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                p1 = xrb.p1(0.8f, xrb.v0(xrb.Ul, trbVar));
                k = fn2.k(xrb.v0(xrb.i6, trbVar), p1);
            } else if (keyboardButtonStyle.bg_danger) {
                p1 = xrb.p1(0.8f, xrb.v0(xrb.Vl, trbVar));
                k = fn2.k(xrb.v0(xrb.i6, trbVar), p1);
            } else if (keyboardButtonStyle.bg_success) {
                p1 = xrb.p1(0.8f, xrb.v0(xrb.Wl, trbVar));
                k = fn2.k(xrb.v0(xrb.i6, trbVar), p1);
            }
            i = p1;
            i2 = k;
            v03 = -1;
            this.b.setColorFilter(v03);
            this.a.setTextColor(v03);
            boolean z = this.d;
            int i4 = (z || !this.e) ? M2 : M;
            boolean z2 = this.f;
            setBackground(xrb.i0(i4, (z2 || !this.e) ? M2 : M, (z2 || !this.h) ? M2 : M, (z || !this.h) ? M2 : M, i, i2, i2));
        }
        i = v0;
        i2 = v02;
        this.b.setColorFilter(v03);
        this.a.setTextColor(v03);
        boolean z3 = this.d;
        if (z3) {
        }
        boolean z22 = this.f;
        setBackground(xrb.i0(i4, (z22 || !this.e) ? M2 : M, (z22 || !this.h) ? M2 : M, (z3 || !this.h) ? M2 : M, i, i2, i2));
    }
}
