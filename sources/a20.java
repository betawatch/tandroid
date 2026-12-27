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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class a20 extends e11 implements g55 {
    public final long R1;
    public final u10 S1;
    public final LinearLayout T1;
    public final v10 U1;
    public final TextView V1;
    public final x10 W1;
    public d55 X1;
    public wde Y1;
    public int Z1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int[], java.lang.String, ksd] */
    /* JADX WARN: Type inference failed for: r12v25 */
    public a20(Context context, krd krdVar, long j, TL_stars.StarGift starGift, ArrayList arrayList, d85 d85Var, boolean z) {
        super(context, null, false, false, 1, krdVar);
        je0 je0Var;
        TLRPC.Chat chat;
        ?? r12;
        Context context2;
        krd krdVar2;
        pj6 pj6Var;
        long j2 = starGift.id;
        this.R1 = j2;
        this.D1 = an.M(6.0f);
        this.t1 = 0.2f;
        p0(gr2.f(0.1f, ord.u0(ord.c5, this.K0), ord.u0(ord.b5, this.K0)));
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
        z71 z71Var = new z71(krdVar, context, true);
        z71Var.f();
        FrameLayout.LayoutParams d = tzg.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(z71Var, d);
        oo9 oo9Var = this.m1;
        int i3 = this.v0;
        oo9Var.setPadding(i3, 0, i3, an.M(64.0f));
        this.Y1.O(false);
        int i4 = z ? e38.w3 : e38.l3;
        this.X1 = h55.c(this.a).l(j2, this);
        v10 v10Var = new v10(this, context, krdVar, new f00(this, (byte) 3), new o30(b), new o30(b), new o30(b), new o30(b), new o30(b), new o30(b), i4);
        this.U1 = v10Var;
        v10Var.d(new idb(1, 1));
        v10Var.setPreviewingAttributes(arrayList);
        v10Var.removeView(v10Var.U);
        u10Var.addView(v10Var, 0, tzg.e(-1, i4, 48));
        vg0 vg0Var = new vg0(context);
        vg0Var.setRoundRadius(an.M(45.0f));
        u10Var.addView(vg0Var, tzg.d(90, 90.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
        int i5 = this.a;
        if (j == 0) {
            TLRPC.User b2 = kq7.w1(i5).b2(Long.valueOf(mfe.h(this.a).e()));
            je0Var = new je0(0, b2);
            chat = b2;
        } else if (j > 0) {
            TLRPC.User b22 = kq7.w1(i5).b2(Long.valueOf(j));
            je0Var = new je0(0, b22);
            chat = b22;
        } else {
            TLRPC.Chat O0 = kq7.w1(i5).O0(Long.valueOf(-j));
            je0Var = new je0(O0);
            chat = O0;
        }
        vg0Var.g(chat, je0Var);
        TextView textView = new TextView(context);
        this.V1 = textView;
        g19.w(textView, 1, 21.0f);
        textView.setText(dm3.s(j != 0 ? j : mfe.h(this.a).e()));
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, an.M(36.0f), 0);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        u10Var.addView(textView, tzg.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.0f));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 13.0f);
        textView2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        textView2.setGravity(17);
        textView2.setTextColor(-1342177281);
        if (z) {
            textView2.setText(qo6.M0(2131749674, null));
            context2 = context;
            r12 = 0;
            krdVar2 = krdVar;
        } else {
            textView2.setText(an.J2(qo6.M0(2131750229, null), false, an.M(2.6666667f), an.M(1.0f)));
            r12 = 0;
            context2 = context;
            krdVar2 = krdVar;
            textView2.setOnClickListener(new o10(context, krdVar, j, starGift, arrayList));
            m6h.b(textView2, 0.02f, 1.5f);
        }
        u10Var.addView(textView2, tzg.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setClickable(true);
        w10 w10Var = new w10(this.a, krdVar2, context2);
        w10Var.h0 = true;
        krd krdVar3 = krdVar2;
        w10Var.h(starGift, true, false, false, false, false);
        w10Var.setImageSize(an.M(84.0f));
        w10Var.setImageLayer(7);
        w10Var.N.setVisibility(8);
        w10Var.e.g(r12);
        w10Var.setRibbonTextOneOf(this.X1.d.availability_total);
        linearLayout2.addView(w10Var, tzg.l(0.0f, e38.A1, e38.A1));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.ic_ab_back);
        imageView.setScaleX(-1.0f);
        qsd.s(imageView, ord.g6, krdVar3, PorterDuff.Mode.SRC_IN);
        linearLayout2.addView(imageView, tzg.q(24, 24, 0.0f, 16, 12, 0, 12, 0));
        x10 x10Var = new x10(this, context, this.a, krdVar3);
        this.W1 = x10Var;
        x10Var.d.removeView(x10Var.H);
        x10Var.h0 = true;
        x10Var.h(starGift, true, false, false, false, false);
        x10Var.setImageSize(an.M(100.0f));
        x10Var.setImageLayer(7);
        x10Var.N.setVisibility(8);
        x10Var.e.g(r12);
        x10Var.setRibbonTextOneOf(this.X1.d.availability_total);
        x10Var.setRibbonText(qo6.M0(2131750199, r12));
        linearLayout2.addView(x10Var, tzg.l(0.0f, e38.A1, e38.A1));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        textView3.setGravity(17);
        textView3.setText(qo6.M0(2131749697, r12));
        int i6 = ord.s6;
        qsd.X(textView3, i6, krdVar3);
        float i7 = Utilities.i(starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = an.M(14.0f);
        int i8 = ord.X5;
        int u0 = ord.u0(i8, krdVar3);
        int i9 = ord.A6;
        Drawable Z = ord.Z(M, gr2.f(0.2f, u0, ord.u0(i9, krdVar3)));
        frameLayout.setBackground(Z);
        lsd o = qsd.o(frameLayout, true);
        o.d = Z;
        o.e = r12;
        o.f = r12;
        ksd ksdVar = new ksd();
        o.e = ksdVar;
        ksdVar.c(i8, i9, 3, 0.2f, krdVar3);
        ksdVar.g = qsd.t(Z);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(19);
        textView4.setTypeface(an.o());
        qsd.X(textView4, i9, krdVar3);
        textView4.setText(qo6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        TextView m = g19.m(frameLayout, textView4, tzg.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        m.setTextSize(1, 13.0f);
        m.setGravity(21);
        m.setTypeface(an.o());
        qsd.X(m, i9, krdVar3);
        m.setText(qo6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        frameLayout.addView(m, tzg.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View y10Var = new y10(context, i7);
        int M2 = an.M(14.0f);
        int i10 = ord.xi;
        Drawable Z2 = ord.Z(M2, ord.u0(i10, krdVar3));
        msd M3 = qsd.M(i10);
        y10Var.setBackground(Z2);
        qsd.j(y10Var, Z2, M3, null, krdVar3);
        frameLayout.addView(y10Var, tzg.e(-1, -1, e38.D1));
        z10 z10Var = new z10(context, i7);
        z10Var.setWillNotDraw(false);
        frameLayout.addView(z10Var, tzg.e(-1, -1, e38.D1));
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(19);
        textView5.setTypeface(an.o());
        textView5.setTextColor(-1);
        textView5.setText(qo6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        z10Var.addView(textView5, tzg.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView6 = new TextView(context);
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(21);
        textView6.setTypeface(an.o());
        textView6.setTextColor(-1);
        textView6.setText(qo6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        z10Var.addView(textView6, tzg.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        d55 d55Var = this.X1;
        if (d55Var == null || d55Var.f == null) {
            pj6Var = null;
        } else {
            pj6Var = new pj6(context, null);
            pj6Var.setTextSize(1, 13.0f);
            pj6Var.setGravity(17);
            qsd.X(pj6Var, i6, krdVar3);
            pj6Var.setText(an.W2(qo6.V(null, null, 2131750238, qo6.E(starGift.availability_total, ','), Integer.valueOf(this.X1.f.total_rounds), Integer.valueOf(starGift.gifts_per_round), an.J2(an.S2(qo6.M0(2131750237, null), -1, 0, new m10(context, krdVar3, starGift, (byte) 1), null), true, an.M(2.6666667f), an.M(1.0f)))));
            qsd.G(pj6Var, ord.D6, krdVar3);
        }
        if (!z) {
            linearLayout.addView(linearLayout2, tzg.k(0.0f, 20.0f, 0.0f, 10.0f, -1, -2));
            linearLayout.addView(textView3, tzg.k(40.0f, 0.0f, 40.0f, 15.0f, -1, -2));
            linearLayout.addView(frameLayout, tzg.k(14.0f, 18.0f, 14.0f, 10.0f, -1, 28));
            if (pj6Var != null) {
                linearLayout.addView(pj6Var, tzg.k(40.0f, 0.0f, 40.0f, 32.0f, -1, -2));
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            d55 d55Var2 = this.X1;
            if (d55Var2 == null || !d55Var2.g(currentTime)) {
                z71Var.i(qo6.M0(2131750225, null), false, true);
            } else {
                z71Var.i(qo6.M0(2131750220, null), false, true);
            }
            d55 d55Var3 = this.X1;
            if (d55Var3 != null && d55Var3.f != null) {
                boolean g = d55Var3.g(currentTime);
                d55 d55Var4 = this.X1;
                if (g) {
                    z71Var.g(qo6.a0(null, null, 2131750215, qo6.c0(d55Var4.f.start_date - currentTime)), false);
                } else {
                    z71Var.g(qo6.a0(null, null, 2131750201, qo6.c0(d55Var4.f.end_date - currentTime)), false);
                }
            }
            z71Var.setOnClickListener(new o10(this, j, context, krdVar3, d85Var, (byte) 1));
            return;
        }
        if (context != null) {
            TextView textView7 = new TextView(context);
            textView7.setTypeface(an.o());
            textView7.setGravity(17);
            textView7.setText(qo6.a0(null, null, 2131749675, starGift.title));
            textView7.setTextSize(1, 20.0f);
            qsd.X(textView7, i9, krdVar3);
            linearLayout.addView(textView7, tzg.t(-1, -2, 17, 20, 14, 20, 6));
            TextView textView8 = new TextView(context);
            textView8.setGravity(17);
            kl4.u(14.0f, 2131749673, 1, textView8, null);
            qsd.X(textView8, i9, krdVar3);
            linearLayout.addView(textView8, tzg.t(-1, -2, 17, 20, 0, 20, 16));
            x19 x19Var = new x19(context, krdVar3);
            x19Var.a.l(qo6.M0(2131749681, null), false);
            x19Var.b.setText(qo6.M0(2131749680, null));
            x19Var.d.setVisibility(8);
            ImageView imageView2 = x19Var.c;
            imageView2.setImageResource(R.drawable.msg_emoji_gem);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            qsd.s(imageView2, i9, krdVar3, mode);
            linearLayout.addView(x19Var, tzg.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            x19 x19Var2 = new x19(context, krdVar3);
            x19Var2.a.l(qo6.M0(2131749679, null), false);
            x19Var2.b.setText(qo6.M0(2131749678, null));
            x19Var2.d.setVisibility(8);
            ImageView imageView3 = x19Var2.c;
            imageView3.setImageResource(R.drawable.menu_feature_cover_24);
            qsd.s(imageView3, i9, krdVar3, mode);
            linearLayout.addView(x19Var2, tzg.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            x19 x19Var3 = new x19(context, krdVar3);
            x19Var3.a.l(qo6.M0(2131749677, null), false);
            x19Var3.b.setText(qo6.M0(2131749676, null));
            x19Var3.d.setVisibility(8);
            ImageView imageView4 = x19Var3.c;
            imageView4.setImageResource(R.drawable.menu_verification);
            qsd.s(imageView4, i9, krdVar3, mode);
            linearLayout.addView(x19Var3, tzg.k(6.0f, 0.0f, 6.0f, 14.0f, -1, -2));
        }
        z71Var.i(geb.k2(qo6.M0(2131743337, null)), false, true);
        z71Var.setOnClickListener(new j1(this, (byte) 14));
    }

    @Override // e11
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 12), this.K0);
        this.Y1 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return "";
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        h55.c(this.a).n(this.R1, this);
        super.dismiss();
    }

    @Override // d01
    public final void m0() {
        super.m0();
        try {
            int f = gr2.f(0.1f, ord.u0(ord.c5, this.K0), ord.u0(ord.b5, this.K0));
            if (f != this.Z1) {
                this.Z1 = f;
                p0(f);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // g55
    public final void q(d55 d55Var) {
        this.X1 = d55Var;
    }
}
