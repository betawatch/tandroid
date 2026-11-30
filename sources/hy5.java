// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class hy5 extends nx0 {
    public boolean l1;

    public hy5(Context context, TLRPC.Chat chat) {
        super(context, true);
        this.w0 = false;
        this.v0 = false;
        LinearLayout i = jl9.i(context, 1);
        this.O = i;
        de0 de0Var = new de0(context);
        de0Var.setRoundRadius(hl.M(45.0f));
        i.addView(de0Var, rwe.t(90, 90, 49, 0, 29, 0, 0));
        de0Var.g(chat, new rb0(chat));
        TextView textView = new TextView(context);
        tn8.v(textView, 1, 18.0f);
        vsb.X(textView, xrb.j5, null);
        textView.setGravity(1);
        TextView m = tn8.m(i, textView, rwe.t(-2, -2, 49, 17, 24, 17, 0), context);
        m.setTextSize(1, 14.0f);
        vsb.X(m, xrb.r5, null);
        m.setGravity(1);
        i.addView(m, rwe.t(-2, -2, 49, 30, 8, 30, 0));
        ed2 g1 = ef7.s1(k5.a(this.a).a).g1(chat.id, false, null);
        if (g1 != null) {
            if (TextUtils.isEmpty(g1.b.title)) {
                textView.setText(chat.title);
            } else {
                textView.setText(g1.b.title);
            }
            int i2 = g1.b.participants_count;
            if (i2 == 0) {
                m.setText(xd6.M0(2131747909, null));
            } else {
                m.setText(xd6.G(i2, "Participants", new Object[0]));
            }
        } else {
            textView.setText(chat.title);
            m.setText(xd6.M0(2131747909, null));
        }
        gy5 gy5Var = new gy5(context);
        View view = new View(context);
        gy5Var.a = view;
        view.setBackground(prb.f(xrb.Fi, 4.0f));
        gy5Var.addView(view, rwe.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        gy5Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        se4.x(textView2, xrb.Ji, null, 1, 14.0f);
        gy5Var.addView(textView2, rwe.e(-2, -2, 17));
        gy5Var.setBackground(null);
        if (gd2.W(chat)) {
            gy5Var.setText(xd6.M0(2131743119, null));
        } else {
            gy5Var.setText(xd6.M0(2131743009, null));
        }
        view.setOnClickListener(new uc5(this, (byte) 13));
        i.addView(gy5Var, rwe.t(-1, 50, 51, 0, 30, 0, 0));
    }

    public abstract void E0();

    @Override // nx0
    public final void H() {
        super.H();
        if (this.l1) {
            E0();
        }
    }
}
