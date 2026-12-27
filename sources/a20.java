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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a20 extends e11 implements f55 {
    public final long R1;
    public final u10 S1;
    public final LinearLayout T1;
    public final v10 U1;
    public final TextView V1;
    public final x10 W1;
    public c55 X1;
    public kce Y1;
    public int Z1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [brd, int[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v25 */
    public a20(Context context, bqd bqdVar, long j, TL_stars.StarGift starGift, ArrayList arrayList, c85 c85Var, boolean z) {
        super(context, null, false, false, 1, bqdVar);
        je0 je0Var;
        TLRPC.Chat chat;
        ?? r12;
        Context context2;
        bqd bqdVar2;
        nj6 nj6Var;
        long j2 = starGift.id;
        this.R1 = j2;
        this.D1 = an.M(6.0f);
        this.t1 = 0.2f;
        p0(fr2.f(0.1f, fqd.u0(fqd.c5, this.K0), fqd.u0(fqd.b5, this.K0)));
        D();
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        byte b = 1;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        u10 u10Var = new u10(this, context);
        this.S1 = u10Var;
        linearLayout.addView(u10Var);
        y71 y71Var = new y71(bqdVar, context, true);
        y71Var.f();
        FrameLayout.LayoutParams d = hyg.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(y71Var, d);
        pn9 pn9Var = this.m1;
        int i3 = this.v0;
        pn9Var.setPadding(i3, 0, i3, an.M(64.0f));
        this.Y1.O(false);
        int i4 = z ? q28.w3 : q28.l3;
        this.X1 = g55.c(this.a).l(j2, this);
        v10 v10Var = new v10(this, context, bqdVar, new f00(this, (byte) 3), new o30(b), new o30(b), new o30(b), new o30(b), new o30(b), new o30(b), i4);
        this.U1 = v10Var;
        v10Var.d(new jcb(1, 1));
        v10Var.setPreviewingAttributes(arrayList);
        v10Var.removeView(v10Var.U);
        u10Var.addView(v10Var, 0, hyg.e(-1, i4, 48));
        vg0 vg0Var = new vg0(context);
        vg0Var.setRoundRadius(an.M(45.0f));
        u10Var.addView(vg0Var, hyg.d(90, 90.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
        int i5 = this.a;
        if (j == 0) {
            TLRPC.User b2 = wp7.w1(i5).b2(Long.valueOf(aee.h(this.a).e()));
            je0Var = new je0(0, b2);
            chat = b2;
        } else if (j > 0) {
            TLRPC.User b22 = wp7.w1(i5).b2(Long.valueOf(j));
            je0Var = new je0(0, b22);
            chat = b22;
        } else {
            TLRPC.Chat O0 = wp7.w1(i5).O0(Long.valueOf(-j));
            je0Var = new je0(O0);
            chat = O0;
        }
        vg0Var.g(chat, je0Var);
        TextView textView = new TextView(context);
        this.V1 = textView;
        g09.w(textView, 1, 21.0f);
        textView.setText(cm3.s(j != 0 ? j : aee.h(this.a).e()));
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, an.M(36.0f), 0);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        u10Var.addView(textView, hyg.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.0f));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 13.0f);
        textView2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        textView2.setGravity(17);
        textView2.setTextColor(-1342177281);
        if (z) {
            textView2.setText(oo6.M0(2131749674, null));
            context2 = context;
            r12 = 0;
            bqdVar2 = bqdVar;
        } else {
            textView2.setText(an.J2(oo6.M0(2131750229, null), false, an.M(2.6666667f), an.M(1.0f)));
            r12 = 0;
            context2 = context;
            bqdVar2 = bqdVar;
            textView2.setOnClickListener(new o10(context, bqdVar, j, starGift, arrayList));
            y4h.b(textView2, 0.02f, 1.5f);
        }
        u10Var.addView(textView2, hyg.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setClickable(true);
        w10 w10Var = new w10(this.a, bqdVar2, context2);
        w10Var.h0 = true;
        bqd bqdVar3 = bqdVar2;
        w10Var.h(starGift, true, false, false, false, false);
        w10Var.setImageSize(an.M(84.0f));
        w10Var.setImageLayer(7);
        w10Var.N.setVisibility(8);
        w10Var.e.g(r12);
        w10Var.setRibbonTextOneOf(this.X1.d.availability_total);
        linearLayout2.addView(w10Var, hyg.l(0.0f, q28.A1, q28.A1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.ic_ab_back);
        imageView.setScaleX(-1.0f);
        hrd.s(imageView, fqd.g6, bqdVar3, PorterDuff.Mode.SRC_IN);
        linearLayout2.addView(imageView, hyg.q(24, 24, 0.0f, 16, 12, 0, 12, 0));
        x10 x10Var = new x10(this, context, this.a, bqdVar3);
        this.W1 = x10Var;
        x10Var.d.removeView(x10Var.H);
        x10Var.h0 = true;
        x10Var.h(starGift, true, false, false, false, false);
        x10Var.setImageSize(an.M(100.0f));
        x10Var.setImageLayer(7);
        x10Var.N.setVisibility(8);
        x10Var.e.g(r12);
        x10Var.setRibbonTextOneOf(this.X1.d.availability_total);
        x10Var.setRibbonText(oo6.M0(2131750199, r12));
        linearLayout2.addView(x10Var, hyg.l(0.0f, q28.A1, q28.A1));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        textView3.setGravity(17);
        textView3.setText(oo6.M0(2131749697, r12));
        int i6 = fqd.s6;
        hrd.X(textView3, i6, bqdVar3);
        float i7 = Utilities.i(starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = an.M(14.0f);
        int i8 = fqd.X5;
        int u0 = fqd.u0(i8, bqdVar3);
        int i9 = fqd.A6;
        Drawable Z = fqd.Z(M, fr2.f(0.2f, u0, fqd.u0(i9, bqdVar3)));
        frameLayout.setBackground(Z);
        crd o = hrd.o(frameLayout, true);
        o.d = Z;
        o.e = r12;
        o.f = r12;
        brd brdVar = new brd();
        o.e = brdVar;
        brdVar.c(i8, i9, 3, 0.2f, bqdVar3);
        brdVar.g = hrd.t(Z);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(19);
        textView4.setTypeface(an.o());
        hrd.X(textView4, i9, bqdVar3);
        textView4.setText(oo6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        TextView m = g09.m(frameLayout, textView4, hyg.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        m.setTextSize(1, 13.0f);
        m.setGravity(21);
        m.setTypeface(an.o());
        hrd.X(m, i9, bqdVar3);
        m.setText(oo6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        frameLayout.addView(m, hyg.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View y10Var = new y10(context, i7);
        int M2 = an.M(14.0f);
        int i10 = fqd.xi;
        Drawable Z2 = fqd.Z(M2, fqd.u0(i10, bqdVar3));
        drd M3 = hrd.M(i10);
        y10Var.setBackground(Z2);
        hrd.j(y10Var, Z2, M3, null, bqdVar3);
        frameLayout.addView(y10Var, hyg.e(-1, -1, q28.D1));
        z10 z10Var = new z10(context, i7);
        z10Var.setWillNotDraw(false);
        frameLayout.addView(z10Var, hyg.e(-1, -1, q28.D1));
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(19);
        textView5.setTypeface(an.o());
        textView5.setTextColor(-1);
        textView5.setText(oo6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        z10Var.addView(textView5, hyg.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView6 = new TextView(context);
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(21);
        textView6.setTypeface(an.o());
        textView6.setTextColor(-1);
        textView6.setText(oo6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        z10Var.addView(textView6, hyg.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        c55 c55Var = this.X1;
        if (c55Var == null || c55Var.f == null) {
            nj6Var = null;
        } else {
            nj6Var = new nj6(context, null);
            nj6Var.setTextSize(1, 13.0f);
            nj6Var.setGravity(17);
            hrd.X(nj6Var, i6, bqdVar3);
            nj6Var.setText(an.W2(oo6.V(null, null, 2131750238, oo6.E(starGift.availability_total, ','), Integer.valueOf(this.X1.f.total_rounds), Integer.valueOf(starGift.gifts_per_round), an.J2(an.S2(oo6.M0(2131750237, null), -1, 0, new m10(context, bqdVar3, starGift, (byte) 1), null), true, an.M(2.6666667f), an.M(1.0f)))));
            hrd.G(nj6Var, fqd.D6, bqdVar3);
        }
        if (!z) {
            linearLayout.addView(linearLayout2, hyg.k(0.0f, 20.0f, 0.0f, 10.0f, -1, -2));
            linearLayout.addView(textView3, hyg.k(40.0f, 0.0f, 40.0f, 15.0f, -1, -2));
            linearLayout.addView(frameLayout, hyg.k(14.0f, 18.0f, 14.0f, 10.0f, -1, 28));
            if (nj6Var != null) {
                linearLayout.addView(nj6Var, hyg.k(40.0f, 0.0f, 40.0f, 32.0f, -1, -2));
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            c55 c55Var2 = this.X1;
            if (c55Var2 == null || !c55Var2.g(currentTime)) {
                y71Var.i(oo6.M0(2131750225, null), false, true);
            } else {
                y71Var.i(oo6.M0(2131750220, null), false, true);
            }
            c55 c55Var3 = this.X1;
            if (c55Var3 != null && c55Var3.f != null) {
                boolean g = c55Var3.g(currentTime);
                c55 c55Var4 = this.X1;
                if (g) {
                    y71Var.g(oo6.a0(null, null, 2131750215, oo6.c0(c55Var4.f.start_date - currentTime)), false);
                } else {
                    y71Var.g(oo6.a0(null, null, 2131750201, oo6.c0(c55Var4.f.end_date - currentTime)), false);
                }
            }
            y71Var.setOnClickListener(new o10(this, j, context, bqdVar3, c85Var, (byte) 1));
            return;
        }
        if (context != null) {
            TextView textView7 = new TextView(context);
            textView7.setTypeface(an.o());
            textView7.setGravity(17);
            textView7.setText(oo6.a0(null, null, 2131749675, starGift.title));
            textView7.setTextSize(1, 20.0f);
            hrd.X(textView7, i9, bqdVar3);
            linearLayout.addView(textView7, hyg.t(-1, -2, 17, 20, 14, 20, 6));
            TextView textView8 = new TextView(context);
            textView8.setGravity(17);
            jl4.u(14.0f, 2131749673, 1, textView8, null);
            hrd.X(textView8, i9, bqdVar3);
            linearLayout.addView(textView8, hyg.t(-1, -2, 17, 20, 0, 20, 16));
            x09 x09Var = new x09(context, bqdVar3);
            x09Var.a.l(oo6.M0(2131749681, null), false);
            x09Var.b.setText(oo6.M0(2131749680, null));
            x09Var.d.setVisibility(8);
            ImageView imageView2 = x09Var.c;
            imageView2.setImageResource(R.drawable.msg_emoji_gem);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            hrd.s(imageView2, i9, bqdVar3, mode);
            linearLayout.addView(x09Var, hyg.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            x09 x09Var2 = new x09(context, bqdVar3);
            x09Var2.a.l(oo6.M0(2131749679, null), false);
            x09Var2.b.setText(oo6.M0(2131749678, null));
            x09Var2.d.setVisibility(8);
            ImageView imageView3 = x09Var2.c;
            imageView3.setImageResource(R.drawable.menu_feature_cover_24);
            hrd.s(imageView3, i9, bqdVar3, mode);
            linearLayout.addView(x09Var2, hyg.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            x09 x09Var3 = new x09(context, bqdVar3);
            x09Var3.a.l(oo6.M0(2131749677, null), false);
            x09Var3.b.setText(oo6.M0(2131749676, null));
            x09Var3.d.setVisibility(8);
            ImageView imageView4 = x09Var3.c;
            imageView4.setImageResource(R.drawable.menu_verification);
            hrd.s(imageView4, i9, bqdVar3, mode);
            linearLayout.addView(x09Var3, hyg.k(6.0f, 0.0f, 6.0f, 14.0f, -1, -2));
        }
        y71Var.i(hdb.k2(oo6.M0(2131743337, null)), false, true);
        y71Var.setOnClickListener(new j1(this, (byte) 14));
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 12), this.K0);
        this.Y1 = kceVar;
        kceVar.r = false;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return "";
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        g55.c(this.a).n(this.R1, this);
        super.dismiss();
    }

    @Override // d01
    public final void m0() {
        super.m0();
        try {
            int f = fr2.f(0.1f, fqd.u0(fqd.c5, this.K0), fqd.u0(fqd.b5, this.K0));
            if (f != this.Z1) {
                this.Z1 = f;
                p0(f);
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // f55
    public final void q(c55 c55Var) {
        this.X1 = c55Var;
    }
}
