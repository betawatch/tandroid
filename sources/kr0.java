// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class kr0 extends FrameLayout {
    public final ywa a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final /* synthetic */ mr0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr0(mr0 mr0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = mr0Var;
        this.c = keyboardButton;
        ywa ywaVar = new ywa(context);
        this.a = ywaVar;
        ywaVar.r = false;
        ywaVar.setTextSize(1, 14.0f);
        ywaVar.setTypeface(pl.o());
        rt7.i(ywaVar);
        addView(ywaVar, j0f.e(-2, -2, 17));
        rt7.i(ywaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new pm(keyboardButton.style.icon, ywaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(ux3.m(keyboardButton.text, ywaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        jwb.s(imageView, lvb.Pf, mr0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (nob.b(keyboardButton)) {
            imageView.setImageResource(R.drawable.bot_webview);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, j0f.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        ywaVar.setText(spannableStringBuilder);
    }

    public final void a() {
        int i;
        int i2;
        int p1;
        int k;
        int M = pl.M(21.0f);
        int M2 = pl.M(11.0f);
        int i3 = lvb.Qf;
        hvb hvbVar = this.n.a;
        int v0 = lvb.v0(i3, hvbVar);
        int v02 = lvb.v0(lvb.Rf, hvbVar);
        int v03 = lvb.v0(lvb.Pf, hvbVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                p1 = lvb.p1(0.8f, lvb.v0(lvb.Ul, hvbVar));
                k = mo2.k(lvb.v0(lvb.i6, hvbVar), p1);
            } else if (keyboardButtonStyle.bg_danger) {
                p1 = lvb.p1(0.8f, lvb.v0(lvb.Vl, hvbVar));
                k = mo2.k(lvb.v0(lvb.i6, hvbVar), p1);
            } else if (keyboardButtonStyle.bg_success) {
                p1 = lvb.p1(0.8f, lvb.v0(lvb.Wl, hvbVar));
                k = mo2.k(lvb.v0(lvb.i6, hvbVar), p1);
            }
            i = p1;
            i2 = k;
            v03 = -1;
            this.b.setColorFilter(v03);
            this.a.setTextColor(v03);
            boolean z = this.d;
            int i4 = (z || !this.e) ? M2 : M;
            boolean z2 = this.f;
            setBackground(lvb.i0(i4, (z2 || !this.e) ? M2 : M, (z2 || !this.h) ? M2 : M, (z || !this.h) ? M2 : M, i, i2, i2));
        }
        i = v0;
        i2 = v02;
        this.b.setColorFilter(v03);
        this.a.setTextColor(v03);
        boolean z3 = this.d;
        if (z3) {
        }
        boolean z22 = this.f;
        setBackground(lvb.i0(i4, (z22 || !this.e) ? M2 : M, (z22 || !this.h) ? M2 : M, (z3 || !this.h) ? M2 : M, i, i2, i2));
    }
}
