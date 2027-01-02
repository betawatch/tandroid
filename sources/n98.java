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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class n98 extends ny0 {
    public final TextView k1;
    public final p39 l1;
    public final n39 m1;
    public final s66 n1;
    public final long o1;
    public boolean p1;
    public cvb q1;
    public int r1;
    public int s1;
    public int t1;

    public n98(Context context, qe5 qe5Var, nlb nlbVar, long j, boolean z) {
        super(context, false);
        boolean z2;
        cvb cvbVar;
        this.o1 = j;
        this.s0 = true;
        this.x0 = false;
        this.w0 = false;
        G(eve.X5);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(linearLayout);
        ImageView imageView = new ImageView(context);
        int i = eve.c6;
        km9 d0 = eve.d0(eve.u0(i, this.K0), 1, -1);
        bwe M = fwe.M(i);
        ave aveVar = this.K0;
        imageView.setBackground(d0);
        fwe.j(imageView, d0, null, M, aveVar);
        fwe.s(imageView, eve.sj, this.K0, PorterDuff.Mode.SRC_ATOP);
        imageView.setImageResource(R.drawable.ic_layer_close);
        imageView.setOnClickListener(new gl6(this, (byte) 16));
        int M2 = pm.M(8.0f);
        imageView.setPadding(M2, M2, M2, M2);
        frameLayout.addView(imageView, f2i.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        s66 s66Var = new s66(context, qe5Var, this, true, z);
        this.n1 = s66Var;
        s66Var.setPermanent(true);
        p39 p39Var = new p39(context);
        this.l1 = p39Var;
        n39 n39Var = new n39(R.raw.shared_link_enter, pm.M(90.0f), pm.M(90.0f), false, null);
        this.m1 = n39Var;
        n39Var.L(42);
        p39Var.setAnimation(n39Var);
        s66Var.e(0, null, false);
        s66Var.b(true);
        s66Var.setDelegate(new ws7(this, (byte) 12));
        TextView textView = new TextView(context);
        textView.setText(md6.M0(2131748791, null));
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        fwe.X(textView, eve.A6, null);
        TextView textView2 = new TextView(context);
        textView2.setText(md6.M0(z ? 2131748546 : 2131748547, null));
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        fwe.X(textView2, eve.d5, null);
        textView2.setLineSpacing(textView2.getLineSpacingExtra(), textView2.getLineSpacingMultiplier() * 1.1f);
        TextView textView3 = new TextView(context);
        this.k1 = textView3;
        textView3.setText(md6.M0(2131748301, null));
        textView3.setGravity(17);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setSingleLine(true);
        textView3.setTypeface(pm.o());
        textView3.setTextSize(1, 14.0f);
        int i2 = eve.xi;
        fwe.X(textView3, i2, null);
        int M3 = pm.M(8.0f);
        int p = im2.p(eve.v0(null, i2, false), jq7.E1);
        km9 h0 = eve.h0(M3, M3, M3, M3, 0, p, p);
        bwe g = fwe.g(i2, jq7.E1);
        textView3.setBackground(h0);
        fwe.j(textView3, h0, null, g, null);
        textView3.setLetterSpacing(0.025f);
        textView3.setOnClickListener(new zy4(this, nlbVar, qe5Var, (byte) 15));
        linearLayout.addView(p39Var, f2i.t(90, 90, 1, 0, 33, 0, 0));
        linearLayout.addView(textView, f2i.t(-1, -2, 1, 60, 10, 60, 0));
        linearLayout.addView(textView2, f2i.t(-1, -2, 1, 28, 7, 28, 2));
        linearLayout.addView(s66Var, f2i.o(-1, -2));
        linearLayout.addView(textView3, f2i.t(-1, 48, 1, 14, -2, 14, 6));
        NestedScrollView nestedScrollView = new NestedScrollView(context);
        nestedScrollView.setVerticalScrollBarEnabled(false);
        nestedScrollView.addView(frameLayout);
        this.Q = nestedScrollView;
        jlb O0 = rd7.w1(yhf.w0).O0(Long.valueOf(j));
        if (O0 != null && lc2.t0(O0)) {
            s66Var.setLink("https://t.me/" + lc2.K(false, O0));
            textView3.setVisibility(8);
        } else {
            if (nlbVar == null || (cvbVar = nlbVar.exported_invite) == null) {
                z2 = false;
                z0(false);
                p39Var.setBackground(eve.I(pm.M(90.0f), eve.v0(null, i2, z2)));
                int M4 = pm.M(8.0f);
                int p2 = im2.p(eve.v0(null, i2, z2), jq7.E1);
                textView3.setBackground(eve.h0(M4, M4, M4, M4, 0, p2, p2));
                int v0 = eve.v0(null, eve.Bi, z2);
                n39Var.M(v0, "Top");
                n39Var.M(v0, "Bottom");
                n39Var.M(v0, "Center");
                s66Var.h();
                int v02 = eve.v0(null, eve.b5, z2);
                this.s1 = v02;
                p0(v02);
                this.r1 = v0;
            }
            s66Var.setLink(cvbVar.link);
        }
        z2 = false;
        p39Var.setBackground(eve.I(pm.M(90.0f), eve.v0(null, i2, z2)));
        int M42 = pm.M(8.0f);
        int p22 = im2.p(eve.v0(null, i2, z2), jq7.E1);
        textView3.setBackground(eve.h0(M42, M42, M42, M42, 0, p22, p22));
        int v03 = eve.v0(null, eve.Bi, z2);
        n39Var.M(v03, "Top");
        n39Var.M(v03, "Bottom");
        n39Var.M(v03, "Center");
        s66Var.h();
        int v022 = eve.v0(null, eve.b5, z2);
        this.s1 = v022;
        p0(v022);
        this.r1 = v03;
    }

    public final void A0(nlb nlbVar, qe5 qe5Var) {
        ul6 ul6Var = new ul6(nlbVar.id, 0, 0L);
        ul6Var.u0(nlbVar, nlbVar.exported_invite);
        qe5Var.presentFragment(ul6Var);
        super.dismiss();
    }

    @Override // ny0
    public final ArrayList O() {
        return new ArrayList();
    }

    @Override // ny0
    public final void m0() {
        super.m0();
        try {
            p39 p39Var = this.l1;
            if (p39Var != null) {
                eve.B1(eve.v0(null, eve.xi, false), p39Var.getBackground());
            }
            int p = im2.p(eve.v0(null, eve.xi, false), jq7.E1);
            TextView textView = this.k1;
            if (textView != null && p != this.t1) {
                this.t1 = p;
                eve.G1(textView.getBackground(), p, true);
            }
            int v0 = eve.v0(null, eve.Bi, false);
            n39 n39Var = this.m1;
            if (n39Var != null && v0 != this.r1) {
                this.r1 = v0;
                n39Var.M(v0, "Top");
                n39Var.M(v0, "Bottom");
                n39Var.M(v0, "Center");
            }
            int v02 = eve.v0(null, eve.b5, false);
            if (v02 != this.s1) {
                this.s1 = v02;
                p0(v02);
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        super.show();
        pm.i3(new xp7(this, (byte) 25), 50L);
    }

    @Override // ny0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.h6));
        hashSet.add(Integer.valueOf(eve.Bi));
    }

    public final void z0(boolean z) {
        if (this.p1) {
            return;
        }
        this.p1 = true;
        f9e f9eVar = new f9e();
        f9eVar.legacy_revoke_permanent = true;
        f9eVar.peer = rd7.w1(this.a).n1(-this.o1);
        ConnectionsManager.getInstance(this.a).sendRequest(f9eVar, new r91(this, z, (byte) 9));
    }
}
