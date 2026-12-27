// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class d0f extends LinearLayout {
    public final bqd a;
    public final TextView b;
    public final TextView c;
    public final nj6 d;
    public final jue e;

    public d0f(Context context, bqd bqdVar, jue jueVar, jue jueVar2) {
        super(context);
        this.a = bqdVar;
        this.e = jueVar2;
        setOrientation(1);
        setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(12.0f));
        setClickable(true);
        FrameLayout frameLayout = new FrameLayout(context);
        int i = fqd.X5;
        int u0 = fqd.u0(i, bqdVar);
        int u02 = fqd.u0(i, bqdVar);
        int i2 = fqd.c6;
        Drawable X = fqd.X(u0, fqd.s(u02, fqd.u0(i2, bqdVar)), 20, 20);
        drd M = hrd.M(i);
        drd p = hrd.p(i, i2);
        frameLayout.setBackground(X);
        hrd.j(frameLayout, X, M, p, bqdVar);
        addView(frameLayout, hyg.o(-1, 72));
        frameLayout.addView(f0f.g(context, 44), hyg.d(44, 44.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, hyg.d(-1, -2.0f, 19, 72.0f, 0.0f, 40.0f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(an.o());
        hrd.X(textView, fqd.A6, bqdVar);
        linearLayout.addView(textView, hyg.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setTextSize(1, 14.0f);
        linearLayout.addView(textView2, hyg.k(0.0f, 2.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        hrd.s(imageView, fqd.t6, bqdVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, hyg.d(-2, -2.0f, 21, 0.0f, 0.0f, 16.0f, 0.0f));
        nj6 nj6Var = new nj6(context, bqdVar);
        this.d = nj6Var;
        nj6Var.setTextSize(1, 14.0f);
        hrd.X(nj6Var, fqd.v6, bqdVar);
        hrd.G(nj6Var, fqd.xi, bqdVar);
        addView(nj6Var, hyg.k(16.0f, 10.0f, 16.0f, 4.0f, -1, -2));
        frameLayout.setOnClickListener(new w5e(jueVar, (byte) 8));
    }

    public final void a(TL_wallet.walletStakingInfo walletstakinginfo, long j, boolean z) {
        String b = f0f.b(walletstakinginfo.apr);
        long j2 = walletstakinginfo.staked;
        boolean z2 = j2 > 0;
        bqd bqdVar = this.a;
        TextView textView = this.c;
        CharSequence charSequence = null;
        TextView textView2 = this.b;
        if (z2) {
            textView2.setText(oo6.V(null, null, 2131742380, c.z(f0f.d(j2))));
            if (z) {
                g09.y(textView, fqd.t6, bqdVar, null, 2131742373);
            } else {
                hrd.X(textView, fqd.dk, bqdVar);
                textView.setText(oo6.V(null, null, 2131742420, b, f0f.c(f0f.l(walletstakinginfo.apr, walletstakinginfo.staked))));
            }
        } else {
            textView2.setText(oo6.a0(null, null, 2131742419, b));
            g09.y(textView, fqd.t6, bqdVar, null, 2131742418);
        }
        if (walletstakinginfo.halted) {
            charSequence = oo6.M0(2131742405, null);
        } else if (z2) {
            if (walletstakinginfo.deposits_closed) {
                charSequence = oo6.M0(2131742416, null);
            } else if (!z) {
                long max = Math.max(0L, j - 1060000000);
                if (max >= 1000000000) {
                    charSequence = an.L2(an.S2(oo6.M0(2131742406, null), fqd.xi, 0, this.e, bqdVar), f0f.c(f0f.l(walletstakinginfo.apr, max)), "%1$s");
                }
            }
        }
        nj6 nj6Var = this.d;
        nj6Var.setText(charSequence);
        nj6Var.setVisibility(charSequence == null ? 8 : 0);
    }
}
