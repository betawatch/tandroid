// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bt9 extends FrameLayout {
    public final TextView a;
    public final nj6 b;
    public final TextView c;

    public bt9(Context context, ss9 ss9Var, bqd bqdVar) {
        super(context);
        LinearLayout j = dd9.j(context, 1);
        addView(j, hyg.e(-1, -2, 23));
        vg0 vg0Var = new vg0(context);
        vg0Var.setImageDrawable(new qi9(R.raw.utyan_empty, an.M(130.0f), an.M(130.0f)));
        j.addView(vg0Var, hyg.r(q28.N1, q28.N1, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        hrd.X(textView, fqd.A6, bqdVar);
        textView.setTextSize(1, 17.0f);
        textView.setGravity(17);
        textView.setTypeface(an.o());
        textView.setText(oo6.M0(2131749877, null));
        j.addView(textView, hyg.t(-2, -2, 17, 32, 12, 32, 9));
        nj6 nj6Var = new nj6(context, null);
        this.b = nj6Var;
        hrd.X(nj6Var, fqd.u6, bqdVar);
        hrd.G(nj6Var, fqd.Rc, bqdVar);
        nj6Var.setTextSize(1, 14.0f);
        nj6Var.setGravity(17);
        nj6Var.setText(oo6.M0(2131749878, null));
        nj6Var.setMaxWidth(an.M(200.0f));
        j.addView(nj6Var, hyg.t(-2, -2, 17, 32, 0, 32, 12));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i = fqd.xi;
        hrd.X(textView2, i, bqdVar);
        f3a W = fqd.W(fqd.q1(0.1f, fqd.u0(i, bqdVar)), 6, 6);
        drd K = hrd.K(0.1f, i);
        textView2.setBackground(W);
        hrd.j(textView2, W, null, K, bqdVar);
        textView2.setGravity(17);
        textView2.setText(oo6.M0(2131749879, null));
        textView2.setPadding(an.M(13.0f), 0, an.M(13.0f), 0);
        y4h.a(textView2);
        j.addView(textView2, hyg.t(-2, 27, 17, 32, 0, 32, 12));
        textView2.setOnClickListener(ss9Var);
    }

    public void setUnlisted(CharSequence charSequence) {
        this.a.setText(oo6.M0(charSequence != null ? 2131749262 : 2131749877, null));
        CharSequence M0 = charSequence != null ? charSequence : oo6.M0(2131749878, null);
        nj6 nj6Var = this.b;
        nj6Var.setText(M0);
        nj6Var.setMaxWidth(an.M(charSequence != null ? 220.0f : 200.0f));
        this.c.setVisibility(charSequence != null ? 8 : 0);
    }
}
