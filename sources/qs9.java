// default package

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qs9 extends FrameLayout {
    public final TextView a;
    public final mi6 b;
    public final TextView c;

    public qs9(Context context, gs9 gs9Var, f6c f6cVar) {
        super(context);
        LinearLayout k = le9.k(context, 1);
        addView(k, zdf.e(-1, -2, 23));
        xf0 xf0Var = new xf0(context);
        xf0Var.setImageDrawable(new bi9(R.raw.utyan_empty, cm.M(130.0f), cm.M(130.0f)));
        k.addView(xf0Var, zdf.r(v18.N1, v18.N1, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        m7c.X(textView, j6c.A6, f6cVar);
        textView.setTextSize(1, 17.0f);
        textView.setGravity(17);
        textView.setTypeface(cm.o());
        textView.setText(on6.M0(2131749924, null));
        k.addView(textView, zdf.t(-2, -2, 17, 32, 12, 32, 9));
        mi6 mi6Var = new mi6(context, null);
        this.b = mi6Var;
        m7c.X(mi6Var, j6c.u6, f6cVar);
        m7c.G(mi6Var, j6c.Rc, f6cVar);
        mi6Var.setTextSize(1, 14.0f);
        mi6Var.setGravity(17);
        mi6Var.setText(on6.M0(2131749925, null));
        mi6Var.setMaxWidth(cm.M(200.0f));
        k.addView(mi6Var, zdf.t(-2, -2, 17, 32, 0, 32, 12));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        int i = j6c.xi;
        m7c.X(textView2, i, f6cVar);
        w2a V = j6c.V(j6c.p1(0.1f, j6c.u0(i, f6cVar)), 6, 6);
        i7c K = m7c.K(0.1f, i);
        textView2.setBackground(V);
        m7c.j(textView2, V, null, K, f6cVar);
        textView2.setGravity(17);
        textView2.setText(on6.M0(2131749926, null));
        textView2.setPadding(cm.M(13.0f), 0, cm.M(13.0f), 0);
        nkf.a(textView2);
        k.addView(textView2, zdf.t(-2, 27, 17, 32, 0, 32, 12));
        textView2.setOnClickListener(gs9Var);
    }

    public void setUnlisted(CharSequence charSequence) {
        this.a.setText(on6.M0(charSequence != null ? 2131749305 : 2131749924, null));
        CharSequence M0 = charSequence != null ? charSequence : on6.M0(2131749925, null);
        mi6 mi6Var = this.b;
        mi6Var.setText(M0);
        mi6Var.setMaxWidth(cm.M(charSequence != null ? 220.0f : 200.0f));
        this.c.setVisibility(charSequence != null ? 8 : 0);
    }
}
