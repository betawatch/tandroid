// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class t16 extends vy0 {
    public boolean h1;

    public t16(Context context, TLRPC.Chat chat) {
        super(context, true);
        this.u0 = false;
        this.t0 = false;
        LinearLayout j = op9.j(context, 1);
        this.N = j;
        lf0 lf0Var = new lf0(context);
        lf0Var.setRoundRadius(bm.M(45.0f));
        j.addView(lf0Var, k1f.t(90, 90, 49, 0, 29, 0, 0));
        lf0Var.g(chat, new zc0(chat));
        TextView textView = new TextView(context);
        js8.v(textView, 1, 18.0f);
        lxb.X(textView, nwb.j5, null);
        textView.setGravity(1);
        TextView m = js8.m(j, textView, k1f.t(-2, -2, 49, 17, 24, 17, 0), context);
        m.setTextSize(1, 14.0f);
        lxb.X(m, nwb.r5, null);
        m.setGravity(1);
        j.addView(m, k1f.t(-2, -2, 49, 30, 8, 30, 0));
        ue2 g1 = xi7.s1(k5.a(this.a).a).g1(chat.id, false, null);
        if (g1 != null) {
            if (TextUtils.isEmpty(g1.b.title)) {
                textView.setText(chat.title);
            } else {
                textView.setText(g1.b.title);
            }
            int i = g1.b.participants_count;
            if (i == 0) {
                m.setText(kh6.M0(2131747856, null));
            } else {
                m.setText(kh6.G(i, "Participants", new Object[0]));
            }
        } else {
            textView.setText(chat.title);
            m.setText(kh6.M0(2131747856, null));
        }
        s16 s16Var = new s16(context);
        View view = new View(context);
        s16Var.a = view;
        view.setBackground(ewb.f(nwb.Di, 4.0f));
        s16Var.addView(view, k1f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView2 = new TextView(context);
        s16Var.b = textView2;
        textView2.setLines(1);
        textView2.setSingleLine(true);
        textView2.setGravity(1);
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setGravity(17);
        bh4.w(textView2, nwb.Hi, null, 1, 14.0f);
        s16Var.addView(textView2, k1f.e(-2, -2, 17));
        s16Var.setBackground(null);
        if (we2.W(chat)) {
            s16Var.setText(kh6.M0(2131743060, null));
        } else {
            s16Var.setText(kh6.M0(2131742950, null));
        }
        view.setOnClickListener(new tf5(this, (byte) 15));
        j.addView(s16Var, k1f.t(-1, 50, 51, 0, 30, 0, 0));
    }

    @Override // vy0
    public final void F() {
        super.F();
        if (this.h1) {
            y0();
        }
    }

    public abstract void y0();
}
