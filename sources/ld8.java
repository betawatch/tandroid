// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ld8 extends qy0 {
    public final TextView h1;
    public final g99 i1;
    public final d99 j1;
    public final w96 k1;
    public final long l1;
    public boolean m1;
    public TLRPC.TL_chatInviteExported n1;
    public int o1;
    public int p1;
    public int q1;

    public ld8(Context context, ah5 ah5Var, TLRPC.ChatFull chatFull, long j, boolean z) {
        super(context, false);
        boolean z2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        this.l1 = j;
        this.p0 = true;
        this.u0 = false;
        this.t0 = false;
        H(svb.d6);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i = svb.i6;
        kg0 f0 = svb.f0(svb.w0(i, this.H0), 1, -1);
        mwb M = qwb.M(i);
        nvb nvbVar = this.H0;
        imageView.setBackground(f0);
        qwb.j(imageView, f0, null, M, nvbVar);
        qwb.s(imageView, svb.yj, this.H0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(R.drawable.ic_layer_close);
        imageView.setOnClickListener(new os7(this, (byte) 10));
        int M2 = ul.M(8.0f);
        imageView.setPadding(M2, M2, M2, M2);
        frameLayout.addView(imageView, n0f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        w96 w96Var = new w96(context, ah5Var, this, true, z);
        this.k1 = w96Var;
        w96Var.setPermanent(true);
        g99 g99Var = new g99(context);
        this.i1 = g99Var;
        d99 d99Var = new d99(R.raw.shared_link_enter, ul.M(90.0f), ul.M(90.0f), false, null);
        this.j1 = d99Var;
        d99Var.L(42);
        g99Var.setAnimation(d99Var);
        w96Var.d(0, null, false);
        w96Var.b(true);
        w96Var.setDelegate(new z58(this, (byte) 2));
        TextView textView = new TextView(context);
        textView.setText(fg6.M0(2131748896, null));
        textView.setTypeface(ul.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        qwb.X(textView, svb.G6, null);
        TextView textView2 = new TextView(context);
        textView2.setText(fg6.M0(z ? 2131748654 : 2131748655, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        qwb.X(textView2, svb.j5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.h1 = textView3;
        textView3.setText(fg6.M0(2131748439, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(ul.o());
        textView3.setTextSize(1, 14.0f);
        int i2 = svb.Di;
        qwb.X(textView3, i2, null);
        int M3 = ul.M(8.0f);
        int o = qo2.o(svb.x0(null, i2, false), yt7.E1);
        kg0 i0 = svb.i0(M3, M3, M3, M3, 0, o, o);
        mwb g = qwb.g(i2, yt7.E1);
        textView3.setBackground(i0);
        qwb.j(textView3, i0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new j05(this, chatFull, ah5Var, (byte) 15));
        linearLayout.addView(g99Var, n0f.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, n0f.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, n0f.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(w96Var, n0f.o(-1, -2));
        linearLayout.addView(textView3, n0f.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.N = nestedScrollView;
        TLRPC.Chat M0 = qh7.s1(uic.t0).M0(Long.valueOf(j));
        if (M0 != null && se2.t0(M0)) {
            w96Var.setLink("https://t.me/" + se2.K(M0, false));
            textView3.setVisibility(8);
        } else {
            if (chatFull == null || (tL_chatInviteExported = chatFull.exported_invite) == null) {
                z2 = false;
                y0(false);
                g99Var.setBackground(svb.K(ul.M(90.0f), svb.x0(null, i2, z2)));
                int M4 = ul.M(8.0f);
                int o2 = qo2.o(svb.x0(null, i2, z2), yt7.E1);
                textView3.setBackground(svb.i0(M4, M4, M4, M4, 0, o2, o2));
                int x0 = svb.x0(null, svb.Hi, z2);
                d99Var.M(x0, "Top");
                d99Var.M(x0, "Bottom");
                d99Var.M(x0, "Center");
                w96Var.f();
                int x02 = svb.x0(null, svb.h5, z2);
                this.p1 = x02;
                o0(x02);
                this.o1 = x0;
            }
            w96Var.setLink(tL_chatInviteExported.link);
        }
        z2 = false;
        g99Var.setBackground(svb.K(ul.M(90.0f), svb.x0(null, i2, z2)));
        int M42 = ul.M(8.0f);
        int o22 = qo2.o(svb.x0(null, i2, z2), yt7.E1);
        textView3.setBackground(svb.i0(M42, M42, M42, M42, 0, o22, o22));
        int x03 = svb.x0(null, svb.Hi, z2);
        d99Var.M(x03, "Top");
        d99Var.M(x03, "Bottom");
        d99Var.M(x03, "Center");
        w96Var.f();
        int x022 = svb.x0(null, svb.h5, z2);
        this.p1 = x022;
        o0(x022);
        this.o1 = x03;
    }

    @Override // qy0
    public final ArrayList P() {
        return new ArrayList();
    }

    @Override // qy0
    public final void l0() {
        super.l0();
        try {
            g99 g99Var = this.i1;
            if (g99Var != null) {
                svb.C1(svb.x0(null, svb.Di, false), g99Var.getBackground());
            }
            int o = qo2.o(svb.x0(null, svb.Di, false), yt7.E1);
            TextView textView = this.h1;
            if (textView != null && o != this.q1) {
                this.q1 = o;
                svb.H1(textView.getBackground(), o, true);
            }
            int x0 = svb.x0(null, svb.Hi, false);
            d99 d99Var = this.j1;
            if (d99Var != null && x0 != this.o1) {
                this.o1 = x0;
                d99Var.M(x0, "Top");
                d99Var.M(x0, "Bottom");
                d99Var.M(x0, "Center");
            }
            int x02 = svb.x0(null, svb.h5, false);
            if (x02 != this.p1) {
                this.p1 = x02;
                o0(x02);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // qy0, android.app.Dialog
    public final void show() {
        super.show();
        ul.f3(new k58(this, (byte) 13), 50L);
    }

    @Override // qy0
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.n6));
        hashSet.add(Integer.valueOf(svb.Hi));
    }

    public final void y0(boolean z) {
        if (this.m1) {
            return;
        }
        this.m1 = true;
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = qh7.s1(this.a).j1(-this.l1);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_exportChatInvite, new w91((byte) 9, this, z));
    }

    public final void z0(TLRPC.ChatFull chatFull, ah5 ah5Var) {
        to6 to6Var = new to6(chatFull.id, 0, 0L);
        to6Var.m0(chatFull, chatFull.exported_invite);
        ah5Var.presentFragment(to6Var);
        super.dismiss();
    }
}
