// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class nn9 extends FrameLayout {
    public final TextView a;
    public final ud6 b;
    public final TextView c;

    public nn9(Context context, dn9 dn9Var, k0c k0cVar) {
        super(context);
        LinearLayout i = nu9.i(context, 1);
        addView(i, n6f.e(-1, -2, 23));
        mf0 mf0Var = new mf0(context);
        mf0Var.setImageDrawable(new cd9(R.raw.utyan_empty, bm.M(130.0f), bm.M(130.0f)));
        i.addView(mf0Var, n6f.r(xw7.N1, xw7.N1, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        r1c.X(textView, p0c.A6, k0cVar);
        textView.setTextSize(1, 17.0f);
        textView.setGravity(17);
        textView.setTypeface(bm.o());
        textView.setText(wi6.M0(2131749911, null));
        i.addView(textView, n6f.t(-2, -2, 17, 32, 12, 32, 9));
        ud6 ud6Var = new ud6(context, null);
        this.b = ud6Var;
        r1c.X(ud6Var, p0c.u6, k0cVar);
        r1c.G(ud6Var, p0c.Rc, k0cVar);
        ud6Var.setTextSize(1, 14.0f);
        ud6Var.setGravity(17);
        ud6Var.setText(wi6.M0(2131749912, null));
        ud6Var.setMaxWidth(bm.M(200.0f));
        i.addView(ud6Var, n6f.t(-2, -2, 17, 32, 0, 32, 12));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i2 = p0c.xi;
        r1c.X(textView2, i2, k0cVar);
        tx9 W = p0c.W(p0c.p1(0.1f, p0c.u0(i2, k0cVar)), 6, 6);
        n1c K = r1c.K(0.1f, i2);
        textView2.setBackground(W);
        r1c.j(textView2, W, null, K, k0cVar);
        textView2.setGravity(17);
        textView2.setText(wi6.M0(2131749913, null));
        textView2.setPadding(bm.M(13.0f), 0, bm.M(13.0f), 0);
        bdf.a(textView2);
        i.addView(textView2, n6f.t(-2, 27, 17, 32, 0, 32, 12));
        textView2.setOnClickListener(dn9Var);
    }

    public void setUnlisted(CharSequence charSequence) {
        this.a.setText(wi6.M0(charSequence != null ? 2131749292 : 2131749911, null));
        CharSequence M0 = charSequence != null ? charSequence : wi6.M0(2131749912, null);
        ud6 ud6Var = this.b;
        ud6Var.setText(M0);
        ud6Var.setMaxWidth(bm.M(charSequence != null ? 220.0f : 200.0f));
        this.c.setVisibility(charSequence != null ? 8 : 0);
    }
}
