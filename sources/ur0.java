// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ur0 extends FrameLayout {
    public final dya a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final /* synthetic */ wr0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ur0(wr0 wr0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = wr0Var;
        this.c = keyboardButton;
        dya dyaVar = new dya(context);
        this.a = dyaVar;
        dyaVar.r = false;
        dyaVar.setTextSize(1, 14.0f);
        dyaVar.setTypeface(bm.o());
        dv7.i(dyaVar);
        addView(dyaVar, k1f.e(-2, -2, 17));
        dv7.i(dyaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new bn(keyboardButton.style.icon, dyaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(dy3.m(keyboardButton.text, dyaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        lxb.s(imageView, nwb.Pf, wr0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (rpb.b(keyboardButton)) {
            imageView.setImageResource(R.drawable.bot_webview);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, k1f.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        dyaVar.setText(spannableStringBuilder);
    }

    public final void a() {
        int i;
        int i2;
        int r1;
        int k;
        int M = bm.M(21.0f);
        int M2 = bm.M(11.0f);
        int i3 = nwb.Qf;
        iwb iwbVar = this.n.a;
        int w0 = nwb.w0(i3, iwbVar);
        int w02 = nwb.w0(nwb.Rf, iwbVar);
        int w03 = nwb.w0(nwb.Pf, iwbVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                r1 = nwb.r1(0.8f, nwb.w0(nwb.Sl, iwbVar));
                k = vo2.k(nwb.w0(nwb.i6, iwbVar), r1);
            } else if (keyboardButtonStyle.bg_danger) {
                r1 = nwb.r1(0.8f, nwb.w0(nwb.Tl, iwbVar));
                k = vo2.k(nwb.w0(nwb.i6, iwbVar), r1);
            } else if (keyboardButtonStyle.bg_success) {
                r1 = nwb.r1(0.8f, nwb.w0(nwb.Ul, iwbVar));
                k = vo2.k(nwb.w0(nwb.i6, iwbVar), r1);
            }
            i = r1;
            i2 = k;
            w03 = -1;
            this.b.setColorFilter(w03);
            this.a.setTextColor(w03);
            boolean z = this.d;
            int i4 = (z || !this.e) ? M2 : M;
            boolean z2 = this.f;
            setBackground(nwb.i0(i4, (z2 || !this.e) ? M2 : M, (z2 || !this.h) ? M2 : M, (z || !this.h) ? M2 : M, i, i2, i2));
        }
        i = w0;
        i2 = w02;
        this.b.setColorFilter(w03);
        this.a.setTextColor(w03);
        boolean z3 = this.d;
        if (z3) {
        }
        boolean z22 = this.f;
        setBackground(nwb.i0(i4, (z22 || !this.e) ? M2 : M, (z22 || !this.h) ? M2 : M, (z3 || !this.h) ? M2 : M, i, i2, i2));
    }
}
