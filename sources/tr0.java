// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class tr0 extends FrameLayout {
    public final j1b a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final /* synthetic */ vr0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tr0(vr0 vr0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = vr0Var;
        this.c = keyboardButton;
        j1b j1bVar = new j1b(context);
        this.a = j1bVar;
        j1bVar.r = false;
        j1bVar.setTextSize(1, 14.0f);
        j1bVar.setTypeface(bm.o());
        xw7.i(j1bVar);
        addView(j1bVar, o6f.e(-2, -2, 17));
        xw7.i(j1bVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new bn(keyboardButton.style.icon, j1bVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(sy3.m(keyboardButton.text, j1bVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        r1c.s(imageView, p0c.Jf, vr0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (rtb.b(keyboardButton)) {
            imageView.setImageResource(R.drawable.bot_webview);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, o6f.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        j1bVar.setText(spannableStringBuilder);
    }

    public final void a() {
        int i;
        int i2;
        int p1;
        int l;
        int M = bm.M(21.0f);
        int M2 = bm.M(11.0f);
        int i3 = p0c.Kf;
        k0c k0cVar = this.n.a;
        int u0 = p0c.u0(i3, k0cVar);
        int u02 = p0c.u0(p0c.Lf, k0cVar);
        int u03 = p0c.u0(p0c.Jf, k0cVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                p1 = p0c.p1(0.8f, p0c.u0(p0c.Ml, k0cVar));
                l = fp2.l(p0c.u0(p0c.c6, k0cVar), p1);
            } else if (keyboardButtonStyle.bg_danger) {
                p1 = p0c.p1(0.8f, p0c.u0(p0c.Nl, k0cVar));
                l = fp2.l(p0c.u0(p0c.c6, k0cVar), p1);
            } else if (keyboardButtonStyle.bg_success) {
                p1 = p0c.p1(0.8f, p0c.u0(p0c.Ol, k0cVar));
                l = fp2.l(p0c.u0(p0c.c6, k0cVar), p1);
            }
            i = p1;
            i2 = l;
            u03 = -1;
            this.b.setColorFilter(u03);
            this.a.setTextColor(u03);
            boolean z = this.d;
            int i4 = (z || !this.e) ? M2 : M;
            boolean z2 = this.f;
            setBackground(p0c.h0(i4, (z2 || !this.e) ? M2 : M, (z2 || !this.h) ? M2 : M, (z || !this.h) ? M2 : M, i, i2, i2));
        }
        i = u0;
        i2 = u02;
        this.b.setColorFilter(u03);
        this.a.setTextColor(u03);
        boolean z3 = this.d;
        if (z3) {
        }
        boolean z22 = this.f;
        setBackground(p0c.h0(i4, (z22 || !this.e) ? M2 : M, (z22 || !this.h) ? M2 : M, (z3 || !this.h) ? M2 : M, i, i2, i2));
    }
}
