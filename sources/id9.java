// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class id9 extends FrameLayout {
    public final TextView a;
    public final x76 b;
    public final TextView c;

    public id9(Context context, ad9 ad9Var, ave aveVar) {
        super(context);
        LinearLayout j = s98.j(context, 1);
        addView(j, f2i.e(-1, -2, 23));
        vf0 vf0Var = new vf0(context);
        vf0Var.setImageDrawable(new n39(R.raw.utyan_empty, pm.M(130.0f), pm.M(130.0f)));
        j.addView(vf0Var, f2i.r(jq7.N1, jq7.N1, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        fwe.X(textView, eve.A6, aveVar);
        textView.setTextSize(1, 17.0f);
        textView.setGravity(17);
        textView.setTypeface(pm.o());
        textView.setText(md6.M0(2131749877, null));
        j.addView(textView, f2i.t(-2, -2, 17, 32, 12, 32, 9));
        x76 x76Var = new x76(context, null);
        this.b = x76Var;
        fwe.X(x76Var, eve.u6, aveVar);
        fwe.G(x76Var, eve.Rc, aveVar);
        x76Var.setTextSize(1, 14.0f);
        x76Var.setGravity(17);
        x76Var.setText(md6.M0(2131749878, null));
        x76Var.setMaxWidth(pm.M(200.0f));
        j.addView(x76Var, f2i.t(-2, -2, 17, 32, 0, 32, 12));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i = eve.xi;
        fwe.X(textView2, i, aveVar);
        km9 W = eve.W(eve.q1(0.1f, eve.u0(i, aveVar)), 6, 6);
        bwe K = fwe.K(0.1f, i);
        textView2.setBackground(W);
        fwe.j(textView2, W, null, K, aveVar);
        textView2.setGravity(17);
        textView2.setText(md6.M0(2131749879, null));
        textView2.setPadding(pm.M(13.0f), 0, pm.M(13.0f), 0);
        bai.a(textView2);
        j.addView(textView2, f2i.t(-2, 27, 17, 32, 0, 32, 12));
        textView2.setOnClickListener(ad9Var);
    }

    public void setUnlisted(CharSequence charSequence) {
        this.a.setText(md6.M0(charSequence != null ? 2131749262 : 2131749877, null));
        CharSequence M0 = charSequence != null ? charSequence : md6.M0(2131749878, null);
        x76 x76Var = this.b;
        x76Var.setText(M0);
        x76Var.setMaxWidth(pm.M(charSequence != null ? 220.0f : 200.0f));
        this.c.setVisibility(charSequence != null ? 8 : 0);
    }
}
