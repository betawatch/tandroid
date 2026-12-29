// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nm9 extends FrameLayout {
    public final TextView a;
    public final od6 b;
    public final TextView c;

    public nm9(Context context, fm9 fm9Var, ule uleVar) {
        super(context);
        LinearLayout j = y69.j(context, 1);
        addView(j, euh.e(-1, -2, 23));
        cg0 cg0Var = new cg0(context);
        cg0Var.setImageDrawable(new ic9(R.raw.utyan_empty, nm.M(130.0f), nm.M(130.0f)));
        j.addView(cg0Var, euh.r(ex7.N1, ex7.N1, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        ane.X(textView, yle.A6, uleVar);
        textView.setTextSize(1, 17.0f);
        textView.setGravity(17);
        textView.setTypeface(nm.o());
        textView.setText(fj6.M0(2131749877, null));
        j.addView(textView, euh.t(-2, -2, 17, 32, 12, 32, 9));
        od6 od6Var = new od6(context, null);
        this.b = od6Var;
        ane.X(od6Var, yle.u6, uleVar);
        ane.G(od6Var, yle.Rc, uleVar);
        od6Var.setTextSize(1, 14.0f);
        od6Var.setGravity(17);
        od6Var.setText(fj6.M0(2131749878, null));
        od6Var.setMaxWidth(nm.M(200.0f));
        j.addView(od6Var, euh.t(-2, -2, 17, 32, 0, 32, 12));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i = yle.xi;
        ane.X(textView2, i, uleVar);
        qw9 W = yle.W(yle.q1(0.1f, yle.u0(i, uleVar)), 6, 6);
        wme K = ane.K(0.1f, i);
        textView2.setBackground(W);
        ane.j(textView2, W, null, K, uleVar);
        textView2.setGravity(17);
        textView2.setText(fj6.M0(2131749879, null));
        textView2.setPadding(nm.M(13.0f), 0, nm.M(13.0f), 0);
        u0i.a(textView2);
        j.addView(textView2, euh.t(-2, 27, 17, 32, 0, 32, 12));
        textView2.setOnClickListener(fm9Var);
    }

    public void setUnlisted(CharSequence charSequence) {
        this.a.setText(fj6.M0(charSequence != null ? 2131749262 : 2131749877, null));
        CharSequence M0 = charSequence != null ? charSequence : fj6.M0(2131749878, null);
        od6 od6Var = this.b;
        od6Var.setText(M0);
        od6Var.setMaxWidth(nm.M(charSequence != null ? 220.0f : 200.0f));
        this.c.setVisibility(charSequence != null ? 8 : 0);
    }
}
