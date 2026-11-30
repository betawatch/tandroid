// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mq0 extends FrameLayout {
    public final fsa a;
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
        fsa fsaVar = new fsa(context);
        this.a = fsaVar;
        fsaVar.r = false;
        fsaVar.setTextSize(1, 14.0f);
        fsaVar.setTypeface(gl.o());
        ep7.i(fsaVar);
        addView(fsaVar, que.e(-2, -2, 17));
        ep7.i(fsaVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = keyboardButton.style;
        if (keyboardButtonStyle != null && keyboardButtonStyle.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new gm(keyboardButton.style.icon, fsaVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(yv3.m(keyboardButton.text, fsaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        nrb.s(imageView, pqb.Pf, oq0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (ujb.b(keyboardButton)) {
            imageView.setImageResource(R.drawable.bot_webview);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, que.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        fsaVar.setText(spannableStringBuilder);
    }

    public final void a() {
        int i;
        int i2;
        int p1;
        int k;
        int M = gl.M(21.0f);
        int M2 = gl.M(11.0f);
        int i3 = pqb.Qf;
        kqb kqbVar = this.n.a;
        int v0 = pqb.v0(i3, kqbVar);
        int v02 = pqb.v0(pqb.Rf, kqbVar);
        int v03 = pqb.v0(pqb.Pf, kqbVar);
        TL_keyboard.KeyboardButtonStyle keyboardButtonStyle = this.c.style;
        if (keyboardButtonStyle != null) {
            if (keyboardButtonStyle.bg_primary) {
                p1 = pqb.p1(0.8f, pqb.v0(pqb.Ul, kqbVar));
                k = en2.k(pqb.v0(pqb.i6, kqbVar), p1);
            } else if (keyboardButtonStyle.bg_danger) {
                p1 = pqb.p1(0.8f, pqb.v0(pqb.Vl, kqbVar));
                k = en2.k(pqb.v0(pqb.i6, kqbVar), p1);
            } else if (keyboardButtonStyle.bg_success) {
                p1 = pqb.p1(0.8f, pqb.v0(pqb.Wl, kqbVar));
                k = en2.k(pqb.v0(pqb.i6, kqbVar), p1);
            }
            i = p1;
            i2 = k;
            v03 = -1;
            this.b.setColorFilter(v03);
            this.a.setTextColor(v03);
            boolean z = this.d;
            int i4 = (z || !this.e) ? M2 : M;
            boolean z2 = this.f;
            setBackground(pqb.i0(i4, (z2 || !this.e) ? M2 : M, (z2 || !this.h) ? M2 : M, (z || !this.h) ? M2 : M, i, i2, i2));
        }
        i = v0;
        i2 = v02;
        this.b.setColorFilter(v03);
        this.a.setTextColor(v03);
        boolean z3 = this.d;
        if (z3) {
        }
        boolean z22 = this.f;
        setBackground(pqb.i0(i4, (z22 || !this.e) ? M2 : M, (z22 || !this.h) ? M2 : M, (z3 || !this.h) ? M2 : M, i, i2, i2));
    }
}
