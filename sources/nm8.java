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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nm8 extends d01 {
    public final TextView k1;
    public final ti9 l1;
    public final qi9 m1;
    public final hi6 n1;
    public final long o1;
    public boolean p1;
    public TLRPC.TL_chatInviteExported q1;
    public int r1;
    public int s1;
    public int t1;

    public nm8(Context context, to5 to5Var, TLRPC.ChatFull chatFull, long j, boolean z) {
        super(context, false);
        boolean z2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        this.o1 = j;
        this.s0 = true;
        this.x0 = false;
        this.w0 = false;
        G(fqd.X5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i = fqd.c6;
        f3a d0 = fqd.d0(fqd.u0(i, this.K0), 1, -1);
        drd M = hrd.M(i);
        bqd bqdVar = this.K0;
        imageView.setBackground(d0);
        hrd.j(imageView, d0, null, M, bqdVar);
        hrd.s(imageView, fqd.sj, this.K0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(R.drawable.ic_layer_close);
        imageView.setOnClickListener(new nw6(this, (byte) 16));
        int M2 = an.M(8.0f);
        imageView.setPadding(M2, M2, M2, M2);
        frameLayout.addView(imageView, hyg.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        hi6 hi6Var = new hi6(context, to5Var, this, true, z);
        this.n1 = hi6Var;
        hi6Var.setPermanent(true);
        ti9 ti9Var = new ti9(context);
        this.l1 = ti9Var;
        qi9 qi9Var = new qi9(R.raw.shared_link_enter, an.M(90.0f), an.M(90.0f), false, null);
        this.m1 = qi9Var;
        qi9Var.L(42);
        ti9Var.setAnimation(qi9Var);
        hi6Var.e(0, null, false);
        hi6Var.b(true);
        hi6Var.setDelegate(new yb8(this, (byte) 6));
        TextView textView = new TextView(context);
        textView.setText(oo6.M0(2131748791, null));
        textView.setTypeface(an.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        hrd.X(textView, fqd.A6, null);
        TextView textView2 = new TextView(context);
        textView2.setText(oo6.M0(z ? 2131748549 : 2131748550, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        hrd.X(textView2, fqd.d5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.k1 = textView3;
        textView3.setText(oo6.M0(2131748334, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(an.o());
        textView3.setTextSize(1, 14.0f);
        int i2 = fqd.xi;
        hrd.X(textView3, i2, null);
        int M3 = an.M(8.0f);
        int p = fr2.p(fqd.v0(null, i2, false), q28.E1);
        f3a h0 = fqd.h0(M3, M3, M3, M3, 0, p, p);
        drd g = hrd.g(i2, q28.E1);
        textView3.setBackground(h0);
        hrd.j(textView3, h0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new k75(this, chatFull, to5Var, (byte) 15));
        linearLayout.addView(ti9Var, hyg.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, hyg.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, hyg.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(hi6Var, hyg.o(-1, -2));
        linearLayout.addView(textView3, hyg.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.Q = nestedScrollView;
        TLRPC.Chat O0 = wp7.w1(aee.w0).O0(Long.valueOf(j));
        if (O0 != null && xg2.t0(O0)) {
            hi6Var.setLink("https://t.me/" + xg2.K(O0, false));
            textView3.setVisibility(8);
        } else {
            if (chatFull == null || (tL_chatInviteExported = chatFull.exported_invite) == null) {
                z2 = false;
                z0(false);
                ti9Var.setBackground(fqd.I(an.M(90.0f), fqd.v0(null, i2, z2)));
                int M4 = an.M(8.0f);
                int p2 = fr2.p(fqd.v0(null, i2, z2), q28.E1);
                textView3.setBackground(fqd.h0(M4, M4, M4, M4, 0, p2, p2));
                int v0 = fqd.v0(null, fqd.Bi, z2);
                qi9Var.M(v0, "Top");
                qi9Var.M(v0, "Bottom");
                qi9Var.M(v0, "Center");
                hi6Var.h();
                int v02 = fqd.v0(null, fqd.b5, z2);
                this.s1 = v02;
                p0(v02);
                this.r1 = v0;
            }
            hi6Var.setLink(tL_chatInviteExported.link);
        }
        z2 = false;
        ti9Var.setBackground(fqd.I(an.M(90.0f), fqd.v0(null, i2, z2)));
        int M42 = an.M(8.0f);
        int p22 = fr2.p(fqd.v0(null, i2, z2), q28.E1);
        textView3.setBackground(fqd.h0(M42, M42, M42, M42, 0, p22, p22));
        int v03 = fqd.v0(null, fqd.Bi, z2);
        qi9Var.M(v03, "Top");
        qi9Var.M(v03, "Bottom");
        qi9Var.M(v03, "Center");
        hi6Var.h();
        int v022 = fqd.v0(null, fqd.b5, z2);
        this.s1 = v022;
        p0(v022);
        this.r1 = v03;
    }

    public final void A0(TLRPC.ChatFull chatFull, to5 to5Var) {
        hx6 hx6Var = new hx6(chatFull.id, 0, 0L);
        hx6Var.u0(chatFull, chatFull.exported_invite);
        to5Var.presentFragment(hx6Var);
        super.dismiss();
    }

    @Override // d01
    public final ArrayList N() {
        return new ArrayList();
    }

    @Override // d01
    public final void m0() {
        super.m0();
        try {
            ti9 ti9Var = this.l1;
            if (ti9Var != null) {
                fqd.B1(fqd.v0(null, fqd.xi, false), ti9Var.getBackground());
            }
            int p = fr2.p(fqd.v0(null, fqd.xi, false), q28.E1);
            TextView textView = this.k1;
            if (textView != null && p != this.t1) {
                this.t1 = p;
                fqd.G1(textView.getBackground(), p, true);
            }
            int v0 = fqd.v0(null, fqd.Bi, false);
            qi9 qi9Var = this.m1;
            if (qi9Var != null && v0 != this.r1) {
                this.r1 = v0;
                qi9Var.M(v0, "Top");
                qi9Var.M(v0, "Bottom");
                qi9Var.M(v0, "Center");
            }
            int v02 = fqd.v0(null, fqd.b5, false);
            if (v02 != this.s1) {
                this.s1 = v02;
                p0(v02);
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void show() {
        super.show();
        an.i3(new e28(this, (byte) 25), 50L);
    }

    @Override // d01
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.h6));
        hashSet.add(Integer.valueOf(fqd.Bi));
    }

    public final void z0(boolean z) {
        if (this.p1) {
            return;
        }
        this.p1 = true;
        u3d u3dVar = new u3d();
        u3dVar.legacy_revoke_permanent = true;
        u3dVar.peer = wp7.w1(this.a).n1(-this.o1);
        ConnectionsManager.getInstance(this.a).sendRequest(u3dVar, new ob1((byte) 9, this, z));
    }
}
