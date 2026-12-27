// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gt0 extends FrameLayout {
    public final y7b a;
    public final ImageView b;
    public final TL_keyboard.KeyboardButton c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean h;
    public final /* synthetic */ it0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gt0(it0 it0Var, Context context, TL_keyboard.KeyboardButton keyboardButton) {
        super(context);
        this.n = it0Var;
        this.c = keyboardButton;
        y7b y7bVar = new y7b(context);
        this.a = y7bVar;
        y7bVar.r = false;
        y7bVar.setTextSize(1, 14.0f);
        y7bVar.setTypeface(an.o());
        q28.i(y7bVar);
        addView(y7bVar, hyg.e(-2, -2, 17));
        q28.i(y7bVar);
        setTag(keyboardButton);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        m4c m4cVar = keyboardButton.style;
        if (m4cVar != null && m4cVar.icon != 0) {
            spannableStringBuilder.append((CharSequence) "* ");
            spannableStringBuilder.setSpan(new ao(keyboardButton.style.icon, y7bVar.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        spannableStringBuilder.append(o24.m(keyboardButton.text, y7bVar.getPaint().getFontMetricsInt(), false, null, 0));
        ImageView imageView = new ImageView(getContext());
        this.b = imageView;
        hrd.s(imageView, fqd.Jf, it0Var.a, PorterDuff.Mode.SRC_ATOP);
        if (wpc.b(keyboardButton)) {
            imageView.setImageResource(R.drawable.bot_webview);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        addView(imageView, hyg.d(12, 12.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
        y7bVar.setText(spannableStringBuilder);
    }

    public final void a() {
        int i;
        int i2;
        int q1;
        int l;
        int M = an.M(21.0f);
        int M2 = an.M(11.0f);
        int i3 = fqd.Kf;
        bqd bqdVar = this.n.a;
        int u0 = fqd.u0(i3, bqdVar);
        int u02 = fqd.u0(fqd.Lf, bqdVar);
        int u03 = fqd.u0(fqd.Jf, bqdVar);
        m4c m4cVar = this.c.style;
        if (m4cVar != null) {
            if (m4cVar.bg_primary) {
                q1 = fqd.q1(0.8f, fqd.u0(fqd.Ml, bqdVar));
                l = fr2.l(fqd.u0(fqd.c6, bqdVar), q1);
            } else if (m4cVar.bg_danger) {
                q1 = fqd.q1(0.8f, fqd.u0(fqd.Nl, bqdVar));
                l = fr2.l(fqd.u0(fqd.c6, bqdVar), q1);
            } else if (m4cVar.bg_success) {
                q1 = fqd.q1(0.8f, fqd.u0(fqd.Ol, bqdVar));
                l = fr2.l(fqd.u0(fqd.c6, bqdVar), q1);
            }
            i = q1;
            i2 = l;
            u03 = -1;
            this.b.setColorFilter(u03);
            this.a.setTextColor(u03);
            boolean z = this.d;
            int i4 = (z || !this.e) ? M2 : M;
            boolean z2 = this.f;
            setBackground(fqd.h0(i4, (z2 || !this.e) ? M2 : M, (z2 || !this.h) ? M2 : M, (z || !this.h) ? M2 : M, i, i2, i2));
        }
        i = u0;
        i2 = u02;
        this.b.setColorFilter(u03);
        this.a.setTextColor(u03);
        boolean z3 = this.d;
        if (z3) {
        }
        boolean z22 = this.f;
        setBackground(fqd.h0(i4, (z22 || !this.e) ? M2 : M, (z22 || !this.h) ? M2 : M, (z3 || !this.h) ? M2 : M, i, i2, i2));
    }
}
