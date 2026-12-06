// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class p06 extends qy0 {
    public boolean h1;

    public p06(Context context, TLRPC.Chat chat) {
        super(context, true);
        this.u0 = false;
        this.t0 = false;
        LinearLayout j = to9.j(context, 1);
        this.N = j;
        gf0 gf0Var = new gf0(context);
        gf0Var.setRoundRadius(ul.M(45.0f));
        j.addView(gf0Var, n0f.t(90, 90, 49, 0, 29, 0, 0));
        gf0Var.g(chat, new uc0(chat));
        TextView textView = new TextView(context);
        er8.v(textView, 1, 18.0f);
        qwb.X(textView, svb.j5, null);
        textView.setGravity(1);
        TextView m = er8.m(j, textView, n0f.t(-2, -2, 49, 17, 24, 17, 0), context);
        m.setTextSize(1, 14.0f);
        qwb.X(m, svb.r5, null);
        m.setGravity(1);
        j.addView(m, n0f.t(-2, -2, 49, 30, 8, 30, 0));
        qe2 g1 = qh7.s1(k5.a(this.a).a).g1(chat.id, false, null);
        if (g1 != null) {
            if (TextUtils.isEmpty(g1.b.title)) {
                textView.setText(chat.title);
            } else {
                textView.setText(g1.b.title);
            }
            int i = g1.b.participants_count;
            if (i == 0) {
                m.setText(fg6.M0(2131747865, null));
            } else {
                m.setText(fg6.G(i, "Participants", new Object[0]));
            }
        } else {
            textView.setText(chat.title);
            m.setText(fg6.M0(2131747865, null));
        }
        o06 o06Var = new o06(context);
        View view = new View(context);
        o06Var.a = view;
        view.setBackground(jvb.f(svb.Di, 4.0f));
        o06Var.addView(view, n0f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        o06Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        xg4.w(textView2, svb.Hi, null, 1, 14.0f);
        o06Var.addView(textView2, n0f.e(-2, -2, 17));
        o06Var.setBackground(null);
        if (se2.W(chat)) {
            o06Var.setText(fg6.M0(2131743069, null));
        } else {
            o06Var.setText(fg6.M0(2131742959, null));
        }
        view.setOnClickListener(new bf5(this, (byte) 13));
        j.addView(o06Var, n0f.t(-1, 50, 51, 0, 30, 0, 0));
    }

    @Override // qy0
    public final void E() {
        super.E();
        if (this.h1) {
            y0();
        }
    }

    public abstract void y0();
}
