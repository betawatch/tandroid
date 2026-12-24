// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lt0 extends FrameLayout {
    public final e9b a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final /* synthetic */ nt0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lt0(nt0 nt0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = nt0Var;
        this.c = keyboardButton;
        e9b e9bVar = new e9b(context);
        this.a = e9bVar;
        e9bVar.r = false;
        e9bVar.setTextSize(1, 14.0f);
        e9bVar.setTypeface(cn.o());
        j38.i(e9bVar);
        addView(e9bVar, mgf.e(-2, -2, 17));
        j38.i(e9bVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new co(keyboardButton.style.icon, e9bVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(u24.m(keyboardButton.text, e9bVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        n9c.s(imageView, l8c.Jf, nt0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (p1c.b(keyboardButton)) {
            imageView.setImageResource(R.drawable.bot_webview);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, mgf.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        e9bVar.setText(spannableStringBuilder);
    }

    public final void a() {
        int i;
        int i2;
        int q1;
        int l;
        int M = cn.M(21.0f);
        int M2 = cn.M(11.0f);
        int i3 = l8c.Kf;
        h8c h8cVar = this.n.a;
        int u0 = l8c.u0(i3, h8cVar);
        int u02 = l8c.u0(l8c.Lf, h8cVar);
        int u03 = l8c.u0(l8c.Jf, h8cVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                q1 = l8c.q1(0.8f, l8c.u0(l8c.Ml, h8cVar));
                l = or2.l(l8c.u0(l8c.c6, h8cVar), q1);
            } else if (keyboardButtonStyle.bg_danger) {
                q1 = l8c.q1(0.8f, l8c.u0(l8c.Nl, h8cVar));
                l = or2.l(l8c.u0(l8c.c6, h8cVar), q1);
            } else if (keyboardButtonStyle.bg_success) {
                q1 = l8c.q1(0.8f, l8c.u0(l8c.Ol, h8cVar));
                l = or2.l(l8c.u0(l8c.c6, h8cVar), q1);
            }
            i = q1;
            i2 = l;
            u03 = -1;
            this.b.setColorFilter(u03);
            this.a.setTextColor(u03);
            boolean z = this.d;
            int i4 = (z || !this.e) ? M2 : M;
            boolean z2 = this.f;
            setBackground(l8c.h0(i4, (z2 || !this.e) ? M2 : M, (z2 || !this.h) ? M2 : M, (z || !this.h) ? M2 : M, i, i2, i2));
        }
        i = u0;
        i2 = u02;
        this.b.setColorFilter(u03);
        this.a.setTextColor(u03);
        boolean z3 = this.d;
        if (z3) {
        }
        boolean z22 = this.f;
        setBackground(l8c.h0(i4, (z22 || !this.e) ? M2 : M, (z22 || !this.h) ? M2 : M, (z3 || !this.h) ? M2 : M, i, i2, i2));
    }
}
