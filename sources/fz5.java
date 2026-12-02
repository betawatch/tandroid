// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class fz5 extends yx0 {
    public boolean h1;

    public fz5(Context context, TLRPC.Chat chat) {
        super(context, true);
        this.u0 = false;
        this.t0 = false;
        LinearLayout i = nm9.i(context, 1);
        this.N = i;
        ne0 ne0Var = new ne0(context);
        ne0Var.setRoundRadius(gl.M(45.0f));
        i.addView(ne0Var, vxe.t(90, 90, 49, 0, 29, 0, 0));
        ne0Var.g(chat, new bc0(chat));
        TextView textView = new TextView(context);
        zo8.v(textView, 1, 18.0f);
        cub.X(textView, etb.j5, null);
        textView.setGravity(1);
        TextView m = zo8.m(i, textView, vxe.t(-2, -2, 49, 17, 24, 17, 0), context);
        m.setTextSize(1, 14.0f);
        cub.X(m, etb.r5, null);
        m.setGravity(1);
        i.addView(m, vxe.t(-2, -2, 49, 30, 8, 30, 0));
        yd2 g1 = fg7.s1(k5.a(this.a).a).g1(chat.id, false, null);
        if (g1 != null) {
            if (TextUtils.isEmpty(g1.b.title)) {
                textView.setText(chat.title);
            } else {
                textView.setText(g1.b.title);
            }
            int i2 = g1.b.participants_count;
            if (i2 == 0) {
                m.setText(ue6.M0(2131747904, null));
            } else {
                m.setText(ue6.G(i2, "Participants", new Object[0]));
            }
        } else {
            textView.setText(chat.title);
            m.setText(ue6.M0(2131747904, null));
        }
        ez5 ez5Var = new ez5(context);
        View view = new View(context);
        ez5Var.a = view;
        view.setBackground(wsb.f(etb.Fi, 4.0f));
        ez5Var.addView(view, vxe.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        ez5Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        nf4.x(textView2, etb.Ji, null, 1, 14.0f);
        ez5Var.addView(textView2, vxe.e(-2, -2, 17));
        ez5Var.setBackground(null);
        if (ae2.W(chat)) {
            ez5Var.setText(ue6.M0(2131743114, null));
        } else {
            ez5Var.setText(ue6.M0(2131743004, null));
        }
        view.setOnClickListener(new sd5(this, (byte) 13));
        i.addView(ez5Var, vxe.t(-1, 50, 51, 0, 30, 0, 0));
    }

    @Override // yx0
    public final void F() {
        super.F();
        if (this.h1) {
            y0();
        }
    }

    public abstract void y0();
}
