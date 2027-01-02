// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f10 extends nz0 implements ww4 {
    public final long R1;
    public final a10 S1;
    public final LinearLayout T1;
    public final b10 U1;
    public final TextView V1;
    public final c10 W1;
    public tw4 X1;
    public jgf Y1;
    public int Z1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int[], java.lang.String, zve] */
    /* JADX WARN: Type inference failed for: r12v26 */
    public f10(Context context, ave aveVar, long j, cwc cwcVar, ArrayList arrayList, oz4 oz4Var, boolean z) {
        super(context, null, false, false, 1, aveVar);
        md0 md0Var;
        jlb jlbVar;
        ?? r12;
        Context context2;
        ave aveVar2;
        x76 x76Var;
        long j2 = cwcVar.id;
        this.R1 = j2;
        this.D1 = pm.M(6.0f);
        this.t1 = 0.2f;
        p0(im2.f(0.1f, eve.u0(eve.c5, this.K0), eve.u0(eve.b5, this.K0)));
        D();
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        byte b = 1;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        a10 a10Var = new a10(this, context);
        this.S1 = a10Var;
        linearLayout.addView(a10Var);
        e61 e61Var = new e61(aveVar, context, true);
        e61Var.f();
        FrameLayout.LayoutParams d = f2i.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(e61Var, d);
        a89 a89Var = this.m1;
        int i3 = this.v0;
        a89Var.setPadding(i3, 0, i3, pm.M(64.0f));
        this.Y1.O(false);
        int i4 = z ? jq7.w3 : jq7.l3;
        this.X1 = xw4.c(this.a).l(j2, this);
        b10 b10Var = new b10(this, context, aveVar, new lz(this, (byte) 3), new t20(b), new t20(b), new t20(b), new t20(b), new t20(b), new t20(b), i4);
        this.U1 = b10Var;
        b10Var.d(new fsa(1, 1));
        b10Var.setPreviewingAttributes(arrayList);
        b10Var.removeView(b10Var.U);
        a10Var.addView(b10Var, 0, f2i.e(-1, i4, 48));
        vf0 vf0Var = new vf0(context);
        vf0Var.setRoundRadius(pm.M(45.0f));
        a10Var.addView(vf0Var, f2i.d(90, 90.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
        int i5 = this.a;
        if (j == 0) {
            w8d b2 = rd7.w1(i5).b2(Long.valueOf(yhf.h(this.a).e()));
            md0Var = new md0(0, b2);
            jlbVar = b2;
        } else if (j > 0) {
            w8d b22 = rd7.w1(i5).b2(Long.valueOf(j));
            md0Var = new md0(0, b22);
            jlbVar = b22;
        } else {
            jlb O0 = rd7.w1(i5).O0(Long.valueOf(-j));
            md0Var = new md0(O0);
            jlbVar = O0;
        }
        vf0Var.h(jlbVar, md0Var);
        TextView textView = new TextView(context);
        this.V1 = textView;
        qm8.w(textView, 1, 21.0f);
        textView.setText(pth.s(j != 0 ? j : yhf.h(this.a).e()));
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, pm.M(36.0f), 0);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        a10Var.addView(textView, f2i.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.0f));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 13.0f);
        textView2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        textView2.setGravity(17);
        textView2.setTextColor(-1342177281);
        if (z) {
            textView2.setText(md6.M0(2131749674, null));
            context2 = context;
            r12 = 0;
            aveVar2 = aveVar;
        } else {
            textView2.setText(pm.J2(md6.M0(2131750229, null), false, pm.M(2.6666667f), pm.M(1.0f)));
            r12 = 0;
            context2 = context;
            aveVar2 = aveVar;
            textView2.setOnClickListener(new p00(context, aveVar, j, cwcVar, arrayList));
            bai.b(textView2, 0.02f, 1.5f);
        }
        a10Var.addView(textView2, f2i.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setClickable(true);
        v00 v00Var = new v00(context2, this.a, aveVar2, b);
        v00Var.h0 = true;
        ave aveVar3 = aveVar2;
        v00Var.h(cwcVar, true, false, false, false, false);
        v00Var.setImageSize(pm.M(84.0f));
        v00Var.setImageLayer(7);
        v00Var.N.setVisibility(8);
        v00Var.e.g(r12);
        v00Var.setRibbonTextOneOf(this.X1.d.availability_total);
        linearLayout2.addView(v00Var, f2i.l(0.0f, jq7.A1, jq7.A1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.ic_ab_back);
        imageView.setScaleX(-1.0f);
        fwe.s(imageView, eve.g6, aveVar3, PorterDuff.Mode.SRC_IN);
        linearLayout2.addView(imageView, f2i.q(24, 24, 0.0f, 16, 12, 0, 12, 0));
        c10 c10Var = new c10(this, context, this.a, aveVar3);
        this.W1 = c10Var;
        c10Var.d.removeView(c10Var.H);
        c10Var.h0 = true;
        c10Var.h(cwcVar, true, false, false, false, false);
        c10Var.setImageSize(pm.M(100.0f));
        c10Var.setImageLayer(7);
        c10Var.N.setVisibility(8);
        c10Var.e.g(r12);
        c10Var.setRibbonTextOneOf(this.X1.d.availability_total);
        c10Var.setRibbonText(md6.M0(2131750199, r12));
        linearLayout2.addView(c10Var, f2i.l(0.0f, jq7.A1, jq7.A1));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        textView3.setGravity(17);
        textView3.setText(md6.M0(2131749697, r12));
        int i6 = eve.s6;
        fwe.X(textView3, i6, aveVar3);
        float i7 = Utilities.i(cwcVar.availability_remains / cwcVar.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = pm.M(14.0f);
        int i8 = eve.X5;
        int u0 = eve.u0(i8, aveVar3);
        int i9 = eve.A6;
        Drawable Z = eve.Z(M, im2.f(0.2f, u0, eve.u0(i9, aveVar3)));
        frameLayout.setBackground(Z);
        awe o = fwe.o(frameLayout, true);
        o.d = Z;
        o.e = r12;
        o.f = r12;
        zve zveVar = new zve();
        o.e = zveVar;
        zveVar.c(i8, i9, 3, 0.2f, aveVar3);
        zveVar.g = fwe.t(Z);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(19);
        textView4.setTypeface(pm.o());
        fwe.X(textView4, i9, aveVar3);
        textView4.setText(md6.H(',', "Gift2AvailabilityLeft", cwcVar.availability_remains));
        TextView m = qm8.m(frameLayout, textView4, f2i.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        m.setTextSize(1, 13.0f);
        m.setGravity(21);
        m.setTypeface(pm.o());
        fwe.X(m, i9, aveVar3);
        m.setText(md6.H(',', "Gift2AvailabilitySold", cwcVar.availability_total - cwcVar.availability_remains));
        frameLayout.addView(m, f2i.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View d10Var = new d10(context, i7);
        int M2 = pm.M(14.0f);
        int i10 = eve.xi;
        Drawable Z2 = eve.Z(M2, eve.u0(i10, aveVar3));
        bwe M3 = fwe.M(i10);
        d10Var.setBackground(Z2);
        fwe.j(d10Var, Z2, M3, null, aveVar3);
        frameLayout.addView(d10Var, f2i.e(-1, -1, jq7.D1));
        e10 e10Var = new e10(context, i7, (byte) 0);
        e10Var.setWillNotDraw(false);
        frameLayout.addView(e10Var, f2i.e(-1, -1, jq7.D1));
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(19);
        textView5.setTypeface(pm.o());
        textView5.setTextColor(-1);
        textView5.setText(md6.H(',', "Gift2AvailabilityLeft", cwcVar.availability_remains));
        e10Var.addView(textView5, f2i.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView6 = new TextView(context);
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(21);
        textView6.setTypeface(pm.o());
        textView6.setTextColor(-1);
        textView6.setText(md6.H(',', "Gift2AvailabilitySold", cwcVar.availability_total - cwcVar.availability_remains));
        e10Var.addView(textView6, f2i.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        tw4 tw4Var = this.X1;
        if (tw4Var == null || tw4Var.f == null) {
            x76Var = null;
        } else {
            x76Var = new x76(context, null);
            x76Var.setTextSize(1, 13.0f);
            x76Var.setGravity(17);
            fwe.X(x76Var, i6, aveVar3);
            x76Var.setText(pm.W2(md6.V(null, null, 2131750238, md6.E(cwcVar.availability_total, ','), Integer.valueOf(this.X1.f.total_rounds), Integer.valueOf(cwcVar.gifts_per_round), pm.J2(pm.S2(md6.M0(2131750237, null), -1, 0, new t00(context, aveVar3, cwcVar, (byte) 1), null), true, pm.M(2.6666667f), pm.M(1.0f)))));
            fwe.G(x76Var, eve.D6, aveVar3);
        }
        if (!z) {
            linearLayout.addView(linearLayout2, f2i.k(0.0f, 20.0f, 0.0f, 10.0f, -1, -2));
            linearLayout.addView(textView3, f2i.k(40.0f, 0.0f, 40.0f, 15.0f, -1, -2));
            linearLayout.addView(frameLayout, f2i.k(14.0f, 18.0f, 14.0f, 10.0f, -1, 28));
            if (x76Var != null) {
                linearLayout.addView(x76Var, f2i.k(40.0f, 0.0f, 40.0f, 32.0f, -1, -2));
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            tw4 tw4Var2 = this.X1;
            if (tw4Var2 == null || !tw4Var2.g(currentTime)) {
                e61Var.i(md6.M0(2131750225, null), false, true);
            } else {
                e61Var.i(md6.M0(2131750220, null), false, true);
            }
            tw4 tw4Var3 = this.X1;
            if (tw4Var3 != null && tw4Var3.f != null) {
                boolean g = tw4Var3.g(currentTime);
                tw4 tw4Var4 = this.X1;
                if (g) {
                    e61Var.g(md6.a0(null, null, 2131750215, md6.c0(tw4Var4.f.start_date - currentTime)), false);
                } else {
                    e61Var.g(md6.a0(null, null, 2131750201, md6.c0(tw4Var4.f.end_date - currentTime)), false);
                }
            }
            e61Var.setOnClickListener(new p00(this, j, context, aveVar3, oz4Var, (byte) 1));
            return;
        }
        if (context != null) {
            TextView textView7 = new TextView(context);
            textView7.setTypeface(pm.o());
            textView7.setGravity(17);
            textView7.setText(md6.a0(null, null, 2131749675, cwcVar.title));
            textView7.setTextSize(1, 20.0f);
            fwe.X(textView7, i9, aveVar3);
            linearLayout.addView(textView7, f2i.t(-1, -2, 17, 20, 14, 20, 6));
            TextView textView8 = new TextView(context);
            textView8.setGravity(17);
            vd4.v(14.0f, 2131749673, 1, textView8, null);
            fwe.X(textView8, i9, aveVar3);
            linearLayout.addView(textView8, f2i.t(-1, -2, 17, 20, 0, 20, 16));
            hn8 hn8Var = new hn8(context, aveVar3);
            hn8Var.a.l(md6.M0(2131749681, null), false);
            hn8Var.b.setText(md6.M0(2131749680, null));
            hn8Var.d.setVisibility(8);
            ImageView imageView2 = hn8Var.c;
            imageView2.setImageResource(R.drawable.msg_emoji_gem);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            fwe.s(imageView2, i9, aveVar3, mode);
            linearLayout.addView(hn8Var, f2i.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            hn8 hn8Var2 = new hn8(context, aveVar3);
            hn8Var2.a.l(md6.M0(2131749679, null), false);
            hn8Var2.b.setText(md6.M0(2131749678, null));
            hn8Var2.d.setVisibility(8);
            ImageView imageView3 = hn8Var2.c;
            imageView3.setImageResource(R.drawable.menu_feature_cover_24);
            fwe.s(imageView3, i9, aveVar3, mode);
            linearLayout.addView(hn8Var2, f2i.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            hn8 hn8Var3 = new hn8(context, aveVar3);
            hn8Var3.a.l(md6.M0(2131749677, null), false);
            hn8Var3.b.setText(md6.M0(2131749676, null));
            hn8Var3.d.setVisibility(8);
            ImageView imageView4 = hn8Var3.c;
            imageView4.setImageResource(R.drawable.menu_verification);
            fwe.s(imageView4, i9, aveVar3, mode);
            linearLayout.addView(hn8Var3, f2i.k(6.0f, 0.0f, 6.0f, 14.0f, -1, -2));
        }
        e61Var.i(bta.l2(md6.M0(2131743239, null)), false, true);
        e61Var.setOnClickListener(new j1(this, (byte) 14));
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 12), this.K0);
        this.Y1 = jgfVar;
        jgfVar.r = false;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return "";
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        xw4.c(this.a).n(this.R1, this);
        super.dismiss();
    }

    @Override // ny0
    public final void m0() {
        super.m0();
        try {
            int f = im2.f(0.1f, eve.u0(eve.c5, this.K0), eve.u0(eve.b5, this.K0));
            if (f != this.Z1) {
                this.Z1 = f;
                p0(f);
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // ww4
    public final void q(tw4 tw4Var) {
        this.X1 = tw4Var;
    }
}
